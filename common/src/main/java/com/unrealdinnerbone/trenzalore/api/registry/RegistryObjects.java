package com.unrealdinnerbone.trenzalore.api.registry;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.util.Either;
import com.unrealdinnerbone.trenzalore.lib.IDUtils;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import org.jetbrains.annotations.ApiStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class RegistryObjects<T> {

    protected final String modID;
    protected final List<RegistryEntry<T>> objects;
    protected final Either<Registry<T>, ResourceKey<Registry<T>>> registry;

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "27.0.0")
    public RegistryObjects(String modID, Registry<T> registry) {
        this.modID = modID;
        this.registry = Either.left(registry);
        this.objects = new ArrayList<>();
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "27.0.0")
    public RegistryObjects(String modID, ResourceKey<Registry<T>> registryKey) {
        this.modID = modID;
        this.registry = Either.right(registryKey);
        this.objects = new ArrayList<>();
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "27.0.0")
    public static <T> RegistryObjects<T> of(String modID, ResourceKey<Registry<T>> registryKey) {
        return new RegistryObjects<>(modID, registryKey);
    }

    public <O extends T> TypedRegistryEntry<T, O> register(ResourceKey<T> resourceKey, Supplier<O> object) {
        return register(resourceKey.identifier(), object);
    }

    public <O extends T> TypedRegistryEntry<T, O> register(Identifier id, Supplier<O> object) {
        if (!id.getNamespace().equals(modID)) {
            throw new IllegalStateException("Identifier must be the same as the mod's registry object");
        }
        return register(id.getPath(), object);
    }

    public <O extends T> TypedRegistryEntry<T, O> register(String name, Supplier<O> object) {
        Identifier rl = IDUtils.id(modID, name);
        ResourceKey<T> key = ResourceKey.create(getResourceKey(), rl);
        TypedRegistryEntry<T, O> entry = new TypedRegistryEntry<>(key, Suppliers.memoize(object::get));
        objects.add(entry);
        return entry;
    }

    public <O extends T> TypedRegistryEntry<T, O> registerWithId(String name, Function<ResourceKey<T>, O> object) {
        Identifier rl = IDUtils.id(modID, name);
        ResourceKey<T> key = ResourceKey.create(getResourceKey(), rl);
        Supplier<O> memoize = Suppliers.memoize(() -> object.apply(key));
        TypedRegistryEntry<T, O> entry = new TypedRegistryEntry<>(key, memoize);
        objects.add(entry);
        return entry;
    }

    public List<RegistryEntry<T>> objects() {
        return objects;
    }

    public Either<Registry<T>, ResourceKey<Registry<T>>> getRegistry() {
        return registry;
    }

    public Registry<T> registry() {
        return registry
                .map(Function.identity(), registryResourceKey -> (Registry<T>) BuiltInRegistries.REGISTRY.get(registryResourceKey.identifier()).orElseThrow().value());
    }

    public ResourceKey<Registry<T>> getResourceKey() {
        return registry.map(registry -> (ResourceKey<Registry<T>>) registry.key(), Function.identity());
    }
}
