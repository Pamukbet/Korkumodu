package com.knk.korkumodu;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

@Mod(modid = "korkumodu", name = "Korku Modu", version = "0.1.0",
     acceptableRemoteVersions = "*")
public class KorkuModu {

    @EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandBase() {
            public String getName() { return "korkutest"; }
            public String getUsage(ICommandSender s) { return "/korkutest"; }
            public int getRequiredPermissionLevel() { return 0; }
            public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
                sender.sendMessage(new TextComponentString("Korku Modu calisiyor."));
            }
        });
    }
}
