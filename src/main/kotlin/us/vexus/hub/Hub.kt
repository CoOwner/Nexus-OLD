package us.vexus.hub

import us.vexus.hub.cosmetic.CosmeticListeners
import us.vexus.hub.cosmetic.Cosmetics
import us.vexus.hub.cosmetic.CosmeticsTickRunnable
import us.vexus.hub.listener.HubListeners
import us.vexus.hub.listener.PreventionListeners
import us.vexus.hub.mongo.Mongo
import us.vexus.hub.mongo.MongoCredentials
import us.vexus.hub.scoreboard.HubScoreGetter
import org.bukkit.entity.ExperienceOrb
import org.bukkit.entity.Item
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import cc.fyre.stark.engine.scoreboard.ScoreboardConfiguration
import cc.fyre.stark.engine.scoreboard.TitleGetter
import cc.fyre.stark.Stark

class Hub : JavaPlugin() {

    lateinit var mongo: Mongo
    lateinit var cosmetics: Cosmetics

    override fun onEnable() {
        instance = this

        saveDefaultConfig()
        loadDatabase()
        loadEngineAdapters()
        registerListeners()

        cosmetics = Cosmetics()

        server.scheduler.runTaskTimerAsynchronously(this, CosmeticsTickRunnable(), 1L, 1L)

        cleanupWorld()
    }

    private fun loadDatabase() {
        val builder = MongoCredentials.Builder()
                .host(config.getString("Mongo.Host"))
                .port(config.getInt("Mongo.Port"))

        if (config.contains("Mongo.Authentication.Username")) {
            builder.username(config.getString("Mongo.Authentication.Username"))
        }

        if (config.contains("Mongo.Authentication.Password")) {
            builder.password(config.getString("Mongo.Authentication.Password"))
        }

        mongo = Mongo("hub")
        mongo.load(builder.build())
    }

    private fun loadEngineAdapters() {
        Stark.instance.tabEngine.layoutProvider = null

        Stark.instance.scoreboardEngine.configuration = ScoreboardConfiguration(
                TitleGetter.forStaticString("&6&lHyzeria"),
                HubScoreGetter()
        )
    }

    private fun registerListeners() {
        val pluginManager = server.pluginManager
        pluginManager.registerEvents(HubListeners(), this)
        pluginManager.registerEvents(CosmeticListeners(), this)
        pluginManager.registerEvents(PreventionListeners(), this)
    }

    private fun cleanupWorld() {
        server.worlds[0].time = 4000

        for (entity in server.worlds[0].entities) {
            if (entity is Player) {
                continue
            }

            if (entity is LivingEntity || entity is Item || entity is ExperienceOrb) {
                entity.remove()
            }
        }
    }

    companion object {
        lateinit var instance: Hub
    }

}