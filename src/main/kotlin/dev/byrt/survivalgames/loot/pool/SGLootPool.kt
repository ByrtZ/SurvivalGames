package dev.byrt.survivalgames.loot.pool

import dev.byrt.survivalgames.loot.data.SGLootItem
import dev.byrt.survivalgames.loot.data.SGLootOdds
import dev.byrt.survivalgames.loot.items.SGItems
import dev.byrt.survivalgames.text.ChatUtility
import kotlin.random.Random

@Suppress("unstableApiUsage")
enum class SGLootPool(val lootPoolName: String, val lootItems: List<SGLootItem>, val lootPoolChance: Double) {
    LOOT_CHEST_1("loot_chest_1", listOf(
        SGLootItem(SGItems.APPLE, SGLootOdds(weight = 6.0, amountMax = 3)),
        SGLootItem(SGItems.WOODEN_SWORD, SGLootOdds(weight = 5.0)),
        SGLootItem(SGItems.LEATHER_HELMET, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.LEATHER_CHESTPLATE, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.LEATHER_LEGGINGS, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.LEATHER_BOOTS, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.COPPER_HELMET, SGLootOdds(weight = 2.0)),
        SGLootItem(SGItems.COPPER_CHESTPLATE, SGLootOdds(weight = 2.0)),
        SGLootItem(SGItems.COPPER_LEGGINGS, SGLootOdds(weight = 2.0)),
        SGLootItem(SGItems.COPPER_BOOTS, SGLootOdds(weight = 2.0)),
        SGLootItem(SGItems.COOKED_PORKCHOP, SGLootOdds(weight = 5.0, amountMax = 3)),
        SGLootItem(SGItems.COOKED_BEEF, SGLootOdds(weight = 5.0, amountMax = 2)),
        SGLootItem(SGItems.WIND_CHARGE, SGLootOdds(weight = 2.0)),
        SGLootItem(SGItems.STICK, SGLootOdds(weight = 2.0)),
        SGLootItem(SGItems.IRON_INGOT, SGLootOdds(weight = 1.0)),
        SGLootItem(SGItems.TNT, SGLootOdds(weight = 1.0)),
        SGLootItem(SGItems.ARROW, SGLootOdds(weight = 2.0))),
        lootPoolChance = 0.7
        ),
    LOOT_CHEST_2("loot_chest_2", listOf(
        SGLootItem(SGItems.COOKED_COD, SGLootOdds(weight = 4.0, amountMax = 3)),
        SGLootItem(SGItems.COOKED_CHICKEN, SGLootOdds(weight = 5.0, amountMax = 2)),
        SGLootItem(SGItems.STONE_SWORD, SGLootOdds(weight = 6.0)),
        SGLootItem(SGItems.ARROW, SGLootOdds(weight = 5.0, amountMax = 2)),
        SGLootItem(SGItems.GOLDEN_HELMET, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.GOLDEN_CHESTPLATE, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.GOLDEN_LEGGINGS, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.GOLDEN_BOOTS, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.CHAINMAIL_HELMET, SGLootOdds(weight = 1.5)),
        SGLootItem(SGItems.CHAINMAIL_CHESTPLATE, SGLootOdds(weight = 1.5)),
        SGLootItem(SGItems.CHAINMAIL_LEGGINGS, SGLootOdds(weight = 1.5)),
        SGLootItem(SGItems.CHAINMAIL_BOOTS, SGLootOdds(weight = 1.5)),
        SGLootItem(SGItems.BOW, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.WIND_CHARGE, SGLootOdds(weight = 2.5, amountMax = 2)),
        SGLootItem(SGItems.TNT, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.STICK, SGLootOdds(weight = 2.0)),
        SGLootItem(SGItems.FISHING_ROD, SGLootOdds(weight = 1.0)),
        SGLootItem(SGItems.IRON_INGOT, SGLootOdds(weight = 1.0)),
        SGLootItem(SGItems.ENDER_PEARL, SGLootOdds(weight = 0.5)),
        SGLootItem(SGItems.BOUNTY_SCROLL, SGLootOdds(weight = 0.25))),
        lootPoolChance = 0.35
    ),
    LOOT_CHEST_3("loot_chest_3", listOf(
        SGLootItem(SGItems.COOKED_PORKCHOP, SGLootOdds(weight = 6.0, amountMax = 3)),
        SGLootItem(SGItems.COOKED_BEEF, SGLootOdds(weight = 5.0, amountMax = 2)),
        SGLootItem(SGItems.IRON_SWORD, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.ARROW, SGLootOdds(weight = 5.0, amountMax = 3)),
        SGLootItem(SGItems.SPECTRAL_ARROW, SGLootOdds(weight = 2.0, amountMax = 2)),
        SGLootItem(SGItems.CHAINMAIL_HELMET, SGLootOdds(weight = 4.0)),
        SGLootItem(SGItems.CHAINMAIL_CHESTPLATE, SGLootOdds(weight = 4.0)),
        SGLootItem(SGItems.CHAINMAIL_LEGGINGS, SGLootOdds(weight = 4.0)),
        SGLootItem(SGItems.CHAINMAIL_BOOTS, SGLootOdds(weight = 4.0)),
        SGLootItem(SGItems.IRON_HELMET, SGLootOdds(weight = 1.0)),
        SGLootItem(SGItems.IRON_CHESTPLATE, SGLootOdds(weight = 1.0)),
        SGLootItem(SGItems.IRON_LEGGINGS, SGLootOdds(weight = 1.0)),
        SGLootItem(SGItems.IRON_BOOTS, SGLootOdds(weight = 1.0)),
        SGLootItem(SGItems.BOW, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.CROSSBOW, SGLootOdds(weight = 0.5)),
        SGLootItem(SGItems.TNT, SGLootOdds(weight = 2.5)),
        SGLootItem(SGItems.STICK, SGLootOdds(weight = 3.0, amountMax = 2)),
        SGLootItem(SGItems.FISHING_ROD, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.ENDER_PEARL, SGLootOdds(weight = 0.75)),
        SGLootItem(SGItems.IRON_INGOT, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.BOUNTY_SCROLL, SGLootOdds(weight = 0.5))),
        lootPoolChance = 0.1
    ),
    SUPPLY_DROP("supply_drop", listOf(
        SGLootItem(SGItems.IRON_SWORD, SGLootOdds(weight = 2.0)),
        SGLootItem(SGItems.ARROW, SGLootOdds(weight = 4.0, amountMax = 4)),
        SGLootItem(SGItems.SPECTRAL_ARROW, SGLootOdds(weight = 2.0, amountMax = 2)),
        SGLootItem(SGItems.IRON_INGOT, SGLootOdds(weight = 3.5, amountMax = 3)),
        SGLootItem(SGItems.IRON_HELMET, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.IRON_CHESTPLATE, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.IRON_LEGGINGS, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.IRON_BOOTS, SGLootOdds(weight = 3.0)),
        SGLootItem(SGItems.DIAMOND, SGLootOdds(weight = 0.75)),
        SGLootItem(SGItems.GOLDEN_APPLE, SGLootOdds(weight = 1.5)),
        SGLootItem(SGItems.CROSSBOW, SGLootOdds(weight = 0.75)),
        SGLootItem(SGItems.LOYALTY_TRIDENT, SGLootOdds(weight = 0.1)),
        SGLootItem(SGItems.TNT, SGLootOdds(weight = 1.75, amountMax = 2)),
        SGLootItem(SGItems.ENDER_PEARL, SGLootOdds(weight = 1.0, amountMax = 2)),
        SGLootItem(SGItems.MACE, SGLootOdds(weight = 0.05)),
        SGLootItem(SGItems.TOTEM_OF_UNDYING, SGLootOdds(weight = 0.25))),
        lootPoolChance = 0.0
    );
    companion object {
        fun getRandomLootPool(): SGLootPool {
            val totalWeight = SGLootPool.entries.sumOf { it.lootPoolChance }
            val randomValue = Random.nextDouble(totalWeight)
            var cumulativeWeight = 0.0
            for(pool in SGLootPool.entries) {
                cumulativeWeight += pool.lootPoolChance
                if(randomValue < cumulativeWeight) {
                    return pool
                }
            }
            ChatUtility.broadcastDebug("Unreachable code hit! No loot pool selected")
            return LOOT_CHEST_1 // Should be unreachable but default to tier 1 in case of issue
        }

        fun getRandomLoot(lootPool: SGLootPool, filter: List<SGLootItem> = emptyList()): SGLootItem {
            val totalItems = lootPool.lootItems.filter { !filter.contains(it) }
            val totalWeight = totalItems.sumOf { it.odds.weight }
            val randomValue = Random.nextDouble(totalWeight)
            var cumulativeWeight = 0.0
            for (item in totalItems) {
                cumulativeWeight += item.odds.weight
                if (randomValue < cumulativeWeight) {
                    return item
                }
            }
            ChatUtility.broadcastDebug("Unreachable code hit! No item selected")
            return SGLootItem(SGItems.APPLE, SGLootOdds(weight = 1.0)) // Should be unreachable but default to low value item in case of issue
        }
    }
}