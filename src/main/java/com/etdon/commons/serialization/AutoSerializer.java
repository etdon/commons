package com.etdon.commons.serialization;

import com.etdon.commons.serialization.impl.character.CharacterSerializer;
import com.etdon.commons.serialization.impl.string.StringSerializer;
import com.etdon.commons.serialization.primitive.*;
import com.etdon.commons.tuple.Pair;
import com.etdon.commons.util.Exceptional;
import com.etdon.commons.util.Maps;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.Map;

/**
 * Utility class that provides serialization methods that automatically select a matching serializer implementation
 * based on the input type, if one is registered. By default, all primitive types and {@link String} have a matching
 * serializer registered.
 */
@SuppressWarnings({"unchecked", "rawtypes"})
@NotNullByDefault
public final class AutoSerializer {

    private static final Map<Class<?>, Serializer> REGISTRY = Maps.of(
            Pair.of(Byte.class, ByteSerializer.getInstance()),
            Pair.of(Character.class, CharacterSerializer.getInstance()),
            Pair.of(Short.class, ShortSerializer.getInstance()),
            Pair.of(Integer.class, IntegerSerializer.getInstance()),
            Pair.of(Float.class, FloatSerializer.getInstance()),
            Pair.of(Long.class, LongSerializer.getInstance()),
            Pair.of(Double.class, DoubleSerializer.getInstance()),
            Pair.of(String.class, StringSerializer.getInstance())
    );

    /**
     * Serializes the provided input if a processor is registered for its type. If no special context is required for
     * the serialization process and if the input type is a primitive consider using {@link PrimitiveSerializationContext#empty()}.
     *
     * @param input the input
     * @param context the context
     * @return the serialized data
     * @throws RuntimeException if no implementation mapping is found for the input type
     * @throws IllegalArgumentException if the input or context is invalid
     */
    public static byte[] serialize(final Object input, final SerializationContext context) {

        final Serializer serializer = REGISTRY.get(input.getClass());
        if (serializer == null)
            throw Exceptional.of(RuntimeException.class, "Failed to find serialization mapping for type '{}'.", input.getClass().getName());
        if (!serializer.isValid(input))
            throw Exceptional.of(IllegalArgumentException.class, "Input '{}' is not considered valid by its processor '{}'", input, serializer.getClass().getName());
        if (!serializer.isValid(context))
            throw Exceptional.of(IllegalArgumentException.class, "Context '{}' is not considered valid by its processor '{}'", input, serializer.getClass().getName());

        return serializer.serialize(input, context);

    }

    private AutoSerializer() {

        throw new UnsupportedOperationException();

    }

}
