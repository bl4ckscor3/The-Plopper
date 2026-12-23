package bl4ckscor3.mod.theplopper;

import java.util.Optional;
import java.util.function.Supplier;

import bl4ckscor3.mod.theplopper.lib.ClientPlatform;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public class FabricClientEntrypoint implements ClientModInitializer, ClientPlatform {
	@Override
	public void onInitializeClient() {
		ThePlopperClient.initialize(this);
		ConfigScreenFactoryRegistry.INSTANCE.register(ThePlopper.MODID, ConfigurationScreen::new);
	}

	@Override
	@SuppressWarnings({"rawtypes", "unchecked"})
	public <R> void register(ResourceKey<? extends Registry<R>> registryKey, Supplier<? extends R> entry, String path) {
		Optional<Holder.Reference<R>> registry = BuiltInClientRegistries.REGISTRY.get((ResourceKey) registryKey);

		if (registry.isEmpty()) {
			throw new IllegalArgumentException("Couldn't find registry " + registryKey);
		}

		Registry.register((Registry<R>) registry.get().value(), ThePlopper.id(path), entry.get());
	}
}
