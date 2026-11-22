package dev.byrt.survivalgames.item

import dev.byrt.survivalgames.map.MapDataPointType
import dev.byrt.survivalgames.text.Formatting
import dev.byrt.survivalgames.text.SG_FONT_TAG
import dev.byrt.survivalgames.util.Keys
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType

object SGItem {
    fun getDataPointItem(dataPointType: MapDataPointType): ItemStack {
        val dataPointItem = ItemStack(Material.STICK, 1)
        val dataPointItemMeta = dataPointItem.itemMeta
        dataPointItemMeta.displayName(Formatting.allTags.deserialize("<!i><playercolour>${SG_FONT_TAG}Data Point Tool</playercolour>"))
        val loreList = mutableListOf(
            Formatting.allTags.deserialize("<!i>"),
            Formatting.allTags.deserialize("<!i><#ffff00>${SG_FONT_TAG}Create data points when in an"),
            Formatting.allTags.deserialize("<!i><#ffff00>${SG_FONT_TAG}edit mode enabled container."),
            Formatting.allTags.deserialize("<!i>"),
            Formatting.allTags.deserialize("<!i><red>${SG_FONT_TAG}Active data point type: '${dataPointType.typeName}'."),
            Formatting.allTags.deserialize("<!i>")
        )
        dataPointItemMeta.lore(loreList)
        dataPointItemMeta.persistentDataContainer.set(Keys.DATA_POINT_EDIT, PersistentDataType.STRING, dataPointType.name)
        dataPointItemMeta.tooltipStyle = Keys.ADMIN_TOOLTIP
        dataPointItem.itemMeta = dataPointItemMeta
        return dataPointItem
    }
}