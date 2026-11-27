package com.etdon.commons.serialization.primitive;

import com.etdon.commons.io.ByteBuffer;
import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.Serializer;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public final class IntegerSerializer implements Serializer<Integer, PrimitiveSerializationContext<Integer>> {

    @Override
    public byte[] serialize(final Integer input, final PrimitiveSerializationContext<Integer> context) {

        if (context.getStrategy() != null) {
            return context.getStrategy().serialize(input, context);
        } else {
            final ByteBuffer byteBuffer = ByteBuffer.size(Integer.BYTES);
            byteBuffer.setByteOrder(context.getByteOrder());
            byteBuffer.put(input);
            return byteBuffer.get();
        }

    }

    @Override
    public boolean isValid(final Object input) {

        return input instanceof Integer;

    }

    @Override
    public boolean isValid(final SerializationContext<?, ?> context) {

        return context instanceof PrimitiveSerializationContext;

    }

    private static class IntegerSerializerSingleton {

        private static final IntegerSerializer INSTANCE = new IntegerSerializer();

    }

    private IntegerSerializer() {

    }

    public static IntegerSerializer getInstance() {

        return IntegerSerializerSingleton.INSTANCE;

    }

}
