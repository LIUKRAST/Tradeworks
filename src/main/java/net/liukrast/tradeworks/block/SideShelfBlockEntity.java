package net.liukrast.tradeworks.block;

import com.simibubi.create.content.logistics.tableCloth.TableClothBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class SideShelfBlockEntity extends TableClothBlockEntity {
    public SideShelfBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        facing = alignedFacing(state, facing);
    }

    @Override
    public void lazyTick() {
        super.lazyTick();
        checkFacing();
    }

    @Override
    protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(tag, registries, clientPacket);
        alignFacing(getBlockState());
    }

    @Override
    @SuppressWarnings("deprecation")
    public void setBlockState(BlockState state) {
        super.setBlockState(state);
        if (alignFacing(state))
            setChanged();
    }

    public void checkFacing() {
        if (alignFacing(getBlockState())) {
            setChanged();
            sendData();
        }
    }

    private boolean alignFacing(BlockState state) {
        Direction aligned = alignedFacing(state, facing);
        if (aligned == facing)
            return false;
        facing = aligned;
        return true;
    }

    static Direction alignedFacing(BlockState state, Direction facing) {
        if (state.getBlock() instanceof SideShelfBlock)
            return state.getValue(SideShelfBlock.HORIZONTAL_FACING);
        if (state.getBlock() instanceof ShelfBlock) {
            Direction.Axis axis = state.getValue(ShelfBlock.HORIZONTAL_AXIS);
            if (facing.getAxis() == axis)
                return facing;
            return facing.getAxis().isHorizontal() ? facing.getClockWise() : Direction.fromAxisAndDirection(axis, Direction.AxisDirection.POSITIVE);
        }
        return facing;
    }

    @Override
    public ItemInteractionResult use(Player player, BlockHitResult ray) {
        var res = super.use(player, ray);
        checkFacing();
        return res;
    }
}
