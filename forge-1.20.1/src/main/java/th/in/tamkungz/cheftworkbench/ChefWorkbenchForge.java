package th.in.tamkungz.cheftworkbench;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import th.in.tamkungz.cheftworkbench.registry.ModRegistry;

@Mod(ChefWorkbenchForge.MOD_ID)
public final class ChefWorkbenchForge {
    public static final String MOD_ID = "cheftworkbench";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ChefWorkbenchForge() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModRegistry.register(modBus);
        LOGGER.info("Chef's Workbench {} loaded for Forge", "0.1.0");
    }
}
