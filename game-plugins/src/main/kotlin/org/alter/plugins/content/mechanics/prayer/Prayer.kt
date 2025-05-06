package org.alter.plugins.content.mechanics.prayer

/**
 * @author Tom <rspsmods@gmail.com>
 */
enum class Prayer {
    THICK_SKIN(
        item = 20803,
        named = "Thick Skin",
        child = 9,
        quickPrayerSlot = 0,
        varbit = 4104,
        level = 1,
        sound = 2690,
        drainEffect = 3,
        group = PrayerGroup.DEFENCE,
        overlap = arrayOf(PrayerGroup.COMBAT),
    ),

    BURST_OF_STRENGTH(
        item = 20804,
        named = "Burst of Strength",
        child = 10,
        quickPrayerSlot = 1,
        varbit = 4105,
        level = 4,
        sound = 2688,
        drainEffect = 3,
        group = PrayerGroup.STRENGTH,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    CLARITY_OF_THOUGHT(
        item = 20805,
        named = "Clarity of Thought",
        child = 11,
        quickPrayerSlot = 2,
        varbit = 4106,
        level = 7,
        sound = 2664,
        drainEffect = 3,
        group = PrayerGroup.ATTACK,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    SHARP_EYE(
        item = 20821,
        named = "Sharp Eye",
        child = 27,
        quickPrayerSlot = 18,
        varbit = 4122,
        level = 8,
        sound = 2685,
        drainEffect = 3,
        group = PrayerGroup.RANGED,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    MYSTIC_WILL(
        item = 20822,
        named = "Mystic Will",
        child = 30,
        quickPrayerSlot = 19,
        varbit = 4123,
        level = 9,
        sound = 2670,
        drainEffect = 3,
        group = PrayerGroup.MAGIC,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.RANGED, PrayerGroup.COMBAT),
    ),

    ROCK_SKIN(
        item = 20806,
        named = "Rock Skin",
        child = 12,
        quickPrayerSlot = 3,
        varbit = 4107,
        level = 10,
        sound = 2684,
        drainEffect = 6,
        group = PrayerGroup.DEFENCE,
        overlap = arrayOf(PrayerGroup.COMBAT),
    ),

    SUPERHUMAN_STRENGTH(
        item = 20807,
        named = "Superhuman Strength",
        child = 13,
        quickPrayerSlot = 4,
        varbit = 4108,
        level = 13,
        sound = 2689,
        drainEffect = 6,
        group = PrayerGroup.STRENGTH,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    IMPROVED_REFLEXES(
        item = 20808,
        named = "Improved Reflexes",
        child = 14,
        quickPrayerSlot = 5,
        varbit = 4109,
        level = 16,
        sound = 2662,
        drainEffect = 6,
        group = PrayerGroup.ATTACK,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    RAPID_RESTORE(
        item = 20809,
        named = "Rapid Restore",
        child = 15,
        quickPrayerSlot = 6,
        varbit = 4110,
        level = 19,
        sound = 2679,
        drainEffect = 1,
        group = null,
        overlap = arrayOf(),
    ),

    RAPID_HEAL(
        item = 20810,
        named = "Rapid Heal",
        child = 16,
        quickPrayerSlot = 7,
        varbit = 4111,
        level = 22,
        sound = 2678,
        drainEffect = 2,
        group = null,
        overlap = arrayOf(),
    ),

    PROTECT_ITEM(
        item = 20811,
        named = "Protect Item",
        child = 17,
        quickPrayerSlot = 8,
        varbit = 4112,
        level = 25,
        sound = 1982,
        drainEffect = 2,
        group = null,
        overlap = arrayOf(),
    ),

    HAWK_EYE(
        item = 20823,
        named = "Hawk Eye",
        child = 28,
        quickPrayerSlot = 20,
        varbit = 4124,
        level = 26,
        sound = 2666,
        drainEffect = 6,
        group = PrayerGroup.RANGED,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    MYSTIC_LORE(
        item = 20824,
        named = "Mystic Lore",
        child = 31,
        quickPrayerSlot = 21,
        varbit = 4125,
        level = 27,
        sound = 2668,
        drainEffect = 6,
        group = PrayerGroup.MAGIC,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.RANGED, PrayerGroup.COMBAT),
    ),

    STEEL_SKIN(
        item = 20812,
        named = "Steel Skin",
        child = 18,
        quickPrayerSlot = 9,
        varbit = 4113,
        level = 28,
        sound = 2687,
        drainEffect = 12,
        group = PrayerGroup.DEFENCE,
        overlap = arrayOf(PrayerGroup.COMBAT),
    ),

    ULTIMATE_STRENGTH(
        item = 20813,
        named = "Ultimate Strength",
        child = 19,
        quickPrayerSlot = 10,
        varbit = 4114,
        level = 31,
        sound = 2691,
        drainEffect = 12,
        group = PrayerGroup.STRENGTH,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    INCREDIBLE_REFLEXES(
        item = 20814,
        named = "Incredible Reflexes",
        child = 20,
        quickPrayerSlot = 11,
        varbit = 4115,
        level = 34,
        sound = 2667,
        drainEffect = 12,
        group = PrayerGroup.ATTACK,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    PROTECT_FROM_MAGIC(
        item = 20815,
        named = "Protect from Magic",
        child = 21,
        quickPrayerSlot = 12,
        varbit = 4116,
        level = 37,
        sound = 2675,
        drainEffect = 12,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    PROTECT_FROM_MISSILES(
        item = 20816,
        named = "Protect from Missiles",
        child = 22,
        quickPrayerSlot = 13,
        varbit = 4117,
        level = 40,
        sound = 2677,
        drainEffect = 12,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    PROTECT_FROM_MELEE(
        item = 20817,
        named = "Protect from Melee",
        child = 23,
        quickPrayerSlot = 14,
        varbit = 4118,
        level = 43,
        sound = 2676,
        drainEffect = 12,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    EAGLE_EYE(
        item = 20825,
        named = "Eagle Eye",
        child = 29,
        quickPrayerSlot = 22,
        varbit = 4126,
        level = 44,
        sound = 2665,
        drainEffect = 12,
        group = PrayerGroup.RANGED,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    MYSTIC_MIGHT(
        item = 20826,
        named = "Mystic Might",
        child = 32,
        quickPrayerSlot = 23,
        varbit = 4127,
        level = 45,
        sound = 2669,
        drainEffect = 12,
        group = PrayerGroup.MAGIC,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.RANGED, PrayerGroup.COMBAT),
    ),

    RETRIBUTION(
        item = 20818,
        named = "Retribution",
        child = 24,
        quickPrayerSlot = 15,
        varbit = 4119,
        level = 46,
        sound = 2682,
        drainEffect = 3,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    REDEMPTION(
        item = 20819,
        named = "Redemption",
        child = 25,
        quickPrayerSlot = 16,
        varbit = 4120,
        level = 49,
        sound = 2680,
        drainEffect = 6,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    SMITE(
        item = 20820,
        named = "Smite",
        child = 26,
        quickPrayerSlot = 26,
        varbit = 4121,
        level = 52,
        sound = 2686,
        drainEffect = 18,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    PRESERVE(
        item = 20831,
        named = "Preserve",
        child = 37,
        quickPrayerSlot = 28,
        varbit = 5466,
        level = 55,
        sound = 3825,
        drainEffect = 3,
        group = null,
        overlap = arrayOf(),
    ),

    CHIVALRY(
        item = 20828,
        named = "Chivalry",
        child = 34,
        quickPrayerSlot = 25,
        varbit = 4128,
        level = 60,
        defenceLevel = 65,
        sound = 3826,
        drainEffect = 24,
        group = PrayerGroup.COMBAT,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.DEFENCE, PrayerGroup.RANGED, PrayerGroup.MAGIC),
    ),

    PIETY(
        item = 20829,
        named = "Piety",
        child = 35,
        quickPrayerSlot = 26,
        varbit = 4129,
        level = 70,
        defenceLevel = 70,
        sound = 3825,
        drainEffect = 24,
        group = PrayerGroup.COMBAT,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.DEFENCE, PrayerGroup.RANGED, PrayerGroup.MAGIC),
    ),

    RIGOUR(
        item = 20827,
        named = "Rigour",
        child = 33,
        quickPrayerSlot = 24,
        varbit = 5464,
        level = 74,
        defenceLevel = 70,
        sound = 3825,
        drainEffect = 24,
        group = PrayerGroup.COMBAT,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.DEFENCE, PrayerGroup.RANGED, PrayerGroup.MAGIC),
    ),

    AUGURY(
        item = 20830,
        named = "Augury",
        child = 36,
        quickPrayerSlot = 27,
        varbit = 5465,
        level = 77,
        defenceLevel = 70,
        sound = 3825,
        drainEffect = 24,
        group = PrayerGroup.COMBAT,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.DEFENCE, PrayerGroup.RANGED, PrayerGroup.MAGIC),
    ),
    ;

    val item: Int
    val named: String
    val child: Int
    val quickPrayerSlot: Int
    val varbit: Int
    val level: Int
    val defenceLevel: Int
    val sound: Int
    val drainEffect: Int
    val group: PrayerGroup?
    val overlap: Array<out PrayerGroup>

    constructor(
        item: Int,
        named: String,
        child: Int,
        quickPrayerSlot: Int,
        varbit: Int,
        level: Int,
        defenceLevel: Int = 1,
        sound: Int,
        drainEffect: Int,
        group: PrayerGroup?,
        vararg overlap: PrayerGroup
    ) {
        this.item = item
        this.named = named
        this.child = child
        this.quickPrayerSlot = quickPrayerSlot
        this.varbit = varbit
        this.level = level
        this.defenceLevel = defenceLevel
        this.sound = sound
        this.drainEffect = drainEffect
        this.group = group
        this.overlap = overlap
    }

    companion object {
        val values = enumValues<Prayer>()
    }

    override fun toString(): String {
        return "Prayer(item=$item, named='$named', child=$child, quickPrayerSlot=$quickPrayerSlot, varbit=$varbit, level=$level, defenceLevel=$defenceLevel, sound=$sound, drainEffect=$drainEffect, group=$group, overlap=${overlap.contentToString()})"
    }
}
