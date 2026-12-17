package dev.rinchan.killconfirmed.neoforge;

import com.mojang.serialization.MapCodec;
import dev.rinchan.killconfirmed.KillConfirmed;
import dev.rinchan.killconfirmed.portable.DogTagCaseModel;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;

public final class DogTagCaseLootModifier implements IGlobalLootModifier {
    public static final DogTagCaseLootModifier INSTANCE = new DogTagCaseLootModifier();
    public static final MapCodec<DogTagCaseLootModifier> CODEC = MapCodec.unit(INSTANCE);

    private DogTagCaseLootModifier() {}

    @Override
    public ObjectArrayList<ItemStack> apply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (!KillConfirmed.config().enableCaseLoot()) {
            return generatedLoot;
        }
        var tableId = context.getQueriedLootTableId();
        if (tableId == null || !DogTagCaseModel.isEligibleChestLoot(tableId.toString())) {
            return generatedLoot;
        }
        if (context.getRandom().nextFloat() < DogTagCaseModel.STRUCTURE_LOOT_CHANCE) {
            generatedLoot.add(new ItemStack(KillConfirmed.dogTagCase()));
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    // Implements IGlobalLootModifier#priority() on NeoForge 26.x while remaining compatible with 1.21.1
    public int priority() {
        return 1000;
    }
}
