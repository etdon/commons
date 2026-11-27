package com.etdon.commons.serialization.primitive;

import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.Serializer;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public final class ByteSerializer implements Serializer<Byte, PrimitiveSerializationContext<Byte>> {

    @Override
    public byte[] serialize(final Byte input, final PrimitiveSerializationContext<Byte> context) {

        if (context.getStrategy() != null) {
            return context.getStrategy().serialize(input, context);
        } else {
            return new byte[]{input};
        }

    }

    @Override
    public boolean isValid(final Object input) {

        return input instanceof Byte;

    }

    @Override
    public boolean isValid(final SerializationContext<?, ?> context) {

        return context instanceof PrimitiveSerializationContext;

    }

    private static class ByteSerializerSingleton {

        private static final ByteSerializer INSTANCE = new ByteSerializer();

    }

    private ByteSerializer() {

    }

    public static ByteSerializer getInstance() {

        return ByteSerializerSingleton.INSTANCE;

    }

}
