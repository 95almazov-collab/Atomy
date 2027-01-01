package com.atomy.block;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class IndustrialMachineBlock extends Block {
    private final Supplier<? extends Item> input;
    private final Supplier<? extends Item> output;
    private final int outputCount;

    public IndustrialMachineBlock(Properties properties, Supplier<? extends Item> input,
                                  Supplier<? extends Item> output, int outputCount) {
        super(properties);
        this.input = input;
        this.output = output;
        this.outputCount = outputCount;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        ItemStack held = player.getItemInHand(hand);
        if (held.isEmpty() || held.getItem() != input.get()) {
            if (level.isClientSide) player.displayClientMessage(
                    Component.literal("Input: " + input.get().getDescription().getString()), true);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        if (!level.isClientSide) {
            held.shrink(1);
            ItemStack result = new ItemStack(output.get(), outputCount);
            if (!player.getInventory().add(result)) player.drop(result, false);
            player.displayClientMessage(Component.literal("Processing complete: " +
                    output.get().getDescription().getString() + " x" + outputCount), true);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}