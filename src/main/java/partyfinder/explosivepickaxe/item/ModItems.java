package partyfinder.explosivepickaxe.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import partyfinder.explosivepickaxe.ExplosivePickaxe;

public final class ModItems {
    private static final Identifier EXPLOSIVE_PICKAXE_ID = Identifier.fromNamespaceAndPath(ExplosivePickaxe.MOD_ID, "explosive_pickaxe");
    public static final ResourceKey<Item> EXPLOSIVE_PICKAXE_KEY = ResourceKey.create(Registries.ITEM, EXPLOSIVE_PICKAXE_ID);
    public static final Item EXPLOSIVE_PICKAXE = Registry.register(BuiltInRegistries.ITEM, EXPLOSIVE_PICKAXE_ID,
            new Item(new Item.Properties().setId(EXPLOSIVE_PICKAXE_KEY).pickaxe(ToolMaterial.NETHERITE, 1, -2.8f)));

    private ModItems() {
    }

    public static void registerModItems() {
        ExplosivePickaxe.LOGGER.info("Registering Mod Items for " + ExplosivePickaxe.MOD_ID);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> output.accept(EXPLOSIVE_PICKAXE));
    }
}