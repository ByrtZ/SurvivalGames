package dev.byrt.survivalgames.cosmetic.machine

import dev.byrt.survivalgames.cosmetic.Cosmetic
import dev.byrt.survivalgames.cosmetic.CosmeticObtainmentSource
import dev.byrt.survivalgames.item.rarity.ItemRarity
import dev.byrt.survivalgames.logger
import kotlin.random.Random

enum class CosmeticMachineOdds(val oddsName: String, val itemRarity: ItemRarity, val weight: Double) {
    COMMON("Common", ItemRarity.COMMON, 40.1),
    UNCOMMON("Uncommon", ItemRarity.UNCOMMON, 35.2),
    RARE("Rare", ItemRarity.RARE, 16.0),
    EPIC("Epic", ItemRarity.EPIC, 7.5),
    LEGENDARY("Legendary", ItemRarity.LEGENDARY, 1.0),
    MYTHIC("Mythic", ItemRarity.MYTHIC, 0.2);

    companion object {
        fun rollRandomCosmetic(): Cosmetic {
            return getRandomMachineCosmeticFromRarity(getRandomMachineRarity())
        }

        private fun getRandomMachineRarity(): CosmeticMachineOdds {
            val totalWeight = CosmeticMachineOdds.entries.sumOf { it.weight }
            val randomValue = Random.nextDouble(totalWeight)

            var cumulativeWeight = 0.0
            for (rarity in CosmeticMachineOdds.entries) {
                cumulativeWeight += rarity.weight
                if (randomValue < cumulativeWeight) {
                    return rarity
                }
            }

            logger.warning("Unreachable code hit! No rarity selected")
            return COMMON // Should be unreachable but default to COMMON in case of issue
        }

        private fun getRandomMachineCosmeticFromRarity(rarity: CosmeticMachineOdds): Cosmetic {
            return Cosmetic.entries.filter { cosmetic ->
                cosmetic.cosmeticRarity == rarity.itemRarity &&
                cosmetic.cosmeticObtainment == CosmeticObtainmentSource.GENERIC_MACHINE
            }.random()
        }
    }
}