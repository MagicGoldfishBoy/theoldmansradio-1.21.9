package com.theoldmansradio.magicgoldfishboy.block.entity;

import com.theoldmansradio.magicgoldfishboy.TheOldMansRadio;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class OldMansRadioEntity extends BlockEntity {
    public OldMansRadioEntity(BlockPos pos, BlockState blockState) {
        super(null, pos, blockState);
    }
    
    @Override
    public BlockEntityType<?> getType() {
        return TheOldMansRadio.OLD_MANS_RADIO_ENTITY.get();
    }
}
