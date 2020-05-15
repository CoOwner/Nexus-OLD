package us.vexus.hub.cosmetic.categories

import us.vexus.hub.cosmetic.Cosmetic
import us.vexus.hub.cosmetic.CosmeticCategory
import us.vexus.hub.cosmetic.categories.wearables.RankArmourCosmetic
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.material.MaterialData

class WearablesCosmeticCategory : CosmeticCategory {

    private val cosmetics = arrayListOf(
            RankArmourCosmetic("Owner", "rank.owner", true, Color.fromRGB(156, 10, 8)),
            RankArmourCosmetic("Manager", "rank.manager", true, Color.fromRGB(196, 14, 47)),
            RankArmourCosmetic("Admin", "rank.admin", true, Color.fromRGB(209, 35, 29)),
            RankArmourCosmetic("Mod", "rank.moderator", true, Color.PURPLE),
            RankArmourCosmetic("T-Mod", "rank.trial-mod", true, Color.fromRGB(15, 214, 214)),
            RankArmourCosmetic("Royalty", "rank.supreme", false, Color.BLUE),
            RankArmourCosmetic("Epic", "rank.epic", false, Color.fromRGB(0, 170, 170)),
            RankArmourCosmetic("Supreme", "rank.supreme", false, Color.BLUE),
            RankArmourCosmetic("HighClass", "rank.highclass", false, Color.FUCHSIA),
            RankArmourCosmetic("Premium+", "rank.premiumplus", false, Color.AQUA),
            RankArmourCosmetic("Premium", "rank.premium", false, Color.AQUA)
    )

    override fun getIcon(): MaterialData {
        return MaterialData(Material.LEATHER_CHESTPLATE)
    }

    override fun getName(): String {
        return "Clothing"
    }

    override fun getCosmetics(): List<Cosmetic> {
        return ArrayList(cosmetics)
    }

}