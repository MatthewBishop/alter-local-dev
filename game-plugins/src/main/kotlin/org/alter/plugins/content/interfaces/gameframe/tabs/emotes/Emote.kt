package org.alter.plugins.content.interfaces.emotes

/**
 * @author Tom <rspsmods@gmail.com>
 */
enum class Emote(
    val slot: Int,
    val anim: Int,
    val gfx: Int = -1,
    val varbit: Int = -1,
    val requiredVarbitValue: Int = 1,
    val unlockDescription: String? = null,
) {
    YES(slot = 0, anim = 855),
    NO(slot = 1, anim = 856),
    BOW(slot = 2, anim = 858),
    ANGRY(slot = 3, anim = 859),
    THINK(slot = 4, anim = 857),
    WAVE(slot = 5, anim = 863),
    SHRUG(slot = 6, anim = 2113),
    CHEER(slot = 7, anim = 862),
    BECKON(slot = 8, anim = 864),
    LAUGH(slot = 9, anim = 861),
    JUMP_FOR_JOY(slot = 10, anim = 2109),
    YAWN(slot = 11, anim = 2111),
    DANCE(slot = 12, anim = 866),
    JIG(slot = 13, anim = 2106),
    SPIN(slot = 14, anim = 2107),
    HEADBANG(slot = 15, anim = 2108),
    CRY(slot = 16, anim = 860),
    BLOW_KISS(slot = 17, anim = 1374, gfx = 574),
    PANIC(slot = 18, anim = 2105),
    RASPBERRY(slot = 19, anim = 2110),
    CLAP(slot = 20, anim = 865),
    SALUTE(slot = 21, anim = 2112),
    GOBLIN_BOW(slot = 22, anim = 2127, varbit = 532, requiredVarbitValue = 7),
    GOBLIN_SALUTE(slot = 23, anim = 2128, varbit = 532, requiredVarbitValue = 7),
    GLASS_BOX(slot = 24, anim = 1131, varbit = 1368),
    CLIMB_ROPE(slot = 25, anim = 1130, varbit = 1369),
    LEAN(slot = 26, anim = 1129, varbit = 1370),
    GLASS_WALL(slot = 27, anim = 1128, varbit = 1367),
    IDEA(slot = 28, anim = 4276, gfx = 712, varbit = 2311),
    STAMP(slot = 29, anim = 1745, varbit = 2312),
    FLAP(slot = 30, anim = 4280, varbit = 2309),
    SLAP_HEAD(slot = 31, anim = 4275, varbit = 2310),
    ZOMBIE_WALK(slot = 32, anim = 3544, varbit = 1921),
    ZOMBIE_DANCE(slot = 33, anim = 3543, varbit = 1920),
    SCARED(slot = 34, anim = 2836, varbit = 1371),
    RABBIT_HOP(slot = 35, anim = 6111, varbit = 2055), //
    SIT_UP(slot = 36, anim = 2763, varbit = 4732),
    PUSH_UP(slot = 37, anim = 2762, varbit = 4732),
    STAR_JUMP(slot = 38, anim = 2761, varbit = 4732),
    JOG(slot = 39, anim = 2764, varbit = 4732),
    FLEX(slot = 40, anim = 8917, gfx = -1, varbit = 12062),
    ZOMBIE_HAND(slot = 41, anim = 1708, gfx = 320, varbit = 1000),
    HYPERMOBILE_DRINKER(slot = 42, anim = 7131, varbit = 4802),
    SKILLCAPE(slot = 43, anim = -1), // @TODO
    AIR_GUITAR(slot = 44, anim = 4751, gfx = 1239, varbit = 4673),
    URI_TRANSFORM(slot = 45, anim = -1, gfx = -1, varbit = 5104), // @TODO
    SMOOTH_DANCE(slot = 46, anim = 7533, varbit = 5597),
    CRAZY_DANCE(slot = 47, anim = 7536, varbit = 5598),

    // bronze, silver, and gold shield, referencing the 3, 6, and 12 month packages from the Premier Club.
    PREMIER_SHIELD(slot = 48, anim = 7751, gfx = 1412, varbit = 6041),
    EXPLORE(slot = 49, anim = 8541, varbit = 10115), // @TODO

    // Twisted gfx: 1749 | TrailBlazer gfx: 1835
    // Varbit: 11757 -> 3 for Twisted, 6 for trailblazer, 9 for shattered
    RELIC_UNLOCKED(slot = 50, anim = 8524, gfx = 1835, varbit = 11757, requiredVarbitValue = 9), // @TODO unlockDescription = "You can't use that emote unless you have stored a tier 3 relichunter \n outfit on the outfitstand in your player owned house League Hall."
    PARTY(slot = 51, anim = 10031, gfx = 2365, varbit = 6550),
    ;

    companion object {
        val values = enumValues<Emote>()
    }
}
