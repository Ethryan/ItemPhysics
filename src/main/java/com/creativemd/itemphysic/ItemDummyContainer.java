package com.creativemd.itemphysic;

import java.util.Arrays;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;

import com.creativemd.creativecore.common.packet.CreativeCorePacket;
import com.creativemd.itemphysic.config.ItemConfigSystem;
import com.creativemd.itemphysic.packet.DropPacket;
import com.creativemd.itemphysic.packet.PickupPacket;
import com.creativemd.itemphysic.physics.ClientPhysic;
import com.creativemd.itemphysic.physics.ServerPhysic;
import com.google.common.eventbus.EventBus;
import com.google.common.eventbus.Subscribe;

import cpw.mods.fml.common.DummyModContainer;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.LoadController;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.ModMetadata;
import cpw.mods.fml.common.Optional.Method;
import cpw.mods.fml.common.event.FMLConstructionEvent;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.gameevent.TickEvent.RenderTickEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class ItemDummyContainer extends DummyModContainer {

    public ItemDummyContainer() {

        super(new ModMetadata());
        ModMetadata meta = getMetadata();
        meta.modId = "itemphysic";
        meta.name = "ItemPhysic";
        meta.version = Tags.VERSION; // String.format("%d.%d.%d.%d", majorVersion, minorVersion, revisionVersion,
                                // buildVersion);
        meta.credits = "CreativeMD";
        meta.authorList = Arrays.asList("CreativeMD");
        meta.description = "";
        meta.url = "";
        meta.updateUrl = "";
        meta.screenshots = new String[0];
        meta.logoFile = "";
    }

    @Override
    public boolean registerBus(EventBus bus, LoadController controller) {
        bus.register(this);
        return true;
    }

    @Subscribe
    public void modConstruction(FMLConstructionEvent evt) {

    }

    @Subscribe
    public void init(FMLInitializationEvent evt) {

        if (!ItemTransformer.isLite) {
            MinecraftForge.EVENT_BUS.register(new EventHandler());
            FMLCommonHandler.instance()
                .bus()
                .register(new EventHandler());
            initFull();
        } else {
            MinecraftForge.EVENT_BUS.register(new EventHandlerLite());
            FMLCommonHandler.instance()
                .bus()
                .register(new EventHandlerLite());
        }
    }

    @Method(modid = "creativecore")
    public static void initFull() {
        CreativeCorePacket.registerPacket(DropPacket.class, "IPDrop");

        CreativeCorePacket.registerPacket(PickupPacket.class, "IPPick");

        try {
            if (!ItemTransformer.isLite && Loader.isModLoaded("ingameconfigmanager")) {
                ItemConfigSystem.loadConfig();
            }
        } catch (Exception e) {}
    }

    public static Configuration config;

    public static float rotateSpeed = 1.0F;

    @Subscribe
    public void preInit(FMLPreInitializationEvent evt) {
        config = new Configuration(evt.getSuggestedConfigurationFile());
        config.load();
        if (!ItemTransformer.isLite) {
            despawnItem = config.get("Item", "despawn", 6000)
                .getInt(6000);
            customPickup = config.get("Item", "customPickup", false)
                .getBoolean(false);
            customThrow = config.get("Item", "customThrow", true)
                .getBoolean(true);
        }
        rotateSpeed = config.getFloat("rotateSpeed", "Item", 1.0F, 0, 100, "");
        config.save();
        ServerPhysic.loadItemList();
    }

    @Subscribe
    @SideOnly(Side.CLIENT)
    public void onRender(RenderTickEvent evt) {
        ClientPhysic.tick = System.nanoTime();
    }

    @Subscribe
    public void postInit(FMLPostInitializationEvent evt) {

    }

    public static int despawnItem;
    public static boolean customPickup;
    public static boolean customThrow;

}
