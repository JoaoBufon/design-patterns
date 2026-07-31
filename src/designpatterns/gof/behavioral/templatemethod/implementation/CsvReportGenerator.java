package designpatterns.gof.behavioral.templatemethod.implementation;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class CsvReportGenerator extends ReportGenerator {

    @Override
    protected String formatHeader(String title) {
        return "RELATORIO;" + escape(title) + "\nITEM;DESCRICAO\n";
    }

    @Override
    protected String formatBody(List<String> entries) {
        return IntStream.range(0, entries.size())
                .mapToObj(index -> (index + 1) + ";" + escape(entries.get(index)))
                .collect(Collectors.joining("\n", "", "\n"));
    }

    @Override
    protected String formatFooter(int totalEntries) {
        return "TOTAL;" + totalEntries;
    }

    private String escape(String value) {
        return value.replace(";", ",").replace("\n", " ");
    }
}
