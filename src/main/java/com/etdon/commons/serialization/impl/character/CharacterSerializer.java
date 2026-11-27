package com.etdon.commons.serialization.impl.character;

import com.etdon.commons.serialization.SerializationContext;
import com.etdon.commons.serialization.Serializer;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public final class CharacterSerializer implements Serializer<Character, CharacterSerializationContext> {

    @Override
    public byte[] serialize(final Character input, final CharacterSerializationContext context) {

        if (context.getStrategy() != null) {
            return context.getStrategy().serialize(input, context);
        } else {
            return String.valueOf(input).getBytes(context.getCharset());
        }

    }

    @Override
    public boolean isValid(final Object input) {

        return input instanceof String;

    }

    @Override
    public boolean isValid(final SerializationContext<?, ?> context) {

        return context instanceof CharacterSerializationContext;

    }

    private static class CharacterSerializerSingleton {

        private static final CharacterSerializer INSTANCE = new CharacterSerializer();

    }

    private CharacterSerializer() {

    }

    public static CharacterSerializer getInstance() {

        return CharacterSerializerSingleton.INSTANCE;

    }

}
