package org.alter.plugins.content.mechanics.prayer

import dev.openrune.cache.CacheManager
import dev.openrune.cache.filestore.definition.data.EnumType
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap

/**
 * @author Tom <rspsmods@gmail.com>
 */
object PrayerD {

    lateinit var overhead: List<Prayer>
    val values = values()
    val collisions = Int2ObjectOpenHashMap<List<Prayer>>()

    operator fun get(prayer: Prayer): List<Prayer> = collisions[prayer.quickPrayerSlot] ?: emptyList()

    init {
        collisions.putAll(loadMappedCollisions(values.toList()))
    }

    private fun loadMappedCollisions(prayers: Iterable<Prayer>): Map<Int, List<Prayer>> {
        val attack = load(prayers, CacheManager.getEnum(866))
        val strength = load(prayers, CacheManager.getEnum(867))
        val defence = load(prayers, CacheManager.getEnum(868))
        overhead = load(prayers, CacheManager.getEnum(869))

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

    fun values(): Array<Prayer> {
        return arrayOf(
            Prayer(
                item = 20803,
                varbit = 4104,
                drainEffect = 3,
            ),
            Prayer(
                item = 20804,
                varbit = 4105,
                drainEffect = 3,
            ),
            Prayer(
                item = 20805,
                varbit = 4106,
                drainEffect = 3,
            ),
            Prayer(
                item = 20821,
                varbit = 4122,
                drainEffect = 3,
            ),
            Prayer(
                item = 20822,
                varbit = 4123,
                drainEffect = 3,
            ),
            Prayer(
                item = 20806,
                varbit = 4107,
                drainEffect = 6,
            ),
            Prayer(
                item = 20807,
                varbit = 4108,
                drainEffect = 6,
            ),
            Prayer(
                item = 20808,
                varbit = 4109,
                drainEffect = 6,
            ),
            Prayer(
                item = 20809,
                varbit = 4110,
                drainEffect = 1,
            ),
            Prayer(
                item = 20810,
                varbit = 4111,
                drainEffect = 2,
            ),
            Prayer(
                item = 20811,
                varbit = 4112,
                drainEffect = 2,
            ),
            Prayer(
                item = 20823,
                varbit = 4124,
                drainEffect = 6,
            ),
            Prayer(
                item = 20824,
                varbit = 4125,
                drainEffect = 6,
            ),
            Prayer(
                item = 20812,
                varbit = 4113,
                drainEffect = 12,
            ),
            Prayer(
                item = 20813,
                varbit = 4114,
                drainEffect = 12,
            ),
            Prayer(
                item = 20814,
                varbit = 4115,
                drainEffect = 12,
            ),
            Prayer(
                item = 20815,
                varbit = 4116,
                drainEffect = 12,
            ),
            Prayer(
                item = 20816,
                varbit = 4117,
                drainEffect = 12,
            ),
            Prayer(
                item = 20817,
                varbit = 4118,
                drainEffect = 12,
            ),
            Prayer(
                item = 20825,
                varbit = 4126,
                drainEffect = 12,
            ),
            Prayer(
                item = 20826,
                varbit = 4127,
                drainEffect = 12,
            ),
            Prayer(
                item = 20818,
                varbit = 4119,
                drainEffect = 3,
            ),
            Prayer(
                item = 20819,
                varbit = 4120,
                drainEffect = 6,
            ),
            Prayer(
                item = 20820,
                varbit = 4121,
                drainEffect = 18,
            ),
            Prayer(
                item = 20831,
                varbit = 5466,
                drainEffect = 3,
            ),
            Prayer(
                item = 20828,
                varbit = 4128,
                defenceLevel = 65,
                drainEffect = 24,
            ),
            Prayer(
                item = 20829,
                varbit = 4129,
                defenceLevel = 70,
                drainEffect = 24,
            ),
            Prayer(
                item = 20827,
                varbit = 5464,
                defenceLevel = 70,
                drainEffect = 24,
            ),
            Prayer(
                item = 20830,
                varbit = 5465,
                defenceLevel = 70,
                drainEffect = 24,
            )
        )
    }

}

open class Prayer(
    val item: Int,
    val varbit: Int,
    val defenceLevel: Int = 1,
    val drainEffect: Int,
) {
    private val def: PrayerDef by lazy(LazyThreadSafetyMode.PUBLICATION) {
        val params = CacheManager.getItem(item).params!!
        PrayerDef(
            name = params.get(1752).toString(),
            child = (params.get(1751) as Int) and 0xFFFF,
            quickPrayerSlot = params.get(630) as Int,
            level = params.get(1753) as Int,
            sound = params.get(1755) as Int
        )
    }

    val named: String
        get() = def.name

    val child: Int
        get() = def.child

    val quickPrayerSlot: Int
        get() = def.quickPrayerSlot

    val level: Int
        get() = def.level

    val sound: Int
        get() = def.sound

    override fun toString(): String {
        return "Prayer(item=$item, named='$named', child=$child, quickPrayerSlot=$quickPrayerSlot, varbit=$varbit, level=$level, defenceLevel=$defenceLevel, sound=$sound, drainEffect=$drainEffect})"
    }

}

