package partyfinder.explosivepickaxe.client;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import partyfinder.explosivepickaxe.client.datagen.ModItemTagsProvider;
import partyfinder.explosivepickaxe.client.datagen.ModModelProvider;

public class ExplosivePickaxeDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModItemTagsProvider::new);
	}
}
