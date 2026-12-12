package maplenet2.elytravanishingplayerfix;

/**
 * While a player glides, Minecraft 1.21.1 turns the model towards its direction of travel by
 * {@code Math.acos(cosine)}, where {@code cosine} compares where the player looks with where they are going.
 * In a straight glide those line up and rounding can leave the cosine just above 1. {@code acos} then returns NaN,
 * and a model rotated by NaN isn't drawn. Other mods that read the rotation can keep the NaN for good.
 */
public final class GlideAngle {
    private static boolean logged;

    private GlideAngle() {
    }

    /** Returns the cosine limited to the range {@code acos} accepts. Values already in range are unchanged. */
    public static double limitCosine(double cosine) {
        if (cosine >= -1.0D && cosine <= 1.0D) {
            return cosine;
        }
        if (!logged) {
            logged = true;
            ElytraVanishingPlayerFix.LOGGER.info(
                    "Corrected a glide angle that would have hidden a player (cosine {}). Logged once per launch.",
                    cosine);
        }
        // NaN fails both comparisons above and below, and lands on 1: no turn.
        return cosine < -1.0D ? -1.0D : 1.0D;
    }
}
