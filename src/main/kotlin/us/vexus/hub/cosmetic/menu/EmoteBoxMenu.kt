package us.vexus.hub.cosmetic.menu

import us.vexus.hub.cosmetic.categories.hidden.emote.Emotes
import org.bukkit.entity.Player
import cc.fyre.stark.engine.menu.Button
import cc.fyre.stark.engine.menu.Menu
import us.vexus.hub.cosmetic.menu.EmoteButton

class EmoteBoxMenu : Menu() {

    override fun getTitle(player: Player): String {
        return "Emote Box"
    }

    override fun getButtons(player: Player): Map<Int, Button> {
        val buttons = hashMapOf<Int, Button>()

        var i = 0
        for (emote in Emotes.emotes) {
            buttons[i++] = EmoteButton(emote)
        }

        return buttons
    }

}