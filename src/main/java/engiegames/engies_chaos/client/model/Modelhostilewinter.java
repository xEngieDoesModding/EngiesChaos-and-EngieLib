package engiegames.engies_chaos.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelhostilewinter<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("engies_chaos", "modelhostilewinter"), "main");
	public final ModelPart Head;
	public final ModelPart Beanie;
	public final ModelPart Eyes2;
	public final ModelPart SideFins;
	public final ModelPart ShortTail;
	public final ModelPart FinTop;
	public final ModelPart Teeth;
	public final ModelPart Body;
	public final ModelPart RightArm;
	public final ModelPart LeftArm;

	public Modelhostilewinter(ModelPart root) {
		this.Head = root.getChild("Head");
		this.Beanie = this.Head.getChild("Beanie");
		this.Eyes2 = this.Beanie.getChild("Eyes2");
		this.SideFins = this.Beanie.getChild("SideFins");
		this.ShortTail = this.Beanie.getChild("ShortTail");
		this.FinTop = this.Beanie.getChild("FinTop");
		this.Teeth = this.Beanie.getChild("Teeth");
		this.Body = root.getChild("Body");
		this.RightArm = root.getChild("RightArm");
		this.LeftArm = root.getChild("LeftArm");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition Beanie = Head.addOrReplaceChild("Beanie",
				CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -1.0F, -5.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.025F)).texOffs(0, 12).addBox(-4.5F, -3.0F, -4.5F, 9.0F, 2.0F, 9.0F, new CubeDeformation(0.025F)),
				PartPose.offset(0.0F, -6.0F, 0.0F));
		PartDefinition Eyes2 = Beanie.addOrReplaceChild("Eyes2",
				CubeListBuilder.create().texOffs(8, 28).addBox(-4.75F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(8, 28).mirror().addBox(2.75F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(0.0F, -2.25F, -3.25F));
		PartDefinition SideFins = Beanie.addOrReplaceChild("SideFins", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, 0.0F));
		PartDefinition sidefin_r1 = SideFins.addOrReplaceChild("sidefin_r1", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8727F));
		PartDefinition sidefin_r2 = SideFins.addOrReplaceChild("sidefin_r2", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, -0.5F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8727F));
		PartDefinition ShortTail = Beanie.addOrReplaceChild("ShortTail", CubeListBuilder.create(), PartPose.offset(-0.0305F, -1.5315F, 5.8215F));
		PartDefinition shark_r1 = ShortTail.addOrReplaceChild("shark_r1", CubeListBuilder.create().texOffs(16, 23).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.025F)),
				PartPose.offsetAndRotation(0.0008F, 0.4419F, 0.5292F, -0.7854F, 0.0F, 0.0F));
		PartDefinition shark_r2 = ShortTail.addOrReplaceChild("shark_r2", CubeListBuilder.create().texOffs(26, 23).addBox(-0.5F, 0.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0008F, -3.2704F, 1.5921F, -0.7854F, 0.0F, 0.0F));
		PartDefinition FinTop = Beanie.addOrReplaceChild("FinTop", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, -0.8727F, 0.0F, 0.0F));
		PartDefinition cube_r1 = FinTop.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 28).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.01F)),
				PartPose.offsetAndRotation(0.5F, -1.9543F, 0.4324F, 0.0F, -0.4363F, 0.0F));
		PartDefinition cube_r2 = FinTop.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 28).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.01F)),
				PartPose.offsetAndRotation(-0.475F, -1.9543F, 0.4324F, 0.0F, 0.4363F, 0.0F));
		PartDefinition Teeth = Beanie.addOrReplaceChild("Teeth", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, -4.0F));
		PartDefinition cube_r3 = Teeth.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(16, 30).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -0.4F, -0.5F, 0.0F, 0.0F, 0.7854F));
		PartDefinition cube_r4 = Teeth.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(16, 30).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, -0.4F, -0.5F, 0.0F, 0.0F, 0.7854F));
		PartDefinition cube_r5 = Teeth.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(16, 30).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.5F, -0.4F, 1.0F, 1.5708F, 0.7854F, 1.5708F));
		PartDefinition cube_r6 = Teeth.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(16, 30).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5F, -0.4F, 1.0F, 1.5708F, 0.7854F, 1.5708F));
		PartDefinition cube_r7 = Teeth.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(16, 30).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, -0.4F, -0.5F, 0.0F, 0.0F, 0.7854F));
		PartDefinition cube_r8 = Teeth.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(16, 30).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, -0.4F, -0.5F, 0.0F, 0.0F, 0.7854F));
		PartDefinition Body = partdefinition.addOrReplaceChild("Body",
				CubeListBuilder.create().texOffs(48, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.275F)).texOffs(48, 32).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.525F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm",
				CubeListBuilder.create().texOffs(72, 16).addBox(-4.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.275F)).texOffs(72, 32).addBox(-4.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.525F)),
				PartPose.offset(-4.0F, 2.0F, 0.0F));
		PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm",
				CubeListBuilder.create().texOffs(64, 48).addBox(0.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.275F)).texOffs(80, 48).addBox(0.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.525F)),
				PartPose.offset(4.0F, 2.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 96, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.RightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * limbSwingAmount;
		this.Head.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.Head.xRot = headPitch / (180F / (float) Math.PI);
		this.LeftArm.xRot = Mth.cos(limbSwing * 0.6662F) * limbSwingAmount;
	}
}