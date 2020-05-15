package us.vexus.hub.cosmetic.categories

import us.vexus.hub.cosmetic.Cosmetic
import us.vexus.hub.cosmetic.CosmeticCategory
import us.vexus.hub.cosmetic.categories.particles.WaterRings
import us.vexus.hub.cosmetic.categories.particles.LavaRings
import us.vexus.hub.cosmetic.categories.particles.SlimeRings
import org.bukkit.Material
import org.bukkit.material.MaterialData

class ParticlesCosmeticCategory : CosmeticCategory {

    private val cosmetics = arrayListOf(
            LavaRings(),
            WaterRings(),
            SlimeRings()
    )

    override fun getIcon(): MaterialData {
        return MaterialData(Material.RECORD_4)
    }

    override fun getName(): String {
        return "Particles"
    }

    override fun getCosmetics(): List<Cosmetic> {
        return ArrayList(cosmetics)
    }

}