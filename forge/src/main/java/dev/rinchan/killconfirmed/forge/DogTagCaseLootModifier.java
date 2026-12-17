package dev.rinchan.killconfirmed.forge;

import com.mojang.serialization.Codec;
import dev.rinchan.killconfirmed.KillConfirmed;
import dev.rinchan.killconfirmed.portable.DogTagCaseModel;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import org.jetbrains.annotations.NotNull;

public final class DogTagCaseLootModifier implements IGlobalLootModifier {
    public static final DogTagCaseLootModifier INSTANCE = new DogTagCaseLootModifier();
    public static final Codec<DogTagCaseLootModifier> CODEC = Codec.unit(INSTANCE);

    private DogTagCaseLootModifier() {}

    @NotNull
    @Override
    public ObjectArrayList<ItemStack> apply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (!KillConfirmed.config().enableCaseLoot()) {
            return generatedLoot;
        }
        ResourceLocation tableId = context.getQueriedLootTableId();
        if (tableId == null || !DogTagCaseModel.isEligibleChestLoot(tableId.toString())) {
            return generatedLoot;
        }
        if (context.getRandom().nextFloat() < DogTagCaseModel.STRUCTURE_LOOT_CHANCE) {
            generatedLoot.add(new ItemStack(KillConfirmed.dogTagCase()));
        }
        return generatedLoot;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
