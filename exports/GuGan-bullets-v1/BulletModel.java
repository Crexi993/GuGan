package com.gugan.client;

import com.gugan.entity.BulletEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * Multi-part .45 ACP bullet: brass case, rim, primer, extractor groove and a
 * stepped copper tip. Coordinates are in 1/16 block units, so no extra scaling
 * is needed in the renderer.
 */
public class BulletModel extends EntityModel<BulletEntity> {
    private final ModelPart bullet;

    public BulletModel(ModelPart root) {
        this.bullet = root.getChild("bullet");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bullet = root.addOrReplaceChild("bullet", CubeListBuilder.create(), PartPose.ZERO);

        // Brass case.
        bullet.addOrReplaceChild("case", CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-4.0F, -1.5F, -1.5F, 5.0F, 3.0F, 3.0F), PartPose.ZERO);

        // Rim, slightly wider than the case.
        bullet.addOrReplaceChild("rim", CubeListBuilder.create()
                .texOffs(18, 0)
                .addBox(-4.8F, -1.8F, -1.8F, 1.0F, 3.6F, 3.6F), PartPose.ZERO);

        // Dark extractor groove just in front of the rim.
        bullet.addOrReplaceChild("extractor", CubeListBuilder.create()
                .texOffs(16, 8)
                .addBox(-3.8F, -1.55F, -1.55F, 0.4F, 3.1F, 3.1F), PartPose.ZERO);

        // Primer in the middle of the base.
        bullet.addOrReplaceChild("primer", CubeListBuilder.create()
                .texOffs(24, 8)
                .addBox(-5.0F, -0.8F, -0.8F, 0.3F, 1.6F, 1.6F), PartPose.ZERO);

        // Copper bullet, stepped to read as a round nose.
        bullet.addOrReplaceChild("tip_base", CubeListBuilder.create()
                .texOffs(0, 16)
                .addBox(1.0F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F), PartPose.ZERO);
        bullet.addOrReplaceChild("tip_mid", CubeListBuilder.create()
                .texOffs(12, 16)
                .addBox(3.0F, -1.1F, -1.1F, 1.2F, 2.2F, 2.2F), PartPose.ZERO);
        bullet.addOrReplaceChild("tip_round", CubeListBuilder.create()
                .texOffs(20, 16)
                .addBox(4.2F, -0.7F, -0.7F, 0.5F, 1.4F, 1.4F), PartPose.ZERO);

        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public void setupAnim(BulletEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        // Static model; orientation is applied by the renderer.
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight,
                               int packedOverlay, int color) {
        this.bullet.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
