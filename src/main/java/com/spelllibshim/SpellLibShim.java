package com.spelllibshim;

import com.gametechbc.spelllib.entity.GSLScreenShakeEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(SpellLibShim.MODID)
public class SpellLibShim {
    public static final String MODID = "spelllib_shim";

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<GSLScreenShakeEntity>> SCREEN_SHAKE =
            ENTITIES.register("screen_shake", () ->
                    EntityType.Builder.<GSLScreenShakeEntity>of((EntityType<GSLScreenShakeEntity> type, Level level) -> new GSLScreenShakeEntity(type, level), MobCategory.MISC)
                            .noSummon()
                            .noSave()
                            .sized(0.1F, 0.1F)
                            .clientTrackingRange(1)
                            .updateInterval(1)
                            .build("screen_shake"));

    public SpellLibShim(IEventBus modBus, ModContainer container) {
        ENTITIES.register(modBus);
    }
}
