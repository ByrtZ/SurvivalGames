package dev.byrt.survivalgames.cosmetic.machine

import dev.byrt.survivalgames.cosmetic.Cosmetics
import dev.byrt.survivalgames.item.rarity.ItemRarity
import dev.byrt.survivalgames.lobby.fishing.Fishing
import dev.byrt.survivalgames.player.PlayerManager.sgPlayer
import dev.byrt.survivalgames.plugin
import dev.byrt.survivalgames.text.Formatting
import dev.byrt.survivalgames.text.SG_FONT_TAG
import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.entity.*
import org.bukkit.scheduler.BukkitRunnable
import org.bukkit.util.Transformation

object CosmeticMachine {
    private val machineInteractions = mutableListOf<Interaction>()

    fun createMachine(location: Location) {
        val machineInteractionEntity = location.world.spawn(location, Interaction::class.java).apply {
            interactionWidth = 3f
            interactionHeight = 3f
            customName(Formatting.allTags.deserialize("$SG_FONT_TAG<#ffff00><b>Cosmetic Machine"))
            isCustomNameVisible = true
        }
        machineInteractions.add(machineInteractionEntity)
    }

    fun destroyMachines() {
        machineInteractions.forEach { shop -> shop.remove()}
        machineInteractions.clear()
    }

    fun getMachineInteractions(): List<Interaction> = machineInteractions

    fun pull(interaction: Interaction, player: Player) {
        player.sendMessage(Component.translatable("sg.cosmetics.machine.generic.pull"))
        val location = interaction.location.clone().add(interaction.location.direction.setY(0).multiply(3)).add(0.0, 1.25, 0.0)
        object : BukkitRunnable() {
            override fun run() {

                // Roll cosmetic; grant if not owned
                val pulledCosmetic = CosmeticMachineOdds.rollRandomCosmetic()
                if(!Cosmetics.isCosmeticUnlocked(player, pulledCosmetic)) {
                    Cosmetics.unlockCosmetic(player, pulledCosmetic)
                } else {
                    player.sendMessage(Component.translatable("sg.cosmetics.machine.already_owned"))
                }

                // Visible item
                val cosmeticNamePassenger = player.world.spawn(location, TextDisplay::class.java).apply {
                    billboard = Display.Billboard.VERTICAL
                    transformation = Transformation(
                        transformation.translation.add(0f, 1f, 0f),
                        transformation.leftRotation,
                        transformation.scale,
                        transformation.rightRotation,
                    )
                    isShadowed = true
                    text(Formatting.allTags.deserialize("$SG_FONT_TAG<!i><${pulledCosmetic.cosmeticRarity.rarityColour}>${pulledCosmetic.cosmeticName}").appendSpace().append(Formatting.allTags.deserialize("<playercolour>[<gray>${player.name}</gray>]</playercolour>")))
                }
                val droppedCosmeticItem = player.world.spawn(location, Item::class.java).apply {
                    itemStack = Cosmetics.getCosmeticItem(pulledCosmetic)
                    velocity = location.direction.multiply(0.1)
                    pickupDelay = Int.MAX_VALUE
                    isInvulnerable = true
                    addPassenger(cosmeticNamePassenger)
                }

                object : BukkitRunnable() {
                    override fun run() {
                        droppedCosmeticItem.world.spawnParticle(
                            Particle.DUST,
                            droppedCosmeticItem.location.clone().add(0.0, 0.5, 0.0),
                            25, 0.5, 0.5, 0.5, 0.0,
                            Particle.DustOptions(pulledCosmetic.cosmeticRarity.colour, 1f),
                            true
                        )
                        droppedCosmeticItem.remove()
                        cosmeticNamePassenger.remove()
                    }
                }.runTaskLater(plugin, 150L)

                // Global message
                Audience.audience(Bukkit.getOnlinePlayers()).sendMessage(
                    Formatting.allTags.deserialize("$SG_FONT_TAG<${player.sgPlayer().rank.rankHexColour}>${player.name}</${player.sgPlayer().rank.rankHexColour}> obtained <${pulledCosmetic.cosmeticRarity.rarityColour}>${pulledCosmetic.cosmeticName}</${pulledCosmetic.cosmeticRarity.rarityColour}> from the <playercolour>Cosmetic Machine</playercolour>.")
                )
                // Effects
                when(pulledCosmetic.cosmeticRarity) {
                    ItemRarity.RARE -> Fishing.rareEffect(location)
                    ItemRarity.EPIC -> Fishing.epicEffect(player, location)
                    ItemRarity.LEGENDARY -> Fishing.legendaryEffect(location)
                    ItemRarity.MYTHIC -> Fishing.mythicEffect(location)
                    else -> {}
                }
                location.world.spawnParticle(
                    Particle.DUST,
                    location.clone(),
                    25, 0.5, 0.5, 0.5, 0.0,
                    Particle.DustOptions(pulledCosmetic.cosmeticRarity.colour, 1f),
                    true
                )
            }
        }.runTaskLater(plugin, 45L)
    }
}