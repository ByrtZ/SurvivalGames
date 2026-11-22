package dev.byrt.survivalgames.game.mechanic.bounty

import dev.byrt.survivalgames.game.GameContainer
import dev.byrt.survivalgames.game.instance.GameState
import dev.byrt.survivalgames.library.Sounds
import dev.byrt.survivalgames.library.Translation
import dev.byrt.survivalgames.loot.SGLoot
import dev.byrt.survivalgames.loot.pool.SGLootPool
import dev.byrt.survivalgames.player.PlayerManager.sgPlayer
import dev.byrt.survivalgames.plugin
import dev.byrt.survivalgames.text.Formatting.allTags
import dev.byrt.survivalgames.text.SG_FONT_TAG
import org.bukkit.entity.Player
import org.bukkit.scheduler.BukkitRunnable
import java.util.UUID

const val BOUNTY_TIME = 180

data class SGBounty(val bountyID: UUID, val bountyName: String, val bountyHunter: Player, val bountyTarget: Player, val container: GameContainer?) {
    fun start() {
        if(container?.instance?.manager?.getGameState() == GameState.IN_GAME && container.instance.timer.getTimer() > BOUNTY_TIME) {
            container.players.forEach { player ->
                if(player.bukkitPlayer() == bountyHunter) player.bukkitPlayer().sendMessage(allTags.deserialize("<newline>${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<playercolour>Your <gold>Royal Order</gold> target is <#ff3333>${bountyTarget.name}</#ff3333>!<newline></font><dark_gray>•</dark_gray> $SG_FONT_TAG<yellow>Eliminate them to gain bonus rewards.<newline>"))
                else if(player.bukkitPlayer() == bountyTarget) player.bukkitPlayer().sendMessage(allTags.deserialize("<newline>${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<#ff3333>A <gold>Royal Order</gold> has been placed on you!<newline></font><dark_gray>•</dark_gray> $SG_FONT_TAG<#ff3333>You are being hunted by ${bountyHunter.name}.<newline></font><dark_gray>•</dark_gray> $SG_FONT_TAG<yellow>Outlive the timer to gain bonus rewards.<newline>"))
                else player.bukkitPlayer().sendMessage(allTags.deserialize("<newline>${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<playercolour>A <gold>Royal Order</gold> has been issued by The Crown!<newline></font><dark_gray>•</dark_gray> $SG_FONT_TAG<yellow>Eliminate the target to gain bonus rewards.<newline>"))

                player.bukkitPlayer().playSound(Sounds.Alert.ALARM)
            }
            object : BukkitRunnable() {
                var expiryTime = BOUNTY_TIME
                override fun run() {
                    if(container.instance.manager.getGameState() !in listOf(GameState.IN_GAME, GameState.OVERTIME)) {
                        end(SGBountyResult.EXPIRED_GAME_END)
                        cancel()
                    }
                    if(expiryTime <= 0) {
                        end(SGBountyResult.EXPIRED)
                        cancel()
                    }
                    if(bountyTarget.sgPlayer().isDead || bountyTarget.sgPlayer().currentContainer == null) {
                        cancel()
                    }
                    if(bountyHunter.sgPlayer().isDead || bountyHunter.sgPlayer().currentContainer == null) {
                        cancel()
                    }
                    expiryTime--
                }
            }.runTaskTimer(plugin, 0L, 20L)
        } else return
    }

    fun end(result: SGBountyResult) {
        SGBountyManager.removeBounty(bountyHunter)
        val world = container?.containerWorld ?: return
        when(result) {
            SGBountyResult.HUNTER_SUCCEEDED -> {
                container.players.forEach { player ->
                    player.bukkitPlayer().sendMessage(allTags.deserialize("${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<playercolour>${bountyHunter.name} completed their <gold>Royal Order</gold> against <#ff3333>${bountyTarget.name}</#ff3333>! They gained bonus loot for completing it."))
                    player.bukkitPlayer().playSound(Sounds.Alert.ALARM)
                }
                SGLoot.spawnLootChest(world, bountyHunter.location.x.toInt(), bountyHunter.location.y.toInt(), bountyHunter.location.z.toInt(), SGLootPool.SUPPLY_DROP)
            }
            SGBountyResult.HUNTER_DIED -> {
                container.players.forEach { player ->
                    player.bukkitPlayer().sendMessage(allTags.deserialize("${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<playercolour><#ff3333>${bountyHunter.name}'s</#ff3333> <gold>Royal Order</gold> was excommunicated, as they died."))
                    player.bukkitPlayer().playSound(Sounds.Alert.ALARM)
                }
            }
            SGBountyResult.TARGET_DIED_TO_NON_PLAYER -> {
                container.players.forEach { player ->
                    player.bukkitPlayer().sendMessage(allTags.deserialize("${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<playercolour>The <gold>Royal Order</gold> against <#ff3333>${bountyTarget.name}</#ff3333> was fulfilled by natural causes."))
                    player.bukkitPlayer().playSound(Sounds.Alert.ALARM)
                }
            }
            SGBountyResult.TARGET_DIED_TO_OTHER_PLAYER -> {
                container.players.forEach { player ->
                    player.bukkitPlayer().sendMessage(allTags.deserialize("${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<playercolour>The <gold>Royal Order</gold> against <#ff3333>${bountyTarget.name}</#ff3333> was fulfilled by another participant. They gained bonus loot for completing it."))
                    player.bukkitPlayer().playSound(Sounds.Alert.ALARM)
                }
                SGLoot.spawnLootChest(world, bountyTarget.location.x.toInt(), bountyTarget.location.y.toInt(), bountyTarget.location.z.toInt(), SGLootPool.LOOT_CHEST_3)
            }
            SGBountyResult.EXPIRED -> {
                container.players.forEach { player ->
                    player.bukkitPlayer().sendMessage(allTags.deserialize("${Translation.Generic.ARROW_PREFIX}$SG_FONT_TAG<playercolour>A <gold>Royal Order</gold> expired, the target received rewards for surviving."))
                    player.bukkitPlayer().playSound(Sounds.Alert.ALARM)
                }
                SGLoot.spawnLootChest(world, bountyTarget.location.x.toInt(), bountyTarget.location.y.toInt(), bountyTarget.location.z.toInt(), SGLootPool.SUPPLY_DROP)
            }
            SGBountyResult.EXPIRED_GAME_END -> { /* Silently end */ }
        }
    }
}

enum class SGBountyResult {
    HUNTER_SUCCEEDED,
    HUNTER_DIED,
    TARGET_DIED_TO_NON_PLAYER,
    TARGET_DIED_TO_OTHER_PLAYER,
    EXPIRED,
    EXPIRED_GAME_END
}
