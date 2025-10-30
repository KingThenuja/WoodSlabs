package net.trh.woodslabs;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.trh.datagen.LTdataGen;
import net.trh.datagen.MdataGen;
import net.trh.datagen.TdataGen;
import net.trh.datagen.RdataGen;
import net.trh.datagen.LangdataGen;

public class WoodSlabsDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(LTdataGen::new);
		pack.addProvider(MdataGen::new);
		pack.addProvider(TdataGen::new);
		pack.addProvider(RdataGen::new);
		pack.addProvider(LangdataGen::new);
	}
}
