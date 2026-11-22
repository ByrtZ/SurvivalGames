package dev.byrt.survivalgames.interfaces

import com.noxcrew.interfaces.drawable.Drawable.Companion.drawable
import com.noxcrew.interfaces.element.Element
import com.noxcrew.interfaces.element.StaticElement
import com.noxcrew.interfaces.grid.GridPoint
import com.noxcrew.interfaces.grid.GridPositionGenerator
import com.noxcrew.interfaces.pane.Pane
import com.noxcrew.interfaces.transform.builtin.PaginationButton
import com.noxcrew.interfaces.transform.builtin.PaginationTransformation
import dev.byrt.survivalgames.cosmetic.Cosmetic
import dev.byrt.survivalgames.cosmetic.Cosmetics
import dev.byrt.survivalgames.library.Sounds
import dev.byrt.survivalgames.text.Formatting
import dev.byrt.survivalgames.text.SG_FONT_TAG
import dev.byrt.survivalgames.util.Keys
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.event.inventory.ClickType
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType

class SGWardrobePaginationTransformation(items: List<ItemStack>): PaginationTransformation<Pane, ItemStack>(
    positionGenerator = GridPositionGenerator { buildList {
        for(row in 1..4) {
            for(col in 1..7) {
                add(GridPoint(row, col))
            }
        }
    }},
    items,
    back = PaginationButton(
        position = GridPoint(5, 2),
        drawable = drawable(ItemStack(Material.ARROW).apply { itemMeta = itemMeta.apply {
            displayName(Formatting.allTags.deserialize("${SG_FONT_TAG}<!i><playercolour>Previous Page"))
        } }),
        increments = mapOf(Pair(ClickType.LEFT, -1)),
        clickHandler = { player -> player.playSound(Sounds.Misc.INTERFACE_INTERACT) }
    ),
    forward = PaginationButton(
        position = GridPoint(5, 6),
        drawable = drawable(ItemStack(Material.ARROW).apply { itemMeta = itemMeta.apply {
            displayName(Formatting.allTags.deserialize("${SG_FONT_TAG}<!i><playercolour>Next Page"))
        } }),
        increments = mapOf(Pair(ClickType.LEFT, 1)),
        clickHandler = { player -> player.playSound(Sounds.Misc.INTERFACE_INTERACT) }
    )) {
    override suspend fun drawElement(index: Int, element: ItemStack): Element {
        return StaticElement(drawable(if(element.type == Material.AIR)
            ItemStack(Material.BARRIER).apply {
                itemMeta = itemMeta.apply {
                    displayName(Formatting.allTags.deserialize("${SG_FONT_TAG}<!i><red>An error occurred when loading this item."))
                }
            } else element)
        ) { click ->
            val player = click.player
            when(click.type) {
                ClickType.LEFT -> {
                    when(element.itemMeta.itemModel?.key) {
                        "lime_dye" -> {
                            element.persistentDataContainer.get(Keys.COSMETIC, PersistentDataType.STRING)
                                ?.let { Cosmetics.getCosmeticById(it) }?.let {
                                    Cosmetics.unequipCosmetic(player, it.cosmeticType)
                                    player.playSound(Sounds.Misc.INTERFACE_BACK)
                                    element.itemMeta = element.itemMeta.apply {
                                        lore(Cosmetics.buildCosmeticLore(Formatting.allTags.deserialize("<!i><white>${it.cosmeticRarity.asMiniMessage()}${it.cosmeticType.asMiniMessage()}"), Formatting.allTags.deserialize("<!i>"), it.cosmeticLore, Formatting.allTags.deserialize("<!i>"), it.cosmeticObtainment.obtainmentSourceComponent, Formatting.allTags.deserialize("<!i>"), Formatting.allTags.deserialize("<!i><playercolour><unicodeprefix:unlocked> ${SG_FONT_TAG}Click to equip")))
                                        itemModel = NamespacedKey("minecraft", it.cosmeticModel)
                                    }
                                    click.view.redrawComplete()
                                }
                        }
                        "gray_dye" -> player.playSound(Sounds.Misc.INTERFACE_ERROR)
                        else -> {
                            element.persistentDataContainer.get(Keys.COSMETIC, PersistentDataType.STRING)
                                ?.let { Cosmetics.getCosmeticById(it) }?.let {
                                    if(Cosmetics.getEquippedCosmetic(player, it.cosmeticType) == Cosmetic.INVALID_COSMETIC) {
                                        Cosmetics.equipCosmetic(player, it, false)
                                        player.playSound(Sounds.Misc.INTERFACE_ENTER_SUB_MENU)
                                        element.itemMeta = element.itemMeta.apply {
                                            lore(Cosmetics.buildCosmeticLore(Formatting.allTags.deserialize("<!i><white>${it.cosmeticRarity.asMiniMessage()}${it.cosmeticType.asMiniMessage()}"), Formatting.allTags.deserialize("<!i>"), it.cosmeticLore, Formatting.allTags.deserialize("<!i>"), it.cosmeticObtainment.obtainmentSourceComponent, Formatting.allTags.deserialize("<!i>"), Formatting.allTags.deserialize("<!i><playercolour><unicodeprefix:unlocked> ${SG_FONT_TAG}Click to unequip")))
                                            itemModel = NamespacedKey("minecraft", "lime_dye")
                                        }
                                        click.view.redrawComplete()
                                    } else {
                                        player.sendMessage(Formatting.allTags.deserialize("$SG_FONT_TAG<!i><#ff3333>You must unequip your current <playercolour>${it.cosmeticType.typeName}</playercolour> before equipping another."))
                                        player.playSound(Sounds.Misc.INTERFACE_ERROR)
                                    }
                                }
                        }
                    }
                } else -> {
                    player.playSound(Sounds.Misc.INTERFACE_ERROR)
                }
            }
        }
    }
}