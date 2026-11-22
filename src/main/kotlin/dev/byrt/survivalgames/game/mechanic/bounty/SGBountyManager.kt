package dev.byrt.survivalgames.game.mechanic.bounty

import dev.byrt.survivalgames.library.Sounds
import dev.byrt.survivalgames.library.Translation
import dev.byrt.survivalgames.player.PlayerManager.sgPlayer
import dev.byrt.survivalgames.player.PlayerType
import dev.byrt.survivalgames.text.Formatting.allTags
import dev.byrt.survivalgames.text.SG_FONT_TAG
import dev.byrt.survivalgames.util.extension.decrementItemInHand
import org.bukkit.entity.Player
import java.util.*

object SGBountyManager {
    private val bounties = mutableMapOf<UUID, SGBounty>()
    fun startBounty(player: Player) {
        val container = player.sgPlayer().currentContainer ?: return

        if(bounties.containsKey(player.uniqueId)) {
            player.sendMessage(allTags.deserialize("${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<#ff3333>You already have a Royal Order active."))
            player.playSound(Sounds.Misc.INTERFACE_ERROR)
            return
        }

        val involvedInRunningBounties = mutableListOf<Player>()
        bounties.values.filter { it.container == player.sgPlayer().currentContainer }.forEach { bounty ->
            involvedInRunningBounties.add(bounty.bountyTarget)
            involvedInRunningBounties.add(bounty.bountyHunter)
        }
        val targetPool = player.sgPlayer().currentContainer?.players?.filter { !involvedInRunningBounties.contains(it.bukkitPlayer()) && it != player.sgPlayer() && it.playerType == PlayerType.PARTICIPANT && !it.isDead }
        targetPool?.size?.let {
            if(it >= 1) {
                player.decrementItemInHand()
                val bountyTarget = targetPool.random()
                val bountyUUID = UUID.randomUUID()
                val newBounty = SGBounty(bountyUUID, "bounty-${player.name}-$bountyUUID", player, bountyTarget.bukkitPlayer(), container)
                bounties[player.uniqueId] = newBounty
                newBounty.start()
            } else {
                player.sendMessage(allTags.deserialize("${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<#ff3333>There are no possible Royal Order targets."))
                player.playSound(Sounds.Misc.INTERFACE_ERROR)
                return
            }
        }
    }

    fun endBounty(player: Player, killer: Player?) {
        val bountyIfPlayerWhoDiedIsHunter = getBountyByHunter(player)
        val bountyIfPlayerWhoDiedIsTarget = getBountyByTarget(player)
        bountyIfPlayerWhoDiedIsHunter?.end(SGBountyResult.HUNTER_DIED)
        bountyIfPlayerWhoDiedIsTarget?.end(
            result = if(killer == bountyIfPlayerWhoDiedIsTarget.bountyHunter) SGBountyResult.HUNTER_SUCCEEDED
            else if(killer != null && killer != bountyIfPlayerWhoDiedIsTarget.bountyHunter) SGBountyResult.TARGET_DIED_TO_OTHER_PLAYER
            else SGBountyResult.TARGET_DIED_TO_NON_PLAYER
        )
    }

    fun removeBounty(bountyHunter: Player) {
        bounties.remove(bountyHunter.uniqueId)
    }

    fun getBountyByHunter(player: Player): SGBounty? {
        for(bounty in bounties) {
            if(bounty.value.bountyHunter == player) return bounty.value
        }
        return null
    }

    fun getBountyByTarget(player: Player): SGBounty? {
        for(bounty in bounties) {
            if(bounty.value.bountyTarget == player) return bounty.value
        }
        return null
    }
}