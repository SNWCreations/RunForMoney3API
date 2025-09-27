package snw.rfm.api.game;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import snw.rfm.api.util.ObjBooleanConsumer;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.util.function.Predicate;

/**
 * The class which describes the abilities that a player could have. <br>
 * The conditions given in docs of the member variable can be applied to common game,
 *  but not always true in some cases. <br>
 * The values in this class are <b>NOT</b> reliable if the player is not online.
 *
 * @apiNote Every field in this class must have an {@link EquivalentTo} annotation which points to their own
 *          {@link VarHandleEnum} equivalent.
 */
@Data
public class GamePlayerAbilities {
    /**
     * Determines if the player should be considered as a regular player.<br>
     * This will be {@code false} if the player was abandoned from the game,
     * but should be {@code true} in <b>ANY OTHER</b> cases.
     */
    @EquivalentTo(VarHandleEnum.IN_GAME)
    private boolean inGame;

    /**
     * Determines if the player may be caught by others who can catch players. <br>
     * This will be false only if the player was not a runner.
     */
    @EquivalentTo(VarHandleEnum.MAY_BE_CAUGHT)
    private boolean mayBeCaught;

    /**
     * Determines if the player could be caught by others who can catch players.<br>
     * This will be {@code false} if:
     * <ul>
     *   <li>The player was a runner but was caught</li>
     *   <li>The player was not a runner</li>
     * </ul>
     */
    @EquivalentTo(VarHandleEnum.CAN_BE_CAUGHT)
    private boolean canBeCaught;

    /**
     * Determines if the player can catch other players who can be caught.<br>
     * This will be {@code false} if the player was not a hunter.
     */
    @EquivalentTo(VarHandleEnum.CAN_CATCH_OTHERS)
    private boolean canCatchOthers;

    /**
     * Determines if the player can abandon the game.<br>
     * This will be {@code false} if the player was not a runner.
     */
    @EquivalentTo(VarHandleEnum.CAN_ABANDON)
    private boolean canAbandon;

    /**
     * Determines if the player can receive notifications from the game.<br>
     * This will be {@code false} if the player was not a runner.
     */
    @EquivalentTo(VarHandleEnum.CAN_RECEIVE_NOTIFICATIONS)
    private boolean canReceiveNotifications;

    /**
     * The enum as a map of all known defined abilities, which also provides method to get/set underlying field value. <br>
     * Currently used for commands.
     *
     * @apiNote Every field in {@link GamePlayerAbilities} must have an {@link EquivalentTo} annotation
     *          which points to their own {@link VarHandleEnum} equivalent.
     */
    @RequiredArgsConstructor
    public enum VarHandleEnum {
        IN_GAME(GamePlayerAbilities::isInGame, GamePlayerAbilities::setInGame),
        MAY_BE_CAUGHT(GamePlayerAbilities::isMayBeCaught, GamePlayerAbilities::setMayBeCaught),
        CAN_BE_CAUGHT(GamePlayerAbilities::isCanBeCaught, GamePlayerAbilities::setCanBeCaught),
        CAN_CATCH_OTHERS(GamePlayerAbilities::isCanCatchOthers, GamePlayerAbilities::setCanCatchOthers),
        CAN_ABANDON(GamePlayerAbilities::isCanAbandon, GamePlayerAbilities::setCanAbandon),
        CAN_RECEIVE_NOTIFICATIONS(GamePlayerAbilities::isCanReceiveNotifications, GamePlayerAbilities::setCanReceiveNotifications)
        ;
        private final Predicate<GamePlayerAbilities> getter;
        private final ObjBooleanConsumer<GamePlayerAbilities> setter;

        public boolean get(GamePlayerAbilities abilities) {
            return getter.test(abilities);
        }

        public void set(GamePlayerAbilities abilities, boolean value) {
            setter.accept(abilities, value);
        }
    }

    /**
     * The annotation which is used to tell coder that which {@link VarHandleEnum} instance to related to
     *  the field in {@link GamePlayerAbilities} class.
     */
    @Target(ElementType.FIELD)
    public @interface EquivalentTo {
        VarHandleEnum value();
    }
}