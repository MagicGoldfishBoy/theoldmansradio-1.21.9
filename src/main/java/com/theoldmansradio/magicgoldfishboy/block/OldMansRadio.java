package com.theoldmansradio.magicgoldfishboy.block;

import javax.annotation.Nullable;

import com.mojang.serialization.MapCodec;
import com.theoldmansradio.magicgoldfishboy.block.entity.OldMansRadioEntity;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

public class OldMansRadio extends BaseEntityBlock {

    public static final MapCodec<OldMansRadio> CODEC = simpleCodec(OldMansRadio::new);
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    @Override
    public MapCodec<OldMansRadio> codec() {
        return CODEC;
    }

    public OldMansRadio(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(POWERED, false));
    }
    
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<net.minecraft.world.level.block.Block, BlockState> builder) {
        builder.add(POWERED);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        
        if (level instanceof ServerLevel serverLevel && level.getBlockEntity(pos) instanceof OldMansRadioEntity oldmansradioentity) {
            level.setBlock(pos, state.setValue(POWERED, !state.getValue(POWERED)), 3);
            return InteractionResult.CONSUME;
        } else {
            return InteractionResult.PASS;
        }
    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new OldMansRadioEntity(pos, state);
    }
    
}
