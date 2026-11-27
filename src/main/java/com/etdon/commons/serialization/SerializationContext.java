package com.etdon.commons.serialization;

import com.etdon.commons.conditional.Preconditions;
import com.etdon.commons.io.ByteOrder;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;

@NotNullByDefault
public abstract class SerializationContext<T, K extends SerializationContext<T, ?>> {

    @Nullable
    private final SerializationStrategy<T, K> strategy;
    private final ByteOrder byteOrder;

    protected SerializationContext(@Nullable final SerializationStrategy<T, K> strategy) {

        this.strategy = strategy;
        this.byteOrder = ByteOrder.LITTLE_ENDIAN;

    }

    protected SerializationContext(@Nullable final SerializationStrategy<T, K> strategy,
                                   final ByteOrder byteOrder) {

        Preconditions.checkNotNull(byteOrder);
        this.strategy = strategy;
        this.byteOrder = byteOrder;

    }

    @Nullable
    public SerializationStrategy<T, K> getStrategy() {

        return this.strategy;

    }

    public ByteOrder getByteOrder() {

        return this.byteOrder;

    }

}
