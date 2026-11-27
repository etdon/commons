package com.etdon.commons.serialization.impl.string;

import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.Serializer;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public final class StringSerializer implements Serializer<String, StringSerializationContext> {

    @Override
    public byte[] serialize(final String input, final StringSerializationContext context) {

        if (context.getStrategy() != null) {
            return context.getStrategy().serialize(input, context);
        } else {
            return input.getBytes(context.getCharset());
        }

    }

    @Override
    public boolean isValid(final Object input) {

        return input instanceof String;

    }

    @Override
    public boolean isValid(final SerializationContext<?, ?> context) {

        return context instanceof StringSerializationContext;

    }

    private static class StringSerializerSingleton {

        private static final StringSerializer INSTANCE = new StringSerializer();

    }

    private StringSerializer() {

    }

    public static StringSerializer getInstance() {

        return StringSerializerSingleton.INSTANCE;

    }

}
