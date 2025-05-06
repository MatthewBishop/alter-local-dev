package dev.openrune.server.prayer

data class Prayer(
    val item: Int,
    val varbit: Int,
    val defenceLevel: Int = 1,
    val drainEffect: Int,
    val named: String,
    val child: Int,
    val quickPrayerSlot: Int,
    val level: Int,
    val sound: Int
) {
    companion object {
        val THICK_SKIN = 4104
        val BURST_OF_STRENGTH = 4105
        val CLARITY_OF_THOUGHT = 4106
        val SHARP_EYE = 4122
        val MYSTIC_WILL = 4123
        val ROCK_SKIN = 4107
        val SUPERHUMAN_STRENGTH = 4108
        val IMPROVED_REFLEXES = 4109
        val RAPID_RESTORE = 4110
        val RAPID_HEAL = 4111
        val PROTECT_ITEM = 4112
        val HAWK_EYE = 4124
        val MYSTIC_LORE = 4125
        val STEEL_SKIN = 4113
        val ULTIMATE_STRENGTH = 4114
        val INCREDIBLE_REFLEXES = 4115
        val PROTECT_FROM_MAGIC = 4116
        val PROTECT_FROM_MISSILES = 4117
        val PROTECT_FROM_MELEE = 4118
        val EAGLE_EYE = 4126
        val MYSTIC_MIGHT = 4127
        val RETRIBUTION = 4119
        val REDEMPTION = 4120
        val SMITE = 4121
        val PRESERVE = 5466
        val CHIVALRY = 4128
        val PIETY = 4129
        val RIGOUR = 5464
        val AUGURY = 5465
    }
}