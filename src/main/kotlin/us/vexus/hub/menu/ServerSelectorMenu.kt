package us.vexus.hub.menu

import org.bukkit.Material
import org.bukkit.entity.Player
import cc.fyre.stark.engine.menu.Button
import cc.fyre.stark.engine.menu.Menu
import cc.fyre.stark.Stark

class ServerSelectorMenu : Menu() {

    init {
        autoUpdate = true
        updateAfterClick = true
    }

    override fun getTitle(player: Player): String {
        return "Game Modes, where to?"
    }

    override fun getButtons(player: Player): Map<Int, Button> {
        val buttons = hashMapOf<Int, Button>()

        buttons[3] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Rampage-NA"),
                ServerTypeMeta(
                        Material.DIAMOND_SWORD,
                        "Rampage-NA",
                        arrayListOf(
                                "&8Copetitive",
                                "&7&m-----------------------------------",
                                "&7Practice your pvp skills with a range",
                                "&7of ladders to select, join events and",
                                "&7have fun",
                                "",
                                "&7Includes...",
                                "&7- Ranked & Unranked",
                                "&7- &7Team Fighting",
                                "&7- &7Hosted events",
                                "&7- &7Tournaments",
                                "&7&m-----------------------------------"
                        )
                )
        )

        buttons[5] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Rampage-EU"),
                ServerTypeMeta(
                        Material.GOLD_SWORD,
                        "Rampage-EU",
                        arrayListOf(
                                "&8Copetitive",
                                "&7&m-----------------------------------",
                                "&7Practice your pvp skills with a range",
                                "&7of ladders to select, join events and",
                                "&7have fun",
                                "",
                                "&7Includes...",
                                "&7- Ranked & Unranked",
                                "&7- Team Fighting",
                                "&7- Hosted events",
                                "&7- Tournaments",
                                "&7&m-----------------------------------"
                        )
                )
        )

        buttons[20] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Brawl"),
                ServerTypeMeta(
                        Material.FISHING_ROD,
                        "Brawl",
                        arrayListOf(
                                "&8Copetitive",
                                "&7&m-----------------------------------",
                                "&7Brawl allows you to practice your",
                                "&7skills and aim for a spot on the",
                                "&7leaderboards.",
                                "",
                                "&7Includes...",
                                "&7- Kits",
                                "&7- Events",
                                "&7- Hosted events",
                                "&7- FFA",
                                "&7&m-----------------------------------"
                        )
                )
        )
        buttons[22] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Fortresses"),
                ServerTypeMeta(
                        Material.GOLDEN_APPLE,
                        "Fortresses",
                        arrayListOf(
                                "&8Survival",
                                "&7&m-----------------------------------",
                                "&7Survive in a vast world",
                                "&7with a constantly shrinking",
                                "&7border and no natural",
                                "&7regeneration",
                                "",
                                "&7Includes...",
                                "&7- Kits",
                                "&7- Events",
                                "&7- Player hosted events",
                                "&7- FFA",
                                "&7&m-----------------------------------"
                        )
                )
        )
        buttons[24] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("PvPTactics"),
                ServerTypeMeta(
                        Material.BOW,
                        "PvPTactics",
                        arrayListOf(
                                "&8Copetitive",
                                "&c&lSoon"
                        )
                )
        )
        buttons[37] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Quarters-Lobby"),
                ServerTypeMeta(
                        Material.BEACON,
                        "Quarters",
                        arrayListOf(
                                "&8Minigame",
                                "&7&m-----------------------------------",
                                "&7HCF without that much grind,",
                                "&7mine, sell, buy to instantly",
                                "&7battle your enemies!",
                                "",
                                "&7Includes...",
                                "&7- Koth",
                                "&7- achievements",
                                "&7- Parties",
                                "&7&m-----------------------------------"
                        )
                )
        )
        buttons[38] = ServerTypeButton(
                    Stark.instance.core.servers.getServerByName("HardcoreGames-Lobby"),
                ServerTypeMeta(
                        Material.BOWL,
                        "HardcoreGames",
                        arrayListOf(
                                "&8Minigame",
                                "&7&m-----------------------------------",
                                "&7The Harcore Games is a brutal,",
                                "&7all-out battle to the death",
                                "&7Players spawn in the open countryside",
                                "&7with no equipment, except for simple kits.",
                                "&7Last man standing wins.",
                                "",
                                "&7Includes...",
                                "&7- Soup Healing",
                                "&7- mining",
                                "&7- various kits",
                                "&7&m-----------------------------------"
                        )
                )
        )
        buttons[39] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Simulator-Lobby"),
                ServerTypeMeta(
                        Material.APPLE,
                        "UHC Simulator",
                        arrayListOf(
                                "&8Minigame",
                                "&7&m-----------------------------------",
                                "&7UHC Simulator allows you to simulate an",
                                "&7actual late game UHC, some of it depends on luck,",
                                "&7but most of it depends on your own PvP skills,",
                                "&7get ready!",
                                "",
                                "&7Includes...",
                                "&7- Parties",
                                "&7- No vanilla healing",
                                "&7- various scenarios",
                                "&7&m-----------------------------------"
                        )
                )
        )
        buttons[40] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Soup"),
                ServerTypeMeta(
                        Material.MUSHROOM_SOUP,
                        "Soup",
                        arrayListOf(
                                "&8Minigame",
                                "&7&m-----------------------------------",
                                "&7Soup allows you to apply",
                                "&7your techniques with the abilities and",
                                "&7blocks in a magnificent fight.",
                                "",
                                "&7Includes...",
                                "&7- Soup Healing",
                                "&7- wide range of kits",
                                "&7- Player hosted events",
                                "&7- free kits weekends",
                                "&7&m-----------------------------------"
                        )
                )
        )
        buttons[41] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Soup"),
                ServerTypeMeta(
                        Material.EMERALD_BLOCK,
                        "Vault Battle",
                        arrayListOf(
                                "&8Minigame",
                                "&cError to read description"
                        )
                )
        )
        buttons[42] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Warfare"),
                ServerTypeMeta(
                        Material.EYE_OF_ENDER,
                        "Warfare",
                        arrayListOf(
                                "&7&m-----------------------------------",
                                "&8Minigame",
                                "&7A skywars based gamemode exclusive",
                                "&7to Hyzeria for the first time",
                                "&7with UHC, PotPvP & traditional gamemodes",
                                "",
                                "&7Includes...",
                                "&7- Parties",
                                "&7- Ranked",
                                "&7&m-----------------------------------"
                        )
                )
        )
        buttons[43] = ServerTypeButton(
                Stark.instance.core.servers.getServerByName("Eggwars"),
                ServerTypeMeta(
                        Material.DRAGON_EGG,
                        "Egg Wars",
                        arrayListOf(
                                "&7&m-----------------------------------",
                                "&8Minigame",
                                "&7Protect the egg at all costs as once it is destroyed,",
                                "&7there's no respawning. Take out other teams eggs",
                                "&7and be the last team standing to win.",
                                "",
                                "&7Includes...",
                                "&7- Kits",
                                "&7- 4v4v4v4",
                                "&7- Grace Period",
                                "&7&m-----------------------------------"
                        )
                )
        )
        buttons[36] = Button.placeholder(Material.AIR)

        return buttons
    }

}