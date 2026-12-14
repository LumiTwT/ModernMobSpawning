package com.lumitwt.modernmobspawning;

import net.minecraft.entity.monster.EntityMob;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.eventhandler.Event;
import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;

@Mod(
    modid = ModernMobSpawning.MODID,
    version = Tags.VERSION,
    name = "Modern Mob Spawning",
    acceptedMinecraftVersions = "[1.7.10]",
    acceptableRemoteVersions = "*")
public class ModernMobSpawning {

    public static final String MODID = "modernmobspawning";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    // Minecraft 1.18 rule: hostile mobs only spawn at block light 0. The vanilla sky light check still applies.
    // Lowest priority, so an ALLOW from another mod can't bring back spawns in lit areas.
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onCheckSpawn(LivingSpawnEvent.CheckSpawn event) {
        if (!(event.entityLiving instanceof EntityMob)) return;
        int x = MathHelper.floor_float(event.x);
        int y = MathHelper.floor_float(event.y);
        int z = MathHelper.floor_float(event.z);
        if (event.world.getSavedLightValue(EnumSkyBlock.Block, x, y, z) > 0) {
            event.setResult(Event.Result.DENY);
        }
    }
}
