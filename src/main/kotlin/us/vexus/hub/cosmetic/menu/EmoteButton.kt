package us.vexus.hub.cosmetic.menu

import us.vexus.hub.cosmetic.categories.hidden.emote.Emote
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.inventory.ClickType
import cc.fyre.stark.engine.menu.Button
import us.vexus.hub.HubLang.FIRST_COLOR
import us.vexus.hub.HubLang.SECOND_COLOR

class EmoteButton(private val emote: Emote) : Button() {

    override fun getMaterial(player: Player): Material? {
        return emote.getIcon().itemType
    }

    override fun getDamageValue(player: Player): Byte {
        return emote.getIcon().data
    }

    override fun getName(player: Player): String? {
        return "${FIRST_COLOR}${emote.getDisplayName()}"
    }

    override fun getDescription(player: Player): List<String>? {
        val description = arrayListOf<String>()
        description.add("")

        for (line in emote.getDescription()) {
            description.add(line)
        }

        description.add("")
        description.add("${SECOND_COLOR}Click to perform this emote.")

        return description
    }

    override fun clicked(player: Player, slot: Int, clickType: ClickType) {
        player.closeInventory()
        emote.playEffect(player.eyeLocation.clone().add(player.location.direction))
    }

}