package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

@AllArgsConstructor
public class WorldGetCollidingBoundingBoxesEvent extends Event {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private Block block;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private BlockPos.MutableBlockPos di;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private List<AxisAlignedBB> dj;
}
