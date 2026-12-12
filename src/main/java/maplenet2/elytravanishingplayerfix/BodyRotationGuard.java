package maplenet2.elytravanishingplayerfix;

import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;

/**
 * Safety net. Minecraft works out each body rotation from the one before, so a single NaN keeps a player invisible
 * until they rejoin. Just before a player is drawn, this replaces any rotation that isn't a real number.
 */
@EventBusSubscriber(modid = ElytraVanishingPlayerFix.MOD_ID, value = Dist.CLIENT)
public final class BodyRotationGuard {
    private static boolean logged;

    private BodyRotationGuard() {
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void beforePlayerIsDrawn(RenderPlayerEvent.Pre event) {
        repair(event.getEntity());
    }

    static void repair(Player player) {
        if (Float.isFinite(player.yBodyRot) && Float.isFinite(player.yBodyRotO)
                && Float.isFinite(player.yHeadRot) && Float.isFinite(player.yHeadRotO)) {
            return;
        }
        float facing = Float.isFinite(player.getYRot()) ? player.getYRot() : 0.0F;
        player.yBodyRot = orElse(player.yBodyRot, facing);
        player.yBodyRotO = orElse(player.yBodyRotO, player.yBodyRot);
        player.yHeadRot = orElse(player.yHeadRot, facing);
        player.yHeadRotO = orElse(player.yHeadRotO, player.yHeadRot);
        if (!logged) {
            logged = true;
            ElytraVanishingPlayerFix.LOGGER.warn(
                    "Repaired a broken (NaN) body rotation, probably set by another mod. Logged once per launch.");
        }
    }

    private static float orElse(float value, float fallback) {
        return Float.isFinite(value) ? value : fallback;
    }
}
