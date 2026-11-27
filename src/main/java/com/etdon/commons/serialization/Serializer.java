package com.etdon.commons.serialization;

import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public interface Serializer<T, K extends SerializationContext<T, ?>> {

    byte[] serialize(final T input, final K context);

    boolean isValid(final Object input);

    boolean isValid(final SerializationContext<?, ?> context);

}
