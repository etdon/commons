package com.etdon.commons.serialization;

import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public interface SerializationStrategy<T, K extends SerializationContext<T, ?>> {

    byte[] serialize(final T input, final K context);

}
