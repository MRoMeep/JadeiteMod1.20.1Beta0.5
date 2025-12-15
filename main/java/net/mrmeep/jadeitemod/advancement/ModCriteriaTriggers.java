package net.mrmeep.jadeitemod.advancement;

import net.minecraft.advancements.CriteriaTriggers;

public class ModCriteriaTriggers {

    public static UpgradeFarmlandTrigger UPGRADE_FARMLAND = new UpgradeFarmlandTrigger();

    public static void register() {
        CriteriaTriggers.register(UPGRADE_FARMLAND);
    }
}
