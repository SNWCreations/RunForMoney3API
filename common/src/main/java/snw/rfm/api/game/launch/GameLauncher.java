package snw.rfm.api.game.launch;

import snw.rfm.api.abc.ILevel;
import snw.rfm.api.game.IGame;
import snw.rfm.api.game.IGameTeamManager;
import snw.rfm.api.game.extra.AbandonBlockLocationProvider;
import snw.rfm.api.game.extra.PrisonLocationProvider;
import snw.rfm.api.game.init.GameInitialDataProvider;
import snw.rfm.api.game.teaming.IGamePlayerGroupManager;
import snw.rfm.api.util.Either;

import java.util.Collection;

public interface GameLauncher extends AbandonBlockLocationProvider, PrisonLocationProvider {
    GameInitialDataProvider.Mutable getInitialDataProvider();

    IGameTeamManager getTeamManager();

    IGamePlayerGroupManager<?> getPlayerGroupManager();

    Either<? extends IGame, Collection<String>> startGame(ILevel level);
}
