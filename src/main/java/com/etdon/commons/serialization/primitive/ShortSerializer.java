package com.etdon.commons.serialization.primitive;

import com.etdon.commons.io.ByteBuffer;
import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.Serializer;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public final class ShortSerializer implements Serializer<Short, PrimitiveSerializationContext<Short>> {

    @Override
    public byte[] serialize(final Short input, final PrimitiveSerializationContext<Short> context) {

        if (context.getStrategy() != null) {
            return context.getStrategy().serialize(input, context);
        } else {
            final ByteBuffer byteBuffer = ByteBuffer.size(Short.BYTES);
            byteBuffer.setByteOrder(context.getByteOrder());
            byteBuffer.put(input);
            return byteBuffer.get();
        }

    }

    @Override
    public boolean isValid(final Object input) {

        return input instanceof Short;

    }

    @Override
    public boolean isValid(final SerializationContext<?, ?> context) {

        return context instanceof PrimitiveSerializationContext;

    }

    private static class ShortSerializerSingleton {

        private static final ShortSerializer INSTANCE = new ShortSerializer();

    }

    private ShortSerializer() {

    }

    public static ShortSerializer getInstance() {

        return ShortSerializerSingleton.INSTANCE;

    }

}
