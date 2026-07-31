package designpatterns.gof.behavioral.templatemethod.implementation;

import java.util.List;

/** Abstract class fixing the report-generation algorithm. */
public abstract class ReportGenerator {

    public final String generate(String title, List<String> entries) {
        validate(title, entries);
        return formatHeader(title) + formatBody(entries) + formatFooter(entries.size());
    }

    private void validate(String title, List<String> entries) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }
        if (entries == null || entries.isEmpty()) {
            throw new IllegalArgumentException("Informe pelo menos um item.");
        }
    }

    protected abstract String formatHeader(String title);

    protected abstract String formatBody(List<String> entries);

    /** Optional hook with a useful default. */
    protected String formatFooter(int totalEntries) {
        return "";
    }
}
