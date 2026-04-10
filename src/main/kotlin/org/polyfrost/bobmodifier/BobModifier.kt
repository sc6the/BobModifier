package org.polyfrost.bobmodifier

import net.minecraft.command.CommandBase
import net.minecraft.command.ICommandSender
import net.minecraftforge.client.ClientCommandHandler
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.common.event.FMLInitializationEvent
import org.polyfrost.bobmodifier.config.BobConfig

@Mod(
    name = BobModifier.NAME,
    modid = BobModifier.ID,
    version = BobModifier.VERSION,
    modLanguageAdapter = "cc.polyfrost.oneconfig.utils.KotlinLanguageAdapter"
)
object BobModifier {

    const val NAME = "@NAME@"
    const val VERSION = "@VER@"
    const val ID = "@ID@"

    @Mod.EventHandler
    fun onInit(@Suppress("UNUSED_PARAMETER") event: FMLInitializationEvent) {
        BobConfig.preload()
        ClientCommandHandler.instance.registerCommand(BobCommand)
    }
}

private object BobCommand : CommandBase() {
    override fun getCommandName() = "bobmodifier"
    override fun getCommandAliases() = listOf("bob")
    override fun getRequiredPermissionLevel() = 0
    override fun getCommandUsage(sender: ICommandSender?) = "/bobmodifier or /bob"
    override fun processCommand(sender: ICommandSender?, args: Array<out String>?) {
        BobConfig.openGui()
    }
}
