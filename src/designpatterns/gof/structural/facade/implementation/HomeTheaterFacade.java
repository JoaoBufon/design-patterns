package designpatterns.gof.structural.facade.implementation;

import java.util.Objects;

/** Simplified entry point that coordinates all home-theater subsystems. */
public final class HomeTheaterFacade {

    private final Projector projector;
    private final SoundSystem soundSystem;
    private final StreamingPlayer player;

    public HomeTheaterFacade(Projector projector, SoundSystem soundSystem,
            StreamingPlayer player) {
        this.projector = Objects.requireNonNull(projector);
        this.soundSystem = Objects.requireNonNull(soundSystem);
        this.player = Objects.requireNonNull(player);
    }

    public String watchMovie(String movie) {
        if (movie == null || movie.isBlank()) {
            throw new IllegalArgumentException("Informe o nome do filme.");
        }
        return String.join("\n", "Preparando a sessão...", projector.turnOn(),
                soundSystem.turnOn(35), player.play(movie));
    }

    public String endMovie() {
        return String.join("\n", "Encerrando a sessão...", player.stop(),
                soundSystem.turnOff(), projector.turnOff());
    }

    public boolean isActive() {
        return projector.isOn() || soundSystem.getVolume() > 0 || player.isPlaying();
    }
}
