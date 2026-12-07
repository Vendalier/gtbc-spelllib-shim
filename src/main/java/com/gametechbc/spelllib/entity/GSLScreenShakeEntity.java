package com.gametechbc.spelllib.entity;

import com.spelllibshim.SpellLibShim;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Shim replacement for the SpellLib 1.x class that gtbcs_geomancy_plus 1.1.0
 * references but which does not exist in gtbcs_spell_lib 3.x.
 * Carries no visual/logic payload: it just exists, ticks briefly and discards.
 */
public class GSLScreenShakeEntity extends Entity {
    private static final int DEFAULT_LIFETIME = 40;
    private int lifeTicks = DEFAULT_LIFETIME;

    public GSLScreenShakeEntity(EntityType<? extends GSLScreenShakeEntity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
        this.setNoGravity(true);
        this.setSilent(true);
        this.setInvisible(true);
    }

    public GSLScreenShakeEntity(Level level) {
        this(SpellLibShim.SCREEN_SHAKE.get(), level);
    }

    public GSLScreenShakeEntity(Level level, double x, double y, double z) {
        this(level);
        this.setPos(x, y, z);
    }

    public GSLScreenShakeEntity(Level level, Vec3 pos, float intensity, int duration) {
        this(level);
        this.setPos(pos.x, pos.y, pos.z);
        this.lifeTicks = Math.max(1, duration);
    }

    public GSLScreenShakeEntity(Level level, double x, double y, double z, float intensity, int duration) {
        this(level, x, y, z);
        this.lifeTicks = Math.max(1, duration);
    }

    public GSLScreenShakeEntity(Level level, float intensity, int duration) {
        this(level);
        this.lifeTicks = Math.max(1, duration);
    }

    @Override
    public void tick() {
        super.tick();
        if (--this.lifeTicks <= 0) {
            this.discard();
        }
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }
}
