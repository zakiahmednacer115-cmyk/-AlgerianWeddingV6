package dz.algerianwedding;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;

/** Client only: custom 3D armor models. */
final class OutfitModels {
    private static final Map<String, HumanoidModel<LivingEntity>> CACHE = new HashMap<>();

    static HumanoidModel<LivingEntity> get(String outfit, EquipmentSlot slot) {
        return CACHE.computeIfAbsent(outfit + "_" + slot.getName(), key -> bake(outfit, slot));
    }

    private static HumanoidModel<LivingEntity> bake(String outfit, EquipmentSlot slot) {
        float inflate = slot == EquipmentSlot.LEGS ? 0.5F : 1.0F;
        MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(inflate), 0.0F);
        PartDefinition root = mesh.getRoot();
        switch (outfit) {
            case "chedda" -> chedda(root, slot);
            case "caftan" -> caftan(root, slot);
            case "kabyle" -> kabyle(root, slot);
            case "karakou" -> karakou(root, slot);
            case "wedding" -> wedding(root, slot);
            case "fergani" -> fergani(root, slot);
            case "chaoui" -> chaoui(root, slot);
            case "naili" -> naili(root, slot);
            default -> { }
        }
        return new HumanoidModel<>(LayerDefinition.create(mesh, 128, 256).bakeRoot());
    }

    private static void add(PartDefinition root, String parent, String name, int u, int v,
                            float x, float y, float z, float w, float h, float d) {
        root.getChild(parent).addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(u, v).addBox(x, y, z, w, h, d), PartPose.ZERO);
    }

    private static void chedda(PartDefinition root, EquipmentSlot slot) {
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_0", 50, 72, -5.5F, -10.0F, -5.5F, 11.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_1", 74, 72, -5.5F, -10.0F, 4.5F, 11.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_2", 0, 49, -5.5F, -10.0F, -4.5F, 1.0F, 3.0F, 9.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_3", 20, 49, 4.5F, -10.0F, -4.5F, 1.0F, 3.0F, 9.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_4", 106, 72, -5.0F, -12.0F, -5.5F, 1.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_5", 98, 72, -3.0F, -13.0F, -5.5F, 1.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_6", 36, 72, -1.0F, -15.0F, -5.5F, 2.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_7", 102, 72, 2.0F, -13.0F, -5.5F, 1.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_8", 110, 72, 4.0F, -12.0F, -5.5F, 1.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_9", 42, 72, -5.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_10", 46, 72, 4.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_11", 0, 81, -5.0F, -7.0F, -5.4F, 10.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chedda_12", 50, 32, -5.0F, -8.0F, 5.3F, 10.0F, 14.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "chedda_13", 86, 61, -4.0F, 0.0F, -3.4F, 8.0F, 8.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "chedda_14", 0, 72, -5.5F, 8.0F, -3.5F, 11.0F, 2.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "chedda_15", 34, 61, -4.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "chedda_16", 40, 49, -5.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "chedda_17", 60, 61, -1.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "chedda_18", 68, 49, -0.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "chedda_19", 0, 61, -5.0F, 9.0F, -3.5F, 10.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "chedda_20", 72, 32, -6.0F, 13.0F, -4.5F, 12.0F, 5.0F, 9.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "chedda_21", 0, 32, -7.0F, 18.0F, -5.5F, 14.0F, 6.0F, 11.0F);
    }

    private static void caftan(PartDefinition root, EquipmentSlot slot) {
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_0", 0, 72, -5.5F, -8.0F, -5.5F, 11.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_1", 24, 72, -5.5F, -8.0F, 4.5F, 11.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_2", 90, 51, -5.5F, -8.0F, -4.5F, 1.0F, 1.0F, 9.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_3", 0, 62, 4.5F, -8.0F, -4.5F, 1.0F, 1.0F, 9.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_4", 48, 72, -5.0F, -9.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_5", 114, 62, -3.0F, -10.0F, -5.5F, 1.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_6", 108, 62, -1.0F, -11.0F, -5.5F, 2.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_7", 118, 62, 2.0F, -10.0F, -5.5F, 1.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_8", 52, 72, 4.0F, -9.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_9", 122, 62, -0.5F, -7.0F, -5.7F, 1.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "caftan_10", 0, 32, -5.5F, -8.0F, 5.3F, 11.0F, 18.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "caftan_11", 72, 62, -5.5F, 8.0F, -3.5F, 11.0F, 2.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "caftan_12", 20, 62, -4.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "caftan_13", 0, 51, -5.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "caftan_14", 46, 62, -1.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "caftan_15", 28, 51, -0.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "caftan_16", 56, 51, -5.0F, 9.0F, -3.5F, 10.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "caftan_17", 74, 32, -6.0F, 13.0F, -4.5F, 12.0F, 5.0F, 9.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "caftan_18", 24, 32, -7.0F, 18.0F, -5.5F, 14.0F, 6.0F, 11.0F);
    }

    private static void kabyle(PartDefinition root, EquipmentSlot slot) {
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_0", 50, 71, -5.5F, -9.0F, -5.5F, 11.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_1", 74, 71, -5.5F, -9.0F, 4.5F, 11.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_2", 0, 49, -5.5F, -9.0F, -4.5F, 1.0F, 2.0F, 9.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_3", 20, 49, 4.5F, -9.0F, -4.5F, 1.0F, 2.0F, 9.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_4", 120, 71, -5.0F, -10.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_5", 124, 71, -3.0F, -10.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_6", 44, 71, -1.0F, -12.0F, -5.5F, 2.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_7", 0, 80, 2.0F, -10.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_8", 4, 80, 4.0F, -10.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_9", 36, 71, -5.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_10", 40, 71, 4.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_11", 98, 71, -5.0F, -7.0F, -5.4F, 10.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "kabyle_12", 50, 32, -5.0F, -8.0F, 5.3F, 10.0F, 15.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "kabyle_13", 94, 60, -4.0F, 0.0F, -3.4F, 8.0F, 8.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "kabyle_14", 0, 71, -5.5F, 8.0F, -3.5F, 11.0F, 2.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "kabyle_15", 34, 60, -4.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "kabyle_16", 40, 49, -5.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "kabyle_17", 60, 60, -1.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "kabyle_18", 68, 49, -0.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "kabyle_19", 86, 60, -2.5F, 10.0F, -6.2F, 1.0F, 9.0F, 1.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "kabyle_20", 90, 60, -1.0F, 10.0F, -6.2F, 1.0F, 9.0F, 1.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "kabyle_21", 0, 60, -5.0F, 9.0F, -3.5F, 10.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "kabyle_22", 72, 32, -6.0F, 13.0F, -4.5F, 12.0F, 5.0F, 9.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "kabyle_23", 0, 32, -7.0F, 18.0F, -5.5F, 14.0F, 6.0F, 11.0F);
    }

    private static void karakou(PartDefinition root, EquipmentSlot slot) {
        if (slot == EquipmentSlot.HEAD) add(root, "head", "karakou_0", 0, 54, -5.5F, -10.0F, -4.0F, 11.0F, 1.0F, 10.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "karakou_1", 36, 32, -5.5F, -9.0F, 5.2F, 11.0F, 19.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "karakou_2", 0, 32, -6.0F, -9.0F, -2.0F, 1.0F, 14.0F, 8.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "karakou_3", 18, 32, 5.0F, -9.0F, -2.0F, 1.0F, 14.0F, 8.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "karakou_4", 8, 75, -5.0F, -9.0F, -5.5F, 10.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "karakou_5", 0, 75, -5.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "karakou_6", 4, 75, 4.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "karakou_7", 70, 65, -4.0F, 0.0F, -3.4F, 8.0F, 8.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "karakou_8", 0, 65, -4.0F, 0.0F, -3.2F, 8.0F, 9.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "karakou_9", 42, 54, -5.0F, 8.0F, -3.5F, 10.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "karakou_10", 18, 65, -4.5F, 7.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "karakou_11", 44, 65, -1.5F, 7.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "right_leg", "karakou_12", 76, 54, -3.0F, 0.0F, -3.5F, 5.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "right_leg", "karakou_13", 60, 32, -4.0F, 4.0F, -4.0F, 6.0F, 5.0F, 8.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "right_leg", "karakou_14", 88, 65, -2.0F, 9.0F, -3.0F, 4.0F, 2.0F, 6.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "left_leg", "karakou_15", 100, 54, -2.0F, 0.0F, -3.5F, 5.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "left_leg", "karakou_16", 88, 32, -2.0F, 4.0F, -4.0F, 6.0F, 5.0F, 8.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "left_leg", "karakou_17", 108, 65, -2.0F, 9.0F, -3.0F, 4.0F, 2.0F, 6.0F);
    }

    private static void wedding(PartDefinition root, EquipmentSlot slot) {
        if (slot == EquipmentSlot.HEAD) add(root, "head", "wedding_0", 36, 78, -5.5F, -9.0F, -5.5F, 11.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "wedding_1", 60, 78, -3.0F, -10.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "wedding_2", 30, 78, -1.0F, -11.0F, -5.5F, 2.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "wedding_3", 64, 78, 2.0F, -10.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "wedding_4", 76, 55, -5.5F, -10.0F, -2.0F, 11.0F, 1.0F, 8.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "wedding_5", 0, 32, -6.0F, -9.0F, -1.0F, 1.0F, 16.0F, 7.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "wedding_6", 16, 32, 5.0F, -9.0F, -1.0F, 1.0F, 16.0F, 7.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "wedding_7", 32, 32, -6.0F, -9.0F, 5.5F, 12.0F, 21.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "wedding_8", 0, 69, -4.0F, 0.0F, -3.2F, 8.0F, 8.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "wedding_9", 70, 69, -5.0F, 8.0F, -3.5F, 10.0F, 1.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "wedding_10", 18, 69, -4.5F, 8.0F, -3.5F, 6.0F, 2.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "wedding_11", 44, 69, -1.5F, 8.0F, -3.5F, 6.0F, 2.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "wedding_12", 42, 55, -5.0F, 9.0F, -3.5F, 10.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "wedding_13", 0, 55, -6.0F, 13.0F, -4.5F, 12.0F, 5.0F, 9.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "wedding_14", 58, 32, -7.0F, 18.0F, -5.5F, 14.0F, 5.0F, 11.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "wedding_15", 0, 78, -6.0F, 19.0F, 5.5F, 12.0F, 4.0F, 3.0F);
    }

    private static void fergani(PartDefinition root, EquipmentSlot slot) {
        if (slot == EquipmentSlot.HEAD) add(root, "head", "fergani_0", 92, 32, -4.0F, -14.0F, -4.0F, 9.0F, 4.0F, 9.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "fergani_1", 0, 49, -5.5F, -10.0F, -5.5F, 11.0F, 2.0F, 11.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "fergani_2", 44, 73, -5.0F, -9.0F, -5.7F, 10.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "fergani_3", 36, 73, -5.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "fergani_4", 40, 73, 4.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "fergani_5", 44, 49, -5.0F, -8.0F, 5.3F, 10.0F, 12.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "fergani_6", 34, 62, -4.0F, 0.0F, -3.2F, 8.0F, 9.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "fergani_7", 104, 62, -4.0F, 0.0F, -3.4F, 8.0F, 8.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "fergani_8", 0, 73, -5.5F, 8.0F, -3.5F, 11.0F, 2.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "fergani_9", 52, 62, -4.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "fergani_10", 66, 49, -5.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "fergani_11", 78, 62, -1.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "fergani_12", 94, 49, -0.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "fergani_13", 0, 62, -5.0F, 9.0F, -3.5F, 10.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "fergani_14", 50, 32, -6.0F, 13.0F, -4.5F, 12.0F, 5.0F, 9.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "fergani_15", 0, 32, -7.0F, 18.0F, -5.5F, 14.0F, 6.0F, 11.0F);
    }

    private static void chaoui(PartDefinition root, EquipmentSlot slot) {
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_0", 44, 81, -5.5F, -10.0F, -5.5F, 11.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_1", 68, 81, -5.5F, -10.0F, 4.5F, 11.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_2", 0, 69, -5.5F, -10.0F, -4.5F, 1.0F, 3.0F, 9.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_3", 20, 69, 4.5F, -10.0F, -4.5F, 1.0F, 3.0F, 9.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_4", 30, 90, -5.0F, -11.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_5", 34, 90, -3.0F, -11.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_6", 92, 81, -1.0F, -13.0F, -5.5F, 2.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_7", 38, 90, 2.0F, -11.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_8", 42, 90, 4.0F, -11.0F, -5.5F, 1.0F, 1.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_9", 36, 81, -5.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_10", 40, 81, 4.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_11", 8, 90, -5.0F, -7.0F, -5.4F, 10.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_12", 98, 81, -5.0F, -9.0F, -5.7F, 10.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "chaoui_13", 50, 52, -5.5F, -8.0F, 5.3F, 11.0F, 14.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "chaoui_14", 0, 32, -7.0F, 0.0F, 3.2F, 14.0F, 19.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "chaoui_15", 120, 81, -5.0F, 1.0F, -3.6F, 3.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "chaoui_16", 0, 90, 2.0F, 1.0F, -3.6F, 3.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "chaoui_17", 82, 69, -4.0F, 0.0F, -3.4F, 8.0F, 8.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "chaoui_18", 0, 81, -5.5F, 8.0F, -3.5F, 11.0F, 2.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "chaoui_19", 30, 32, -5.0F, -3.5F, -3.8F, 6.0F, 9.0F, 8.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "chaoui_20", 58, 32, -1.0F, -3.5F, -3.8F, 6.0F, 9.0F, 8.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "chaoui_21", 74, 69, -2.0F, 10.0F, -6.2F, 1.0F, 9.0F, 1.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "chaoui_22", 78, 69, 1.0F, 10.0F, -6.2F, 1.0F, 9.0F, 1.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "chaoui_23", 40, 69, -5.0F, 9.0F, -3.5F, 10.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "chaoui_24", 74, 52, -6.0F, 13.0F, -4.5F, 12.0F, 5.0F, 9.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "chaoui_25", 0, 52, -7.0F, 18.0F, -5.5F, 14.0F, 6.0F, 11.0F);
    }

    private static void naili(PartDefinition root, EquipmentSlot slot) {
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_0", 0, 55, -5.5F, -12.0F, -5.5F, 11.0F, 4.0F, 11.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_1", 78, 94, -1.0F, -11.0F, -6.2F, 2.0F, 2.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_2", 86, 83, -0.5F, -20.0F, -5.0F, 2.0F, 8.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_3", 36, 94, -3.0F, -17.0F, -5.0F, 2.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_4", 42, 94, 2.0F, -17.0F, -5.0F, 2.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_5", 56, 94, -5.0F, -9.0F, -5.7F, 10.0F, 3.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_6", 48, 94, -5.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_7", 52, 94, 4.8F, -7.0F, -5.0F, 1.0F, 5.0F, 1.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_8", 0, 32, -6.0F, -9.0F, -1.0F, 1.0F, 16.0F, 7.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_9", 16, 32, 5.0F, -9.0F, -1.0F, 1.0F, 16.0F, 7.0F);
        if (slot == EquipmentSlot.HEAD) add(root, "head", "naili_10", 32, 32, -6.0F, -9.0F, 5.5F, 12.0F, 19.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "naili_11", 92, 83, -4.0F, 0.0F, -3.2F, 8.0F, 8.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "naili_12", 110, 83, -4.0F, 0.0F, -3.4F, 8.0F, 8.0F, 1.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "body", "naili_13", 0, 94, -5.5F, 8.0F, -3.5F, 11.0F, 2.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "naili_14", 34, 83, -4.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "right_arm", "naili_15", 42, 70, -5.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "naili_16", 60, 83, -1.5F, 4.0F, -3.5F, 6.0F, 3.0F, 7.0F);
        if (slot == EquipmentSlot.CHEST) add(root, "left_arm", "naili_17", 70, 70, -0.5F, 7.0F, -4.0F, 6.0F, 3.0F, 8.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "naili_18", 0, 83, -5.0F, 9.0F, -3.5F, 10.0F, 4.0F, 7.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "naili_19", 0, 70, -6.0F, 13.0F, -4.5F, 12.0F, 4.0F, 9.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "naili_20", 44, 55, -7.0F, 17.0F, -5.5F, 14.0F, 3.0F, 11.0F);
        if (slot == EquipmentSlot.LEGS) add(root, "body", "naili_21", 58, 32, -8.0F, 20.0F, -6.5F, 16.0F, 3.0F, 13.0F);
    }
}
