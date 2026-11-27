package com.etdon.commons.serialization.primitive;

import com.etdon.commons.builder.FluentBuilder;
import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.SerializationStrategy;
import org.jetbrains.annotations.NotNullByDefault;

public final class PrimitiveSerializationContext<T> extends SerializationContext<T, PrimitiveSerializationContext<T>> {

    private PrimitiveSerializationContext() {

        super(null);

    }

    private PrimitiveSerializationContext(final Builder<T> builder) {

        super(builder.strategy);

    }

    public static <T> PrimitiveSerializationContext<T> empty() {

        return new PrimitiveSerializationContext<>();

    }

    public static <T> Builder<T> builder() {

        return new Builder();

    }

    @NotNullByDefault
    public static final class Builder<T> implements FluentBuilder<PrimitiveSerializationContext<T>> {

        private SerializationStrategy<T, PrimitiveSerializationContext<T>> strategy;

        private Builder() {

        }

        public Builder<T> strategy(final SerializationStrategy<T, PrimitiveSerializationContext<T>> strategy) {

            this.strategy = strategy;
            return this;

        }

        @Override
        public PrimitiveSerializationContext<T> build() {

            return new PrimitiveSerializationContext<>(this);

        }

    }

}
