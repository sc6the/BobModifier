package org.polyfrost.bobmodifier.config

import cc.polyfrost.oneconfig.config.Config
import cc.polyfrost.oneconfig.config.annotations.Slider
import cc.polyfrost.oneconfig.config.data.Mod
import cc.polyfrost.oneconfig.config.data.ModType
import org.polyfrost.bobmodifier.BobModifier

object BobConfig : Config(
    Mod(BobModifier.NAME, ModType.UTIL_QOL),
    "${BobModifier.ID}.json"
) {

    @JvmField
    @Slider(
        name = "First Person Bobbing",
        category = "General",
        subcategory = "Strength",
        description = "Walking bob when the camera is first person (F5 off). 0% = none, 100% = vanilla, 200% = double. Keep Video Settings → View Bobbing ON.",
        min = 0F,
        max = 200F
    )
    var firstPersonBobStrength = 100

    @JvmField
    @Slider(
        name = "Third Person Bobbing",
        category = "General",
        subcategory = "Strength",
        description = "Walking bob when the camera is third person (F5). Same scale as first person.",
        min = 0F,
        max = 200F
    )
    var thirdPersonBobStrength = 100

    init {
        initialize()
    }
}
