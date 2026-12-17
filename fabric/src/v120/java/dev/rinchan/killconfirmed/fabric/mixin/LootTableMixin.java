package dev.rinchan.killconfirmed.fabric.mixin;

import dev.rinchan.killconfirmed.KillConfirmed;
import dev.rinchan.killconfirmed.portable.DogTagCaseModel;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LootTable.class)
public abstract class LootTableMixin {
    @Shadow
    @Final
    @Nullable
    ResourceLocation randomSequence;

    @Inject(
            method = "getRandomItems(Lnet/minecraft/world/level/storage/loot/LootContext;)Lit/unimi/dsi/fastutil/objects/ObjectArrayList;",
            at = @At("RETURN"))
    private void killConfirmed$appendDogTagCase(
            LootContext context, CallbackInfoReturnable<ObjectArrayList<ItemStack>> cir) {
        if (!KillConfirmed.config().enableCaseLoot()) return;
        ResourceLocation tableId = this.randomSequence;
        if (tableId == null || !DogTagCaseModel.isEligibleChestLoot(tableId.toString())) return;
        if (context.getRandom().nextFloat() < DogTagCaseModel.STRUCTURE_LOOT_CHANCE) {
            cir.getReturnValue().add(new ItemStack(KillConfirmed.dogTagCase()));
        }
    }
}
