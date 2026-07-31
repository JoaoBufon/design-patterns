package designpatterns.gof.structural.facade.implementation;

/** Media subsystem hidden behind the facade. */
public final class StreamingPlayer {

    private String currentMovie;

    public String play(String movie) {
        currentMovie = movie;
        return "Reproduzindo \"" + movie + "\".";
    }

    public String stop() {
        String stoppedMovie = currentMovie;
        currentMovie = null;
        return stoppedMovie == null ? "O player já estava parado."
                : "Reprodução de \"" + stoppedMovie + "\" encerrada.";
    }

    public boolean isPlaying() {
        return currentMovie != null;
    }
}
