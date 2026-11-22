package dev.byrt.survivalgames.command

import dev.byrt.survivalgames.cosmetic.Cosmetic
import dev.byrt.survivalgames.cosmetic.Cosmetics
import dev.byrt.survivalgames.game.GameManager
import dev.byrt.survivalgames.item.SGItem
import dev.byrt.survivalgames.item.rarity.SubRarity
import dev.byrt.survivalgames.item.type.ItemType
import dev.byrt.survivalgames.library.Translation
import dev.byrt.survivalgames.lobby.fishing.FishRarity
import dev.byrt.survivalgames.lobby.fishing.Fishing
import dev.byrt.survivalgames.loot.SGLoot
import dev.byrt.survivalgames.loot.items.SGItems
import dev.byrt.survivalgames.map.MapDataPointType
import dev.byrt.survivalgames.player.PlayerManager.sgPlayer
import dev.byrt.survivalgames.player.PlayerType
import dev.byrt.survivalgames.player.progression.SGExperienceLevels
import dev.byrt.survivalgames.player.progression.SGLevel
import dev.byrt.survivalgames.plugin
import dev.byrt.survivalgames.text.ChatUtility
import dev.byrt.survivalgames.text.Formatting
import dev.byrt.survivalgames.text.Formatting.SG_FONT
import dev.byrt.survivalgames.text.SG_FONT_TAG
import dev.byrt.survivalgames.text.TextAlignment
import net.kyori.adventure.audience.Audience
import net.kyori.adventure.bossbar.BossBar
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.ShadowColor
import net.kyori.adventure.text.format.Style
import org.bukkit.Bukkit
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.command.CommandSender
import org.bukkit.entity.Item
import org.bukkit.entity.Player
import org.bukkit.event.player.PlayerTeleportEvent
import org.bukkit.inventory.ItemStack
import org.bukkit.scheduler.BukkitRunnable
import org.incendo.cloud.annotation.specifier.Greedy
import org.incendo.cloud.annotations.Argument
import org.incendo.cloud.annotations.Command
import org.incendo.cloud.annotations.CommandDescription
import org.incendo.cloud.annotations.Permission
import org.incendo.cloud.annotations.processing.CommandContainer

@Suppress("unused", "unstableApiUsage")
@CommandContainer
class AdminCommands {
    @Command("staffchat|sc <text>")
    @CommandDescription("Sends a message to staff chat.")
    @Permission("sg.staff_chat")
    fun staffChat(sender: Player, @Argument("text") text: Array<String>) {
        ChatUtility.broadcastStaff(
            "<playercolour>${sender.name}<white>: ${text.joinToString(" ")}",
            false
        )
    }

    @Command("tp|teleport|takemetothefollowingplayerrightthisinstant <player>")
    @CommandDescription("Teleports the executor to the specified target.")
    @Permission("sg.teleport")
    fun teleport(sender: Player, @Argument("player") player: Player) {
        if(sender == player) return
        if(sender.sgPlayer().playerType == PlayerType.PARTICIPANT) return
        val targetLocation = player.location
        val direction = targetLocation.direction.normalize()
        val teleportLocation = targetLocation.add(direction.multiply(-1.5)).add(0.0, 0.5, 0.0)
        teleportLocation.direction = targetLocation.direction

        if(sender.sgPlayer().currentContainer == player.sgPlayer().currentContainer) {
            sender.teleport(teleportLocation, PlayerTeleportEvent.TeleportCause.PLUGIN)
            sender.sendMessage(Formatting.allTags.deserialize("${Translation.Generic.ARROW_PREFIX}${SG_FONT_TAG}Teleported to <playercolour>${player.name}</playercolour>!"))
        }
        if(sender.sgPlayer().currentContainer == null && player.sgPlayer().currentContainer != null) {
            GameManager.addPlayerToContainer(sender, player.sgPlayer().currentContainer!!, true)
            Bukkit.getScheduler().runTaskLater(plugin, Runnable {
                sender.teleport(teleportLocation, PlayerTeleportEvent.TeleportCause.PLUGIN)
                sender.sendMessage(Formatting.allTags.deserialize("${Translation.Generic.ARROW_PREFIX}${SG_FONT_TAG}Teleported to <playercolour>${player.name}</playercolour>!"))
            }, 20L)
        }
        if(sender.sgPlayer().currentContainer != null && player.sgPlayer().currentContainer == null) {
            GameManager.removePlayerFromContainer(sender)
            Bukkit.getScheduler().runTaskLater(plugin, Runnable {
                sender.teleport(teleportLocation, PlayerTeleportEvent.TeleportCause.PLUGIN)
                sender.sendMessage(Formatting.allTags.deserialize("${Translation.Generic.ARROW_PREFIX}${SG_FONT_TAG}Teleported to <playercolour>${player.name}</playercolour>!"))
            }, 20L)
        }
    }


    @Command("adminchat|ac <text>")
    @CommandDescription("Sends a message to admin chat.")
    @Permission("sg.admin_chat")
    fun adminChat(sender: Player, @Argument("text") text: Array<String>) {
        ChatUtility.broadcastAdmin(
            "<dark_red>${sender.name}<white>: ${text.joinToString(" ")}",
            false
        )
    }

    @Command("devchat|dc <text>")
    @CommandDescription("Sends a message to dev chat.")
    @Permission("sg.dev_chat")
    fun devChat(sender: Player, @Argument("text") text: Array<String>) {
        ChatUtility.broadcastDev(
            "<gold>${sender.name}<white>: ${text.joinToString(" ")}",
            false
        )
    }

    @Command("debug tasks")
    @CommandDescription("Lists all running tasks")
    @Permission("sg.cmd.debug")
    fun debugTasks(sender: CommandSender) {
        ChatUtility.broadcastDebug("Active Workers:")
        Bukkit.getScheduler().activeWorkers.forEach { w -> ChatUtility.broadcastDebug("ID: ${w.taskId} ||||| Thread: ${w.thread} ||||| Thread name: ${w.thread.name} ||||| Owner: ${w.owner.name}") }
        ChatUtility.broadcastDebug("Pending Tasks:")
        Bukkit.getScheduler().pendingTasks.forEach { t -> ChatUtility.broadcastDebug("ID: ${t.taskId} ||||| Sync: ${t.isSync} ||||| Owner: ${t.owner.name} ||||| Cancelled: ${t.isCancelled}") }
    }

    @Command("debug bossbar <text>")
    @CommandDescription("Shows temporary test bossbar")
    @Permission("sg.cmd.debug")
    fun debugBossbar(sender: Player, @Argument("text") @Greedy text: String) {
        val text = TextAlignment.tinsel.draw(100, Style.empty()) {
            it.drawAligned(Formatting.glyph("\uD011").shadowColor(ShadowColor.none()), 0.5f)
            it.drawAligned(
                Component.text(text).font(SG_FONT),
                0.5f,
            )
        }

        val tempBossBar = BossBar.bossBar(
            text,
            0f,
            BossBar.Color.WHITE,
            BossBar.Overlay.PROGRESS
        ).apply {
            addViewer(Audience.audience(sender))
        }
        object : BukkitRunnable() {
            override fun run() {
                for (player in Bukkit.getOnlinePlayers()) {
                    tempBossBar.removeViewer(player)
                }
            }
        }.runTaskLater(plugin, 200L)
    }

    @Command("debug translation <translation>")
    @Permission("sg.cmd.debug")
    fun sendTranslation(player: Player, @Argument("translation") translation: String) {
        player.sendMessage(Component.translatable(translation))
    }

    @Command("data_point_tool <data_point>")
    @Permission("sg.cmd.debug")
    fun giveEditItem(player: Player, @Argument("data_point") dataPoint: MapDataPointType) {
        player.inventory.addItem(SGItem.getDataPointItem(dataPoint))
        player.sendMessage(Formatting.allTags.deserialize("Gave self data point tool with type ${dataPoint.typeName}"))
    }

    @Command("i <item> [amount] [player]")
    @Permission("sg.cmd.item")
    fun giveItem(sender: Player, @Argument("item") item: SGItems, @Argument("amount") amount: Int?, @Argument("player") player: Player?) {
        val itemStack = SGLoot.getItem(item, amount ?: 1)
        if(player == null) {
            sender.give(itemStack)
            sender.sendMessage(Formatting.allTags.deserialize("<green>Received x${amount ?: "1"} $item</green>"))
        } else {
            player.give(itemStack)
            sender.sendMessage(Formatting.allTags.deserialize("<green>Gave x${amount ?: "1"} $item to ${player.name}</green>"))
            player.sendMessage(Formatting.allTags.deserialize("<green>Received x${amount ?: "1"} $item</green>"))
        }
    }

    @Command("debug catch <rarity> <subrarity>")
    @Permission("sg.command.fish")
    fun debug(
        player: Player,
        @Argument("rarity") rarity: FishRarity,
        @Argument("subrarity") subrarity: SubRarity
    ) {
        if (player.gameMode == GameMode.CREATIVE) {
            player.sendMessage(Component.text("Simulating catch of rarity $rarity"))
            val loc = player.location
            object : BukkitRunnable() {
                override fun run() {
                    val item = loc.world.spawn(loc, Item::class.java)
                    item.itemStack = ItemStack(Material.BEEF, 1)
                    Fishing.catchFish(player, item, item.location, rarity, subrarity)
                }
            }.runTaskLater(plugin, 100L)
        }
    }

    @Command("progression add_xp <xp> [player]")
    @CommandDescription("Debug command for XP")
    @Permission("sg.cmd.xp")
    fun debugXp(sender: Player, @Argument("xp") xp: Int, @Argument("player") player: Player?) {
        SGExperienceLevels.appendExperience(player ?: sender, xp)
    }

    @Command("progression set_level <level> [player]")
    @CommandDescription("Debug command for levels")
    @Permission("sg.cmd.level")
    fun debugLevel(sender: Player, @Argument("level") level: SGLevel, @Argument("player") player: Player?) {
        SGExperienceLevels.setLevel(player ?: sender, level)
    }

    @Command("cosmetic item <cosmetic> [player]")
    @CommandDescription("Debug command for cosmetics")
    @Permission("sg.cmd.debug")
    fun debugCosmeticItem(
        sender: CommandSender,
        @Argument("cosmetic") cosmetic: Cosmetic,
        @Argument("player") player: Player?
    ) {
        val targetPlayer = player ?: sender as? Player ?: return
        Cosmetics.giveCosmeticItem(targetPlayer, cosmetic)
    }

    @Command("cosmetic give <cosmetic> [player]")
    @CommandDescription("Debug command for cosmetics")
    @Permission("sg.cmd.debug")
    fun debugCosmeticUnlock(
        sender: CommandSender,
        @Argument("cosmetic") cosmetic: Cosmetic,
        @Argument("player") player: Player?
    ) {
        if (cosmetic == Cosmetic.INVALID_COSMETIC) return
        val targetPlayer = player ?: sender as? Player ?: return
        Cosmetics.unlockCosmetic(targetPlayer, cosmetic)
    }

    @Command("cosmetic give_all [player]")
    @CommandDescription("Debug command for cosmetics")
    @Permission("sg.cmd.debug")
    fun debugCosmeticUnlockAll(sender: CommandSender, @Argument("player") player: Player?) {
        val targetPlayer = player ?: sender as? Player ?: return
        Cosmetic.entries.forEach { cosmetic ->
            if (cosmetic == Cosmetic.INVALID_COSMETIC) return@forEach
            Cosmetics.unlockCosmetic(
                targetPlayer,
                cosmetic
            )
        }
    }

    @Command("cosmetic equip <cosmetic>")
    @CommandDescription("Debug command for cosmetics")
    @Permission("sg.cmd.debug")
    fun debugCosmeticEquip(player: Player, @Argument("cosmetic") cosmetic: Cosmetic) {
        Cosmetics.equipCosmetic(player, cosmetic, false)
    }

    @Command("cosmetic unequip <type>")
    @CommandDescription("Debug command for cosmetics")
    @Permission("sg.cmd.debug")
    fun debugCosmeticUnequip(player: Player, @Argument("type") type: ItemType) {
        Cosmetics.unequipCosmetic(player, type)
    }
}
