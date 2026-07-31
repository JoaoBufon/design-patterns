package designpatterns.gof.ui;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Loads the study documents and renders the Markdown subset used by this project. */
public final class DocumentationLoader {

    private static final int MAX_PARENT_SEARCH = 5;

    public String loadAsHtml(String relativePath) {
        try {
            return markdownToHtml(readDocument(relativePath));
        } catch (IOException exception) {
            return htmlPage("<h2>Documentação indisponível</h2><p>Não foi possível abrir <code>"
                    + escape(relativePath) + "</code>.</p><p>Execute a aplicação a partir da pasta "
                    + "raiz do projeto.</p>");
        }
    }

    public String loadSectionAsHtml(String relativePath, String heading, String packageName,
            String summary) {
        try {
            String section = extractSection(readDocument(relativePath), heading);
            String content = "## Como foi implementado\n\n**Pacote Java:** `" + packageName
                    + "`\n\n### Resumo do exemplo\n\n" + summary + "\n\n" + section;
            return markdownToHtml(content);
        } catch (IOException | IllegalArgumentException exception) {
            return htmlPage("<h2>Como foi implementado</h2><p>"
                    + inline(summary) + "</p><p><b>Pacote Java:</b> <code>"
                    + escape(packageName) + "</code></p>");
        }
    }

    private String readDocument(String relativePath) throws IOException {
        ClassLoader classLoader = DocumentationLoader.class.getClassLoader();
        try (InputStream resource = classLoader.getResourceAsStream(relativePath)) {
            if (resource != null) {
                return new String(resource.readAllBytes(), StandardCharsets.UTF_8);
            }
        }

        Path directory = Paths.get("").toAbsolutePath();
        for (int level = 0; level <= MAX_PARENT_SEARCH && directory != null; level++) {
            Path candidate = directory.resolve(relativePath).normalize();
            if (Files.isRegularFile(candidate)) {
                return Files.readString(candidate, StandardCharsets.UTF_8);
            }
            directory = directory.getParent();
        }
        throw new IOException("Document not found: " + relativePath);
    }

    private String extractSection(String markdown, String heading) {
        String marker = "## " + heading;
        int headingStart = markdown.indexOf(marker);
        if (headingStart < 0) {
            throw new IllegalArgumentException("Section not found: " + heading);
        }
        int contentStart = markdown.indexOf('\n', headingStart);
        if (contentStart < 0) {
            return "";
        }
        int nextSection = markdown.indexOf("\n## ", contentStart + 1);
        String section = nextSection < 0 ? markdown.substring(contentStart + 1)
                : markdown.substring(contentStart + 1, nextSection);
        return section.trim();
    }

    private String markdownToHtml(String markdown) {
        StringBuilder body = new StringBuilder();
        StringBuilder paragraph = new StringBuilder();
        StringBuilder listItem = new StringBuilder();
        StringBuilder code = new StringBuilder();
        boolean listOpen = false;
        boolean codeOpen = false;

        for (String line : markdown.split("\\R")) {
            String trimmed = line.trim();
            if (trimmed.startsWith("```")) {
                if (codeOpen) {
                    body.append("<pre>").append(code).append("</pre>");
                    code.setLength(0);
                    codeOpen = false;
                } else {
                    appendParagraph(body, paragraph);
                    if (listOpen) {
                        appendListItem(body, listItem);
                        body.append("</ul>");
                        listOpen = false;
                    }
                    codeOpen = true;
                }
            } else if (codeOpen) {
                code.append(escape(line)).append('\n');
            } else if (trimmed.isEmpty()) {
                appendParagraph(body, paragraph);
                if (listOpen) {
                    appendListItem(body, listItem);
                    body.append("</ul>");
                    listOpen = false;
                }
            } else if (trimmed.startsWith("# ")) {
                appendParagraph(body, paragraph);
                body.append("<h1>").append(inline(trimmed.substring(2))).append("</h1>");
            } else if (trimmed.startsWith("## ")) {
                appendParagraph(body, paragraph);
                body.append("<h2>").append(inline(trimmed.substring(3))).append("</h2>");
            } else if (trimmed.startsWith("### ")) {
                appendParagraph(body, paragraph);
                body.append("<h3>").append(inline(trimmed.substring(4))).append("</h3>");
            } else if (trimmed.startsWith("- ")) {
                appendParagraph(body, paragraph);
                if (!listOpen) {
                    body.append("<ul>");
                    listOpen = true;
                }
                appendListItem(body, listItem);
                listItem.append(trimmed.substring(2));
            } else {
                StringBuilder target = listOpen ? listItem : paragraph;
                if (target.length() > 0) {
                    target.append(' ');
                }
                target.append(trimmed);
            }
        }

        appendParagraph(body, paragraph);
        if (listOpen) {
            appendListItem(body, listItem);
            body.append("</ul>");
        }
        if (codeOpen) {
            body.append("<pre>").append(code).append("</pre>");
        }
        return htmlPage(body.toString());
    }

    private void appendParagraph(StringBuilder body, StringBuilder paragraph) {
        if (paragraph.length() > 0) {
            body.append("<p>").append(inline(paragraph.toString())).append("</p>");
            paragraph.setLength(0);
        }
    }

    private void appendListItem(StringBuilder body, StringBuilder listItem) {
        if (listItem.length() > 0) {
            body.append("<li>").append(inline(listItem.toString())).append("</li>");
            listItem.setLength(0);
        }
    }

    private String inline(String value) {
        return escape(value)
                .replaceAll("\\*\\*([^*]+)\\*\\*", "<strong>$1</strong>")
                .replaceAll("`([^`]+)`", "<code>$1</code>")
                .replaceAll("\\[([^]]+)]\\([^)]+\\)", "$1");
    }

    private String htmlPage(String body) {
        return "<html><head><style>"
                + "body{font-family:sans-serif;color:#263238;margin:18px;line-height:1.5;}"
                + "h1{color:#16324f;font-size:24px;margin:0 0 12px;}"
                + "h2{color:#28536b;font-size:17px;margin-top:20px;}"
                + "h3{color:#3b6478;font-size:14px;margin-top:18px;}"
                + "p,li{font-size:13px;}code{background:#edf2f4;padding:2px;color:#7b2d26;}"
                + "pre{font-family:monospace;font-size:12px;background:#f4f7f8;"
                + "border:1px solid #cfd8dc;padding:12px;color:#263238;}"
                + "</style></head><body>" + body + "</body></html>";
    }

    static String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
