package com.etdon.commons.serialization.primitive;

import com.etdon.commons.io.ByteBuffer;
import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.Serializer;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public final class FloatSerializer implements Serializer<Float, PrimitiveSerializationContext<Float>> {

    @Override
    public byte[] serialize(final Float input, final PrimitiveSerializationContext<Float> context) {

        if (context.getStrategy() != null) {
            return context.getStrategy().serialize(input, context);
        } else {
            final ByteBuffer byteBuffer = ByteBuffer.size(Float.BYTES);
            byteBuffer.setByteOrder(context.getByteOrder());
            byteBuffer.put(input);
            return byteBuffer.get();
        }

    }

    @Override
    public boolean isValid(final Object input) {

        return input instanceof Float;

    }

    @Override
    public boolean isValid(final SerializationContext<?, ?> context) {

        return context instanceof PrimitiveSerializationContext;

    }

    private static class FloatSerializerSingleton {

        private static final FloatSerializer INSTANCE = new FloatSerializer();

    }

    private FloatSerializer() {

    }

    public static FloatSerializer getInstance() {

        return FloatSerializerSingleton.INSTANCE;

    }

}
