package com.etdon.commons.serialization.impl.string;

import com.etdon.commons.builder.FluentBuilder;
import com.etdon.commons.conditional.Preconditions;
import com.etdon.commons.serialization.SerializationStrategy;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public final class XorStringSerializationStrategy implements SerializationStrategy<String, StringSerializationContext> {

    private final byte key;

    private XorStringSerializationStrategy(final byte key) {

        this.key = key;

    }

    private XorStringSerializationStrategy(final Builder builder) {

        this.key = builder.key;

    }

    @Override
    public byte[] serialize(final String input, final StringSerializationContext context) {

        final byte[] inputBytes = input.getBytes(context.getCharset());
        final byte[] output = new byte[inputBytes.length];
        for (int i = 0; i < inputBytes.length; i++)
            output[i] = (byte) (inputBytes[i] ^ this.key);

        return output;

    }

    public byte getKey() {

        return this.key;

    }

    public static XorStringSerializationStrategy ofKey(final Number key) {

        Preconditions.checkNotNull(key);
        return new XorStringSerializationStrategy(key.byteValue());

    }

    public static Builder builder() {

        return new Builder();

    }

    @NotNullByDefault
    public static final class Builder implements FluentBuilder<XorStringSerializationStrategy> {

        private Byte key;

        private Builder() {

        }

        public Builder key(final byte key) {

            this.key = key;
            return this;

        }

        public Builder key(final Number key) {

            Preconditions.checkNotNull(key);
            this.key = key.byteValue();
            return this;

        }

        @Override
        public XorStringSerializationStrategy build() {

            Preconditions.checkNotNull(this.key);
            return new XorStringSerializationStrategy(this);

        }

    }

}
