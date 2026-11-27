package com.etdon.commons.serialization.primitive;

import com.etdon.commons.io.ByteBuffer;
import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.Serializer;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public final class LongSerializer implements Serializer<Long, PrimitiveSerializationContext<Long>> {

    @Override
    public byte[] serialize(final Long input, final PrimitiveSerializationContext<Long> context) {

        if (context.getStrategy() != null) {
            return context.getStrategy().serialize(input, context);
        } else {
            final ByteBuffer byteBuffer = ByteBuffer.size(Long.BYTES);
            byteBuffer.setByteOrder(context.getByteOrder());
            byteBuffer.put(input);
            return byteBuffer.get();
        }

    }

    @Override
    public boolean isValid(final Object input) {

        return input instanceof Long;

    }

    @Override
    public boolean isValid(final SerializationContext<?, ?> context) {

        return context instanceof PrimitiveSerializationContext;

    }

    private static class LongSerializerSingleton {

        private static final LongSerializer INSTANCE = new LongSerializer();

    }

    private LongSerializer() {

    }

    public static LongSerializer getInstance() {

        return LongSerializerSingleton.INSTANCE;

    }

}
