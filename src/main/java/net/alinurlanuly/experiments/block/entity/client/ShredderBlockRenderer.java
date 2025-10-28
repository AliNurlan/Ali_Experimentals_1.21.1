package net.alinurlanuly.experiments.block.entity.client;

import net.alinurlanuly.experiments.block.entity.ShredderBlockEntity;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class ShredderBlockRenderer extends GeoBlockRenderer<ShredderBlockEntity> {
    public ShredderBlockRenderer(BlockEntityRendererProvider.Context context) {
        super(new ShredderBlockModel());
    }
}