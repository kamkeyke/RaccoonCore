
package net.kamkeyke.raccooncore.datagen;

import net.kamkeyke.example.datagen.ExampleDataGenerators;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * To see an example of usage head to {@link ExampleDataGenerators}.
 *
 * @since 1.0.0
 */
public class RaccoonData {
    private final GatherDataEvent event;
    private final DataGenerator generator;
    private final PackOutput output;
    private final ExistingFileHelper helper;
    private final CompletableFuture<HolderLookup.Provider> originalLookup;
    private CompletableFuture<HolderLookup.Provider> lookup;

    private boolean hasDatapackProvider = false;

    public RaccoonData(GatherDataEvent event) {
        this.event = event;
        this.generator = event.getGenerator();
        this.output = generator.getPackOutput();
        this.helper = event.getExistingFileHelper();
        this.originalLookup = event.getLookupProvider();
        this.lookup = originalLookup;
    }

    public PackOutput output() {
        return output;
    }

    public ExistingFileHelper helper() {
        return helper;
    }

    /**
     * Returns the original lookup provider supplied by Minecraft.
     *
     * @since 2.7.0
     */
    public CompletableFuture<HolderLookup.Provider> originalLookup() {
        return originalLookup;
    }

    /**
     * Returns the current lookup provider.
     * If a DatapackBuiltinEntriesProvider was registered,
     * its generated registry entries will also be available.
     */
    public CompletableFuture<HolderLookup.Provider> lookup() {
        return lookup;
    }

    /**
     * Registers a DatapackBuiltinEntriesProvider and updates
     * the lookup provider to include its generated registry entries.
     * <p>
     * Only one DatapackBuiltinEntriesProvider should be registered
     * through this method. Add all required registries to the same builder.
     *
     * @since 2.7.0
     */
    public DatapackBuiltinEntriesProvider datapack(RegistrySetBuilder builder, Set<String> modIds) {
        if (hasDatapackProvider)
            throw new IllegalStateException("A DatapackBuiltinEntriesProvider has already been registered!");

        DatapackBuiltinEntriesProvider provider = new DatapackBuiltinEntriesProvider(output, originalLookup, builder, modIds);

        server(provider);

        lookup = provider.getRegistryProvider();
        hasDatapackProvider = true;

        return provider;
    }

    @SuppressWarnings("UnusedReturnValue")
    public <T extends DataProvider> T server(T provider) {
        generator.addProvider(event.includeServer(), provider);
        return provider;
    }

    @SuppressWarnings("UnusedReturnValue")
    public <T extends DataProvider> T client(T provider) {
        generator.addProvider(event.includeClient(), provider);
        return provider;
    }
}
