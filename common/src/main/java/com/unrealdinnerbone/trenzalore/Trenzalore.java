package com.unrealdinnerbone.trenzalore;

import com.unrealdinnerbone.trenzalore.api.platform.Services;
import com.unrealdinnerbone.trenzalore.api.platform.services.IRegistry;
import com.unrealdinnerbone.trenzalore.api.registry.RegistryObjects;
import com.unrealdinnerbone.trenzalore.lib.IDUtils;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.ServiceLoader;

public class Trenzalore {
    public static final String MOD_ID = "trenzalore";

    public static void init() {
        ServiceLoader.load(IRegistry.class).stream()
                .map(ServiceLoader.Provider::get)
                .filter(iRegistry -> !iRegistry.isClientOnly() || Services.PLATFORM.isClientSide())
                .forEach(iRegistry -> {
                    List<RegistryObjects<?>> registryObjects = iRegistry.getRegistryObjects();
                    registryObjects.forEach(registryObject -> Services.PLATFORM.registryRegistryObjects(iRegistry.getModID(), registryObject));
                    iRegistry.afterRegistered(Services.PLATFORM);
                });
    }

    public static Identifier id(String value) {
        return IDUtils.id(MOD_ID, value);
    }



}