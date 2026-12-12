package com.unrealdinnerbone.trenzalore.api.platform.services;

import com.unrealdinnerbone.trenzalore.api.attachment.AttachmentBuilder;
import com.unrealdinnerbone.trenzalore.api.attachment.AttachmentReference;
import com.unrealdinnerbone.trenzalore.api.registry.RegistryObjects;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.ApiStatus;

import java.nio.file.Path;
import java.util.function.Consumer;

public interface IPlatformHelper extends ICreativeTabRegister {

    String getPlatform();

    Path getConfigPath();

    boolean isModLoaded(String modId);

    <T> AttachmentReference<T> registerAttachment(Identifier identifier, Consumer<AttachmentBuilder<T>> consumerr);

    @ApiStatus.Internal
    <T> void registryRegistryObjects(String modId, RegistryObjects<T> registryObjects);

    boolean isClientSide();

}