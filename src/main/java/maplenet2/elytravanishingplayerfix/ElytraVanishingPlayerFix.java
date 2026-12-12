package maplenet2.elytravanishingplayerfix;

import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entry point. It does nothing itself and touches no client classes, so the mod is harmless on a dedicated server.
 *
 * @see GlideAngle the fix
 * @see BodyRotationGuard the safety net
 */
@Mod(ElytraVanishingPlayerFix.MOD_ID)
public final class ElytraVanishingPlayerFix {
    public static final String MOD_ID = "elytravanishingplayerfix";
    public static final Logger LOGGER = LoggerFactory.getLogger("Elytra Vanishing Player Fix");

    public ElytraVanishingPlayerFix() {
    }
}
