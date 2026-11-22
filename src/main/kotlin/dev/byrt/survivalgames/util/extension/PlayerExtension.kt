package dev.byrt.survivalgames.util.extension

import org.bukkit.entity.Player
/**
 * Gracefully decrements the amount of the held item by one,
 * or removes it entirely if only one item remains.
 **/
fun Player.decrementItemInHand() {
    player?.inventory?.itemInMainHand?.amount?.let {
        if(it > 1) {
            player?.inventory?.itemInMainHand?.amount--
        } else {
            player?.inventory?.setItemInMainHand(null)
        }
    }
}