package designpatterns.gof.behavioral.templatemethod.implementation;

import java.util.List;
import java.util.stream.Collectors;

public final class HtmlReportGenerator extends ReportGenerator {

    @Override
    protected String formatHeader(String title) {
        return "<html>\n<h1>" + escape(title) + "</h1>\n<ul>\n";
    }

    @Override
    protected String formatBody(List<String> entries) {
        return entries.stream().map(entry -> "  <li>" + escape(entry) + "</li>")
                .collect(Collectors.joining("\n", "", "\n"));
    }

    @Override
    protected String formatFooter(int totalEntries) {
        return "</ul>\n<footer>Total: " + totalEntries + "</footer>\n</html>";
    }

    private String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
