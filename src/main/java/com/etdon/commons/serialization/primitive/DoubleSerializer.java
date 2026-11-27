package com.etdon.commons.serialization.primitive;

import com.etdon.commons.io.ByteBuffer;
import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.Serializer;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public final class DoubleSerializer implements Serializer<Double, PrimitiveSerializationContext<Double>> {

    @Override
    public byte[] serialize(final Double input, final PrimitiveSerializationContext<Double> context) {

        if (context.getStrategy() != null) {
            return context.getStrategy().serialize(input, context);
        } else {
            final ByteBuffer byteBuffer = ByteBuffer.size(Double.BYTES);
            byteBuffer.setByteOrder(context.getByteOrder());
            byteBuffer.put(input);
            return byteBuffer.get();
        }

    }

    @Override
    public boolean isValid(final Object input) {

        return input instanceof Double;

    }

    @Override
    public boolean isValid(final SerializationContext<?, ?> context) {

        return context instanceof PrimitiveSerializationContext;

    }

    private static class DoubleSerializerSingleton {

        private static final DoubleSerializer INSTANCE = new DoubleSerializer();

    }

    private DoubleSerializer() {

    }

    public static DoubleSerializer getInstance() {

        return DoubleSerializerSingleton.INSTANCE;

    }

}
