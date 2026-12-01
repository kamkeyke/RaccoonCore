package net.kamkeyke.raccooncore.registry;

import net.kamkeyke.raccooncore.RaccoonCore;
import net.kamkeyke.raccooncore.command.argumenttype.PlayerListArgument;
import net.minecraft.commands.synchronization.ArgumentTypeInfo;
import net.minecraft.commands.synchronization.ArgumentTypeInfos;
import net.minecraft.commands.synchronization.SingletonArgumentInfo;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class ModArgumentTypes {
    public static final DeferredRegister<ArgumentTypeInfo<?, ?>> ARGUMENT_TYPES =
            DeferredRegister.create(ForgeRegistries.COMMAND_ARGUMENT_TYPES, RaccoonCore.MODID);

    public static final RegistryObject<ArgumentTypeInfo<?, ?>> PLAYERLIST_ARGUMENT_TYPE =
            ARGUMENT_TYPES.register("playerlist",
                    () -> ArgumentTypeInfos.registerByClass(PlayerListArgument.class, SingletonArgumentInfo.contextFree(PlayerListArgument::new)));

    public static void register(IEventBus eventBus) {
        ARGUMENT_TYPES.register(eventBus);
    }
}
