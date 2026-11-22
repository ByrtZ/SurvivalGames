package dev.byrt.survivalgames.interfaces

import com.noxcrew.interfaces.drawable.Drawable.Companion.drawable
import com.noxcrew.interfaces.element.StaticElement
import com.noxcrew.interfaces.interfaces.buildChestInterface
import dev.byrt.survivalgames.cosmetic.Cosmetic
import dev.byrt.survivalgames.cosmetic.Cosmetics
import dev.byrt.survivalgames.item.type.ItemType
import dev.byrt.survivalgames.library.Sounds
import dev.byrt.survivalgames.player.data.SGPlayerData
import dev.byrt.survivalgames.text.Formatting
import dev.byrt.survivalgames.text.SG_FONT_TAG
import kotlinx.coroutines.runBlocking
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.entity.Player
import org.bukkit.event.inventory.InventoryCloseEvent
import org.bukkit.inventory.ItemStack

object SGWardrobeInterface {
    val INTERFACE_TITLE = Formatting.allTags.deserialize("<!i>${SG_FONT_TAG}<b><playercolour><shadow:#0:0.75>Wardrobe")
    suspend fun create(player: Player) = buildChestInterface {
        val playerConfig = SGPlayerData.getPlayerConfiguration(player)
        val rawUnlockedCosmetics = playerConfig.getList("${player.uniqueId}.cosmetics") ?: emptyList()
        val unlockedCosmetics = rawUnlockedCosmetics.mapNotNull { it as? String }.toMutableList()
        val equippedHat = Cosmetics.getEquippedCosmetic(player, ItemType.HAT)
        val equippedAccessory = Cosmetics.getEquippedCosmetic(player, ItemType.ACCESSORY)

        // Check unlocked cosmetics and replace item type with a locked material if the cosmetic is not unlocked
        val cosmeticItems = mutableListOf<ItemStack>()
        for(cosmetic in Cosmetic.entries) {
            if(cosmetic != Cosmetic.INVALID_COSMETIC) {
                val cosmeticItem = Cosmetics.getCosmeticItem(cosmetic)
                if(!unlockedCosmetics.contains(cosmetic.cosmeticId)) {
                    // Remove model if not unlocked
                    cosmeticItem.apply { itemMeta = itemMeta.apply { itemModel = NamespacedKey("minecraft", "gray_dye") } }
                    // Do not show details if hidden
                    if(cosmetic.isHidden) {
                        cosmeticItem.apply { itemMeta = itemMeta.apply { displayName(Formatting.allTags.deserialize("$SG_FONT_TAG<!i><red>???")) } }
                        cosmeticItem.lore(Cosmetics.buildCosmeticLore(Formatting.allTags.deserialize("<!i>"), cosmetic.cosmeticObtainment.obtainmentSourceComponent, Formatting.allTags.deserialize("<!i>"), Formatting.allTags.deserialize("<!i><red><unicodeprefix:locked> ${SG_FONT_TAG}Locked")))
                    } else {
                        cosmeticItem.lore(Cosmetics.buildCosmeticLore(Formatting.allTags.deserialize("<!i><white>${cosmetic.cosmeticRarity.asMiniMessage()}${cosmetic.cosmeticType.asMiniMessage()}"), Formatting.allTags.deserialize("<!i>"), cosmetic.cosmeticObtainment.obtainmentSourceComponent, Formatting.allTags.deserialize("<!i>"), Formatting.allTags.deserialize("<!i><red><unicodeprefix:locked> ${SG_FONT_TAG}Locked")))
                    }
                } else {
                    if(cosmetic == equippedHat || cosmetic == equippedAccessory) {
                        cosmeticItem.apply { itemMeta = itemMeta.apply { itemModel = NamespacedKey("minecraft", "lime_dye") } }
                        cosmeticItem.lore(cosmeticItem.lore()?.plus(Cosmetics.buildCosmeticLore(Formatting.allTags.deserialize("<!i>"), Formatting.allTags.deserialize("<!i><playercolour><unicodeprefix:unlocked> ${SG_FONT_TAG}Click to unequip"))))
                    } else {
                        cosmeticItem.lore(cosmeticItem.lore()?.plus(Cosmetics.buildCosmeticLore(Formatting.allTags.deserialize("<!i>"), Formatting.allTags.deserialize("<!i><playercolour><unicodeprefix:unlocked> ${SG_FONT_TAG}Click to equip"))))
                    }
                }
                cosmeticItems.add(cosmeticItem)
            }
        }
        titleSupplier = { INTERFACE_TITLE }
        rows = 6
        /** Apply pagination transform **/
        addTransform(SGWardrobePaginationTransformation(cosmeticItems))
        /** Add overview item **/
        withTransform { pane, _ ->
            val infoMenuItem = ItemStack(Material.NETHER_STAR)
            val infoMenuItemMeta = infoMenuItem.itemMeta
            infoMenuItemMeta.displayName(INTERFACE_TITLE)
            infoMenuItemMeta.lore(listOf(
                Formatting.allTags.deserialize("<!i>"),
                Formatting.allTags.deserialize("${SG_FONT_TAG}<!i><white>Browse and equip various cosmetics"),
                Formatting.allTags.deserialize("${SG_FONT_TAG}<!i><white>to be displayed on your character.")
            ))
            infoMenuItem.itemMeta = infoMenuItemMeta
            pane[0,4] = StaticElement(drawable(infoMenuItem))
        }
        /** Add close menu button **/
        withTransform { pane, _ ->
            val closeMenuItem = ItemStack(Material.BARRIER)
            val closeMenuItemMeta = closeMenuItem.itemMeta
            closeMenuItemMeta.displayName(Formatting.allTags.deserialize("${SG_FONT_TAG}<!i><red>Close Menu"))
            closeMenuItem.itemMeta = closeMenuItemMeta
            pane[5,4] = StaticElement(drawable(closeMenuItem)) {
                player.playSound(Sounds.Misc.INTERFACE_BACK)
                player.closeInventory(InventoryCloseEvent.Reason.PLUGIN)
            }
        }
        /** Draw central information item if the interface cannot be populated **/
        if(cosmeticItems.isEmpty()) {
            withTransform { pane, _ ->
                val noCosmeticsMenuItem = ItemStack(Material.BARRIER)
                val noCosmeticsMenuItemMeta = noCosmeticsMenuItem.itemMeta
                noCosmeticsMenuItemMeta.displayName(Formatting.allTags.deserialize("${SG_FONT_TAG}<!i><red>No cosmetics found."))
                noCosmeticsMenuItemMeta.lore(listOf(
                    Formatting.allTags.deserialize("${SG_FONT_TAG}<i><dark_gray>I have no idea what went wrong here.")
                ))
                noCosmeticsMenuItem.itemMeta = noCosmeticsMenuItemMeta
                pane[2,4] = StaticElement(drawable(noCosmeticsMenuItem))
            }
        }
        /** Add back button **/
        withTransform { pane, view ->
            if(view.parent() != null) {
                val backItem = ItemStack(Material.SPECTRAL_ARROW)
                val backItemMeta = backItem.itemMeta
                backItemMeta.displayName(Formatting.allTags.deserialize("${SG_FONT_TAG}<!i><playercolour>Back"))
                backItem.itemMeta = backItemMeta
                pane[5,0] = StaticElement(drawable(backItem)) {
                    player.playSound(Sounds.Misc.INTERFACE_BACK)
                    runBlocking {
                        view.parent()?.open()
                    }
                }
            }
        }
        /** Fill border with blank items **/
        withTransform { pane, _ ->
            val borderItem = ItemStack(Material.GRAY_STAINED_GLASS_PANE).apply {
                itemMeta = itemMeta.apply {
                    isHideTooltip = true
                }
            }
            val borderElement = StaticElement(drawable(borderItem))
            for(column in 0..8) {
                for(row in 0..5) {
                    if(column in listOf(0, 8) || row in listOf(0, 5)) {
                        if(pane[row, column] == null) {
                            pane[row, column] = borderElement
                        }
                    }
                }
            }
        }
    }.open(player)
}