package us.vexus.hub.scoreboard

import cc.fyre.stark.Stark
import org.bukkit.ChatColor
import org.bukkit.entity.Player
import cc.fyre.stark.engine.scoreboard.ScoreGetter
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


import java.util.*

class HubScoreGetter : ScoreGetter {

    override fun getScores(scores: LinkedList<String>, player: Player) {
        val profile = Stark.instance.core.getProfileHandler().getByUUID(player.uniqueId)!!
        val rank = profile.getRank()
        val current = LocalDateTime.now()

        val formatter = DateTimeFormatter.ofPattern("&8MM/dd/yy &7HH:mm:ss a")
        val formatted = current.format(formatter)
        scores.add("&a&b&7&m------------------")
        scores.add("$formatted")
        scores.add("")
        scores.add("&ePlayers: &b${Stark.instance.core.servers.globalCount}&e/&b2,020")
        scores.add("")
        scores.add("&dYou:")
        if (rank.default) {
            scores.add(" &eRank: ${ChatColor.GREEN}${rank.displayName}")
        } else {
            scores.add(" &eRank: ${rank.gameColor}${rank.displayName}")
        }
        scores.add("")
        scores.add("&7hyzeria.com")
        scores.add("&b&7&m------------------")
    }

}