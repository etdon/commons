package com.etdon.commons.serialization.impl.character;

import com.etdon.commons.builder.FluentBuilder;
import com.etdon.commons.conditional.Conditional;
import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.SerializationStrategy;
import org.jetbrains.annotations.NotNullByDefault;

import java.nio.charset.Charset;

public final class CharacterSerializationContext extends SerializationContext<Character, CharacterSerializationContext> {

    private Charset charset;

    private CharacterSerializationContext() {

        super(null);

    }

    private CharacterSerializationContext(final Builder builder) {

        super(builder.strategy);
        Conditional.executeIfNotNull(builder.charset, () -> this.charset = builder.charset);

    }

    public Charset getCharset() {

        return this.charset;

    }

    public static CharacterSerializationContext empty() {

        return new CharacterSerializationContext();

    }

    public static Builder builder() {

        return new Builder();

    }

    @NotNullByDefault
    public static class Builder implements FluentBuilder<CharacterSerializationContext> {

        private SerializationStrategy<Character, CharacterSerializationContext> strategy;
        private Charset charset = Charset.defaultCharset();

        private Builder() {

        }

        public Builder strategy(final SerializationStrategy<Character, CharacterSerializationContext> strategy) {

            this.strategy = strategy;
            return this;

        }

        public Builder charset(final Charset charset) {

            this.charset = charset;
            return this;

        }

        @Override
        public CharacterSerializationContext build() {

            return new CharacterSerializationContext(this);

        }

    }

}
