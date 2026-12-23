package dz.algerianwedding;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import java.util.EnumMap;

@Mod(AlgerianWeddingClothes.MODID)
public class AlgerianWeddingClothes {
    public static final String MODID = "algerianweddingclothes";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    static {
        TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + MODID))
            .icon(() -> new ItemStack(ForgeRegistries.ITEMS.getValue(new ResourceLocation(MODID, "chedda_helmet"))))
            .displayItems((params, output) -> ITEMS.getEntries().forEach(item -> output.accept(item.get())))
            .build());
    }

    private static ArmorMaterial material(String textureName) {
        return new ArmorMaterial() {
            private final EnumMap<EquipmentSlot, Integer> defense = new EnumMap<>(EquipmentSlot.class);
            {
                defense.put(EquipmentSlot.FEET, 1);
                defense.put(EquipmentSlot.LEGS, 2);
                defense.put(EquipmentSlot.CHEST, 3);
                defense.put(EquipmentSlot.HEAD, 1);
            }
            public int getDurabilityForType(ArmorItem.Type type) { return 180; }
            public int getDefenseForType(ArmorItem.Type type) { return defense.getOrDefault(type.getSlot(), 0); }
            public int getEnchantmentValue() { return 12; }
            public SoundEvent getEquipSound() { return net.minecraft.sounds.SoundEvents.ARMOR_EQUIP_LEATHER; }
            public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
            public String getName() { return MODID + ":" + textureName; }
            public float getToughness() { return 0.0F; }
            public float getKnockbackResistance() { return 0.0F; }
        };
    }

    private static RegistryObject<Item> piece(String id, ArmorItem.Type type, ArmorMaterial material) {
        String outfit = id.substring(0, id.indexOf('_'));
        boolean is3d = !outfit.equals("burnous");
        return ITEMS.register(id, () -> is3d
            ? new OutfitItem(outfit, material, type, new Item.Properties().stacksTo(1))
            : new ArmorItem(material, type, new Item.Properties().stacksTo(1)));
    }

    private static void set(String id) {
        ArmorMaterial outfitMaterial = material(id);
        piece(id + "_helmet", ArmorItem.Type.HELMET, outfitMaterial);
        piece(id + "_chestplate", ArmorItem.Type.CHESTPLATE, outfitMaterial);
        piece(id + "_leggings", ArmorItem.Type.LEGGINGS, outfitMaterial);
        piece(id + "_boots", ArmorItem.Type.BOOTS, outfitMaterial);
    }

    public AlgerianWeddingClothes() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        set("chedda");
        set("karakou");
        set("caftan");
        set("kabyle");
        set("wedding");
        set("burnous");
        set("fergani");
        set("chaoui");
        set("naili");
        TABS.register(bus);
    }
}
