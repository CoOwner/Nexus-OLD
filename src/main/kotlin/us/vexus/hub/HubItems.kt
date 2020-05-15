package us.vexus.hub

import org.bukkit.ChatColor
import org.bukkit.Material
import cc.fyre.stark.util.ItemBuilder
import cc.fyre.stark.util.ItemUtils
import us.vexus.hub.HubLang.FIRST_COLOR

object HubItems {

    val SELECTOR = ItemBuilder.of(Material.WATCH)
            .name("${ChatColor.BLUE}${HubLang.LEFT_ARROW_NAKED} ${ChatColor.GOLD}${ChatColor.BOLD}Server Navigator ${ChatColor.BLUE}${HubLang.RIGHT_ARROW_NAKED}")
            .build()

    val COSMETICS = ItemBuilder.of(Material.BEACON)
            .name("${ChatColor.BLUE}${HubLang.LEFT_ARROW_NAKED} ${ChatColor.LIGHT_PURPLE}${ChatColor.BOLD}GADGETS MENU ${ChatColor.BLUE}${HubLang.RIGHT_ARROW_NAKED}")
            .build()

    val ENDER_BUTT = ItemBuilder.of(Material.ENDER_PEARL)
            .name("${ChatColor.BLUE}${HubLang.LEFT_ARROW_NAKED} ${ChatColor.DARK_PURPLE}${ChatColor.BOLD}EnderButt ${ChatColor.BLUE}${HubLang.RIGHT_ARROW_NAKED}")
            .build()

    val EMOTE_BOX = ItemBuilder.of(Material.CHEST)
            .name("${ChatColor.BLUE}${HubLang.LEFT_ARROW_NAKED} ${ChatColor.GREEN}${ChatColor.BOLD}Emote Box ${ChatColor.BLUE}${HubLang.RIGHT_ARROW_NAKED}")
            .build()

}