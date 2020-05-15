package us.vexus.hub.cosmetic.menu

import us.vexus.hub.Hub
import org.bukkit.Material
import org.bukkit.entity.Player
import cc.fyre.stark.engine.menu.Button
import cc.fyre.stark.engine.menu.Menu

class CosmeticCategoriesMenu : Menu() {

    init {
        placeholder = true
        updateAfterClick = true
    }

    override fun getTitle(player: Player): String {
        return "Gadgets Menu"
    }

    override fun getButtons(player: Player): Map<Int, Button> {
        val buttons = hashMapOf<Int, Button>()

        buttons[11] = CosmeticCategoryButton(Hub.instance.cosmetics.categories[0])
        buttons[15] = CosmeticCategoryButton(Hub.instance.cosmetics.categories[1])

        buttons[26] = Button.placeholder(Material.STAINED_GLASS_PANE, 15.toByte(), " ")

        return buttons
    }

}