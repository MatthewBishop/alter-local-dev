package org.alter.api

/**
 * @author Tom <rspsmods@gmail.com>
 */
sealed class BonusSlot(val id: Int) {

    data object ATTACK_STAB : BonusSlot(id = 0)
    data object ATTACK_SLASH : BonusSlot(id = 1)
    data object ATTACK_CRUSH : BonusSlot(id = 2)
    data object ATTACK_MAGIC : BonusSlot(id = 3)
    data object ATTACK_RANGED : BonusSlot(id = 4)
    data object DEFENCE_STAB : BonusSlot(id = 5)
    data object DEFENCE_SLASH : BonusSlot(id = 6)
    data object DEFENCE_CRUSH : BonusSlot(id = 7)
    data object DEFENCE_MAGIC : BonusSlot(id = 8)
    data object DEFENCE_RANGED : BonusSlot(id = 9)
}
