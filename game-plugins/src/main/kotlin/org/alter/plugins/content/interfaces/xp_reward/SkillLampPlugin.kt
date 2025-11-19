package org.alter.plugins.content.interfaces.xp_reward

import net.rsprot.protocol.game.incoming.resumed.ResumePauseButton
import org.alter.api.InterfaceDestination
import org.alter.api.Skills
import org.alter.api.ext.*
import org.alter.game.Server
import org.alter.game.model.World
import org.alter.game.model.entity.Player
import org.alter.game.model.queue.TaskPriority
import org.alter.game.plugin.KotlinPlugin
import org.alter.game.plugin.PluginRepository

class SkillLampPlugin(
    r: PluginRepository,
    world: World,
    server: Server
) : KotlinPlugin(r, world, server) {
    init {
        onCommand("lamp") {
            player.openLamp()
        }
    }

    private val INTERFACE_ID = 240
    private val VARP = 261

    private fun Player.openLamp() {
        openInterface(INTERFACE_ID, InterfaceDestination.MAIN_SCREEN)
        setComponentText(INTERFACE_ID, 25, "Choose the stat you wish to be advanced!")
        setVarp(VARP, 0)
        queue(TaskPriority.STRONG) {
            waitReturnValue()
            val resumePauseButton = requestReturnValue as? ResumePauseButton ?: return@queue
            val sub = resumePauseButton.sub
            var lamp: SkillLamp? = null
            for (skill in SkillLamp.entries) {
                if (skill.slot == sub) lamp = skill
            }
            if(lamp == null)
                return@queue
            val reward = 10 * this@openLamp.getSkills().getBaseLevel(lamp.skill)
            this@openLamp.addXp(lamp.skill, reward.toDouble())
            this@openLamp.message("You have been rewarded $reward experience in ${lamp.name}.")
            this@openLamp.closeInterface(INTERFACE_ID)
        }
    }

    enum class SkillLamp(var slot: Int, var skill: Int) {
        ATTACK(0, Skills.ATTACK),
        STRENGTH(1, Skills.STRENGTH),
        RANGED(2, Skills.RANGED),
        MAGIC(3, Skills.MAGIC),
        DEFENCE(4, Skills.DEFENCE),
        HITPOINTS(5, Skills.HITPOINTS),
        PRAYER(6, Skills.PRAYER),
        AGILITY(7, Skills.AGILITY),
        HERBLORE(8, Skills.HERBLORE),
        THIEVING(9, Skills.THIEVING),
        CRAFTING(10, Skills.CRAFTING),
        RUNECRAFTING(11, Skills.RUNECRAFTING),
        SLAYER(19, Skills.SLAYER),
        FARMING(20, Skills.FARMING),
        MINING(12, Skills.MINING),
        SMITHING(13, Skills.SMITHING),
        FISHING(14, Skills.FISHING),
        COOKING(15, Skills.COOKING),
        FIRE_MAKING(16, Skills.FIREMAKING),
        WOODCUTTING(17, Skills.WOODCUTTING),
        FLETCHING(18, Skills.FLETCHING),
        CONSTRUCTION(21, Skills.CONSTRUCTION),
        HUNTER(22, Skills.HUNTER);
    }
}