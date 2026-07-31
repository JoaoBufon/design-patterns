package designpatterns.gof.creational.singleton.implementation;

/**
 * Thread-safe, lazily initialized singleton using the initialization-on-demand holder idiom.
 */
public final class ApplicationSettings {

    private String theme = "Claro";
    private int updateCount;

    private ApplicationSettings() {
    }

    private static final class InstanceHolder {
        private static final ApplicationSettings INSTANCE = new ApplicationSettings();
    }

    public static ApplicationSettings getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public synchronized String getTheme() {
        return theme;
    }

    public synchronized int getUpdateCount() {
        return updateCount;
    }

    public synchronized void setTheme(String theme) {
        if (theme == null || theme.isBlank()) {
            throw new IllegalArgumentException("O tema é obrigatório.");
        }
        this.theme = theme;
        updateCount++;
    }
}
