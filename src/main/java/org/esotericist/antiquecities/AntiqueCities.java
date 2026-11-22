package org.esotericist.antiquecities;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import org.esotericist.antiquecities.proxy.CommonProxy;

@Mod(modid = AntiqueCities.MODID, name = AntiqueCities.NAME, version = AntiqueCities.VERSION, acceptedMinecraftVersions = "[1.12,1.12.2]", dependencies = AntiqueCities.dependencies)
public class AntiqueCities {
    public static final String MODID = "antiquecities";
    public static final String NAME = "AntiqueCities";
    public static final String VERSION = "1.2.1";
    public static final String dependencies = "required-after:antiqueatlas@[1.12.2-4.4.9,);required-after:lostcities@[1.12-2.0.10,)";
    private static Logger logger;
    
    @SidedProxy(clientSide = "org.esotericist.antiquecities.proxy.ClientProxy", serverSide = "org.esotericist.antiquecities.proxy.CommonProxy")
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        MinecraftForge.EVENT_BUS.register(LostCitiesEventHandler.class);
    }

    @EventHandler
    public void PostInit(FMLPostInitializationEvent event) {
        LostCitiesEventHandler.postInit();
        proxy.postInit(event);
    }
}
