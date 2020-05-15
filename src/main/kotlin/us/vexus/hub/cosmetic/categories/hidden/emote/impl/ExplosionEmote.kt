package us.vexus.hub.cosmetic.categories.hidden.emote.impl

import us.vexus.hub.cosmetic.categories.hidden.emote.Emote
import us.vexus.hub.util.ParticleMeta
import us.vexus.hub.util.ParticleUtil
import org.bukkit.Effect
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.material.MaterialData

class ExplosionEmote : Emote {

    override fun getDisplayName(): String {
        return "Explosion"
    }

    override fun getDescription(): List<String> {
        return arrayListOf("&ePerform a &6Explosion &eemote.")
    }

    override fun getIcon(): MaterialData {
        return MaterialData(Material.RED_ROSE)
    }

    override fun playEffect(location: Location) {
        ParticleUtil.sendsParticleToAll(ParticleMeta(location, Effect.EXPLOSION))
    }

}