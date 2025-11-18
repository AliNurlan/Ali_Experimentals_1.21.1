package net.alinurlanuly.experiments.block.entity.client;

import net.alinurlanuly.experiments.AliExperimentsMod;
import net.alinurlanuly.experiments.block.entity.ShredderBlockEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.model.GeoModel;

//public class ShredderBlockModel extends DefaultedEntityGeoModel<ShredderBlockEntity> {
//    public ShredderBlockModel(){
//        super(ResourceLocation.fromNamespaceAndPath(AliExperimentsMod.MOD_ID, "shredder"));
//    }

public class ShredderBlockModel extends GeoModel<ShredderBlockEntity> {
//    public ShredderBlockModel(){
//        super(ResourceLocation.fromNamespaceAndPath(AliExperimentsMod.MOD_ID, "shredder"));
//    }

    @Override
    public ResourceLocation getTextureResource(ShredderBlockEntity animatable){
        return ResourceLocation.fromNamespaceAndPath(AliExperimentsMod.MOD_ID, "textures/block/shredder_texture.png");
    }

    @Override
    public ResourceLocation getModelResource(ShredderBlockEntity animatable){
        return ResourceLocation.fromNamespaceAndPath(AliExperimentsMod.MOD_ID, "geo/shredder.geo.json");
    }

    @Override
    public ResourceLocation getAnimationResource(ShredderBlockEntity animatable){
        return ResourceLocation.fromNamespaceAndPath(AliExperimentsMod.MOD_ID, "animations/shredder.animation.json");
    }

    @Override
    public RenderType getRenderType(ShredderBlockEntity animatable, ResourceLocation texture) {
        return RenderType.entityTranslucent(getTextureResource(animatable));
    }
}