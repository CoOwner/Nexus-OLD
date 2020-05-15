package us.vexus.hub.util

import net.minecraft.server.v1_7_R4.PacketPlayOutWorldParticles
import org.bukkit.Location
import org.bukkit.craftbukkit.v1_7_R4.CraftWorld
import org.bukkit.entity.Player

/**
 * A class to simplify sending particles to players.
 *
 * Also created to fix the issue of bukkit sometimes
 * not sending the particle or sending the particle
 * in varying speeds / sizes.
 */
object ParticleUtil {

    fun sendsParticleToAll(vararg particleMetas: ParticleMeta) {
        val packets = buildPackets(*particleMetas) // Need to pass the variable so the spread operator is used

        packets.forEach { pair ->
            (pair.first.world as CraftWorld).handle.playerMap.forEachNearby(pair.first.x, pair.first.y, pair.first.z, 64.0, true) { player ->
                player.playerConnection.sendPacket(pair.second)
            }
        }
    }

    /**
     * Sends an array [PacketPlayOutWorldParticles] to all online
     * [Player]'s that can see the @param [sender]
     *
     * @param [sender] the sender of the [ParticleMeta]
     */
    fun sendsParticleToAllFromPlayer(sender: Player, vararg particleMetas: ParticleMeta) {
        val packets = buildPackets(*particleMetas) // Need to pass the variable so the spread operator is used

        packets.forEach { pair ->
            (pair.first.world as CraftWorld).handle.playerMap.forEachNearby(pair.first.x, pair.first.y, pair.first.z, 64.0, true) { player ->
                if (player.bukkitEntity.canSee(sender)) {
                    player.playerConnection.sendPacket(pair.second)
                }
            }
        }
    }

    // name x y z offX offY offZ speed count
    private fun buildPackets(vararg particleMetas: ParticleMeta): ArrayList<Pair<Location, PacketPlayOutWorldParticles>> {
        val packets = arrayListOf<Pair<Location, PacketPlayOutWorldParticles>>()

        for (meta in particleMetas) {
            packets.add(meta.location to PacketPlayOutWorldParticles(
                    meta.effect.getName(),
                    meta.location.x.toFloat(),
                    meta.location.y.toFloat(),
                    meta.location.z.toFloat(),
                    meta.offsetX,
                    meta.offsetY,
                    meta.offsetZ,
                    meta.speed,
                    meta.amount))
        }

        return packets
    }
}