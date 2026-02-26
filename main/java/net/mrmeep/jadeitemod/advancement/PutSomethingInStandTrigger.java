package net.mrmeep.jadeitemod.advancement;

import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class PutJadeInStandTrigger extends SimpleCriterionTrigger<PutJadeInStandTrigger.TriggerInstance> {
    private static final ResourceLocation ID = new ResourceLocation("jadeite_mod", "put_jade_in_stand");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    protected TriggerInstance createInstance(JsonObject json, ContextAwarePredicate player, DeserializationContext context) {
        return new TriggerInstance(player);
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, instance -> true);
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        public TriggerInstance(ContextAwarePredicate player) {
            super(PutJadeInStandTrigger.ID, player);
        }
    }
}