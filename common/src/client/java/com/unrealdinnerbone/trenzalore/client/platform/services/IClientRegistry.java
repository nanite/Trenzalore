package com.unrealdinnerbone.trenzalore.client.platform.services;

import com.unrealdinnerbone.trenzalore.api.platform.services.IRegistry;

public interface IClientRegistry extends IRegistry {

    @Override
    default boolean isClientOnly() {
        return true;
    }
}
