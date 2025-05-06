package org.alter.plugins.content.mechanics.prayer

import dev.openrune.cache.CacheManager
import dev.openrune.cache.filestore.definition.data.EnumType
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap

/**
 * @author Tom <rspsmods@gmail.com>
 */
enum class Prayer(
    val item: Int,
    val varbit: Int,
    val defenceLevel: Int = 1,
    val drainEffect: Int,
    val group: PrayerGroup?,
    vararg val overlap: PrayerGroup,
) {
    THICK_SKIN(
        item = 20803,
        varbit = 4104,
        drainEffect = 3,
        group = PrayerGroup.DEFENCE,
        overlap = arrayOf(PrayerGroup.COMBAT),
    ),

    BURST_OF_STRENGTH(
        item = 20804,
        varbit = 4105,
        drainEffect = 3,
        group = PrayerGroup.STRENGTH,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    CLARITY_OF_THOUGHT(
        item = 20805,
        varbit = 4106,
        drainEffect = 3,
        group = PrayerGroup.ATTACK,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    SHARP_EYE(
        item = 20821,
        varbit = 4122,
        drainEffect = 3,
        group = PrayerGroup.RANGED,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    MYSTIC_WILL(
        item = 20822,
        varbit = 4123,
        drainEffect = 3,
        group = PrayerGroup.MAGIC,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.RANGED, PrayerGroup.COMBAT),
    ),

    ROCK_SKIN(
        item = 20806,
        varbit = 4107,
        drainEffect = 6,
        group = PrayerGroup.DEFENCE,
        overlap = arrayOf(PrayerGroup.COMBAT),
    ),

    SUPERHUMAN_STRENGTH(
        item = 20807,
        varbit = 4108,
        drainEffect = 6,
        group = PrayerGroup.STRENGTH,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    IMPROVED_REFLEXES(
        item = 20808,
        varbit = 4109,
        drainEffect = 6,
        group = PrayerGroup.ATTACK,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    RAPID_RESTORE(
        item = 20809,
        varbit = 4110,
        drainEffect = 1,
        group = null,
        overlap = arrayOf(),
    ),

    RAPID_HEAL(
        item = 20810,
        varbit = 4111,
        drainEffect = 2,
        group = null,
        overlap = arrayOf(),
    ),

    PROTECT_ITEM(
        item = 20811,
        varbit = 4112,
        drainEffect = 2,
        group = null,
        overlap = arrayOf(),
    ),

    HAWK_EYE(
        item = 20823,
        varbit = 4124,
        drainEffect = 6,
        group = PrayerGroup.RANGED,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    MYSTIC_LORE(
        item = 20824,
        varbit = 4125,
        drainEffect = 6,
        group = PrayerGroup.MAGIC,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.RANGED, PrayerGroup.COMBAT),
    ),

    STEEL_SKIN(
        item = 20812,
        varbit = 4113,
        drainEffect = 12,
        group = PrayerGroup.DEFENCE,
        overlap = arrayOf(PrayerGroup.COMBAT),
    ),

    ULTIMATE_STRENGTH(
        item = 20813,
        varbit = 4114,
        drainEffect = 12,
        group = PrayerGroup.STRENGTH,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    INCREDIBLE_REFLEXES(
        item = 20814,
        varbit = 4115,
        drainEffect = 12,
        group = PrayerGroup.ATTACK,
        overlap = arrayOf(PrayerGroup.RANGED, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    PROTECT_FROM_MAGIC(
        item = 20815,
        varbit = 4116,
        drainEffect = 12,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    PROTECT_FROM_MISSILES(
        item = 20816,
        varbit = 4117,
        drainEffect = 12,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    PROTECT_FROM_MELEE(
        item = 20817,
        varbit = 4118,
        drainEffect = 12,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    EAGLE_EYE(
        item = 20825,
        varbit = 4126,
        drainEffect = 12,
        group = PrayerGroup.RANGED,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.MAGIC, PrayerGroup.COMBAT),
    ),

    MYSTIC_MIGHT(
        item = 20826,
        varbit = 4127,
        drainEffect = 12,
        group = PrayerGroup.MAGIC,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.RANGED, PrayerGroup.COMBAT),
    ),

    RETRIBUTION(
        item = 20818,
        varbit = 4119,
        drainEffect = 3,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    REDEMPTION(
        item = 20819,
        varbit = 4120,
        drainEffect = 6,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    SMITE(
        item = 20820,
        varbit = 4121,
        drainEffect = 18,
        group = PrayerGroup.OVERHEAD,
        overlap = arrayOf(),
    ),

    PRESERVE(
        item = 20831,
        varbit = 5466,
        drainEffect = 3,
        group = null,
        overlap = arrayOf(),
    ),

    CHIVALRY(
        item = 20828,
        varbit = 4128,
        defenceLevel = 65,
        drainEffect = 24,
        group = PrayerGroup.COMBAT,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.DEFENCE, PrayerGroup.RANGED, PrayerGroup.MAGIC),
    ),

    PIETY(
        item = 20829,
        varbit = 4129,
        defenceLevel = 70,
        drainEffect = 24,
        group = PrayerGroup.COMBAT,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.DEFENCE, PrayerGroup.RANGED, PrayerGroup.MAGIC),
    ),

    RIGOUR(
        item = 20827,
        varbit = 5464,
        defenceLevel = 70,
        drainEffect = 24,
        group = PrayerGroup.COMBAT,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.DEFENCE, PrayerGroup.RANGED, PrayerGroup.MAGIC),
    ),

    AUGURY(
        item = 20830,
        varbit = 5465,
        defenceLevel = 70,
        drainEffect = 24,
        group = PrayerGroup.COMBAT,
        overlap = arrayOf(PrayerGroup.ATTACK, PrayerGroup.STRENGTH, PrayerGroup.DEFENCE, PrayerGroup.RANGED, PrayerGroup.MAGIC),
    ),
    ;

    val named: String
    val child: Int
    val quickPrayerSlot: Int
    val level: Int
    val sound: Int

    init {
        /*
enum_3341-deadeye
enum_3342-mystic vigour
enum_3343-deadeye+mystic vigour
enum_4956-only old prayers
         */
//        val varbitData = CacheManager.getVarbit(varbit)
//        val prayerData = CacheManager.getEnum(4956)
//        val itemId: Int = (prayerData.values.filter { it.key == varbitData.startBit }.values.toList().firstOrNull()?:-1) as Int
        //this hits.
//        println(itemId)
//        println(item)
//        if(itemId != item)
//            println("MISS")
//        else
//            println("HIT")
        val item = CacheManager.getItem(item)
        val params = item.params!!
        this.named = params.get(1752).toString()
        this.child = (params.get(1751) as Int) and 0xFFFF
        this.quickPrayerSlot = params.get(630) as Int
        this.level = params.get(1753) as Int
        this.sound = params.get(1755) as Int

        val attackEnum = CacheManager.getEnum(866)
        val isAttack = quickPrayerSlot in attackEnum.values
        val strengthEnum = CacheManager.getEnum(867)
        val isStrength = quickPrayerSlot in strengthEnum.values
        val defenceEnum = CacheManager.getEnum(868)
        val isDefense = quickPrayerSlot in defenceEnum.values
        val overheadEnum = CacheManager.getEnum(869)
        val isOverhead = quickPrayerSlot in overheadEnum.values
        println(named)
        println("""
    |Prayers status:
    |  Attack:   $isAttack
    |  Strength: $isStrength
    |  Defense:  $isDefense
    |  Overhead: $isOverhead
""".trimMargin())
        println(group)
        println(overlap.contentToString())
        println("--------")
    }

    companion object {
        val values = enumValues<Prayer>()
        val collisions = Int2ObjectOpenHashMap<List<Prayer>>()

        init {
            Prayer.collisions.putAll(Prayer.loadMappedCollisions(Prayer.values.toList()))
        }

        private fun loadMappedCollisions(prayers: Iterable<Prayer>): Map<Int, List<Prayer>> {
            val attack = load(prayers, CacheManager.getEnum(866))
            val strength = load(prayers, CacheManager.getEnum(867))
            val defence = load(prayers, CacheManager.getEnum(868))
            val overhead = load(prayers, CacheManager.getEnum(869))

            val collisions = Int2ObjectOpenHashMap<List<Prayer>>()
            for (prayer in prayers) {
                val collision = mutableListOf<Prayer>()
                if (prayer in attack) {
                    collision += attack
                }
                if (prayer in strength) {
                    collision += strength
                }
                if (prayer in defence) {
                    collision += defence
                }
                if (prayer in overhead) {
                    collision += overhead
                }
                if (collision.isNotEmpty()) {
                    collisions[prayer.quickPrayerSlot] = collision.distinct()
                }
            }
            return collisions
        }

        private fun load(prayers: Iterable<Prayer>, enumType: EnumType): List<Prayer> {
            val enum: Int2ObjectOpenHashMap<Any> = enumType.values
            val ids = hashSetOf<Int>()
            for ((id, flag) in enum) {
//                if (flag) { //TODO ADVO: Not needed since all values are true.
                    ids += id
//                }
            }
            return prayers.filter { it.quickPrayerSlot in ids }
        }
    }

    override fun toString(): String {
        return "Prayer(item=$item, named='$named', child=$child, quickPrayerSlot=$quickPrayerSlot, varbit=$varbit, level=$level, defenceLevel=$defenceLevel, sound=$sound, drainEffect=$drainEffect, group=$group, overlap=${overlap.contentToString()})"
    }
}
