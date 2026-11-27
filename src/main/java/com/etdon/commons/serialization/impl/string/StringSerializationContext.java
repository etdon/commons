package com.etdon.commons.serialization.impl.string;

import com.etdon.commons.builder.FluentBuilder;
import com.etdon.commons.conditional.Conditional;
import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.SerializationStrategy;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.Charset;

public final class StringSerializationContext extends SerializationContext<String, StringSerializationContext> {

    private Charset charset;

    private StringSerializationContext() {

        super(null);

    }

    private StringSerializationContext(final Builder builder) {

        super(builder.strategy);
        Conditional.executeIfNotNull(builder.charset, () -> this.charset = builder.charset);

    }

    public Charset getCharset() {

        return this.charset;

    }

    public static StringSerializationContext empty() {

        return new StringSerializationContext();

    }

    public static Builder builder() {

        return new Builder();

    }

    @NotNullByDefault
    public static class Builder implements FluentBuilder<StringSerializationContext> {

        @Nullable
        private SerializationStrategy<String, StringSerializationContext> strategy;
        private Charset charset = Charset.defaultCharset();

        private Builder() {

        }

        public Builder strategy(final SerializationStrategy<String, StringSerializationContext> strategy) {

            this.strategy = strategy;
            return this;

        }

        public Builder charset(final Charset charset) {

            this.charset = charset;
            return this;

        }

        @Override
        public StringSerializationContext build() {

            return new StringSerializationContext(this);

        }

    }

}
