package us.vexus.hub.cosmetic.categories.hidden.emote

import us.vexus.hub.cosmetic.categories.hidden.emote.impl.ExplosionEmote
import us.vexus.hub.cosmetic.categories.hidden.emote.impl.HeartEmote

object Emotes {

    val emotes = arrayListOf<Emote>(
            HeartEmote(),
            ExplosionEmote()
    )

}