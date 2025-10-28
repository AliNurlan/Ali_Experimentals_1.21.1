package net.alinurlanuly.experiments.block.entity.client;

import net.alinurlanuly.experiments.AliExperimentsMod;
import net.alinurlanuly.experiments.block.entity.ShredderBlockEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class ShredderBlockModel extends DefaultedEntityGeoModel<ShredderBlockEntity> {
    public ShredderBlockModel(){
        super(ResourceLocation.fromNamespaceAndPath(AliExperimentsMod.MOD_ID, "shredder"));
    }

    @Override
    public RenderType getRenderType(ShredderBlockEntity animatable, ResourceLocation texture) {
        return RenderType.entityTranslucent(getTextureResource(animatable));
    }
}