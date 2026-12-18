package com.yourname.tfprevivedcompat;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;

@Mod(TFPRevivedCompat.MOD_ID)
public class TFPRevivedCompat {
    public static final String MOD_ID = "tfprevived_compat";

    public TFPRevivedCompat(IEventBus modEventBus) {
        // Data overrides ship as this mod's normal resources. The ordering = "AFTER"
        // entries in neoforge.mods.toml make them win over the target mods' data.
        // Register the colony: advancement bridge only when MineColonies is present.
        // The check is done here (not in ColonyBridgeEvents) so the JVM never loads
        // ColonyBridgeEvents and its MC type references unless MC is actually loaded.
        if (ModList.get().isLoaded("minecolonies")) {
            ColonyBridgeEvents.register();
        }
    }
}
