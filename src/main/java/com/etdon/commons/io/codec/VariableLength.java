package com.etdon.commons.io.codec;

import com.etdon.commons.conditional.Preconditions;
import com.etdon.commons.io.ByteReader;
import org.jetbrains.annotations.NotNullByDefault;

/**
 * Provides methods to decode and encode signed and unsigned integers in the LEB128 encoding format. Integers encoded
 * in this format are commonly referred to as "VarInts" and are often used to achieve lossless data compression in
 * scenarios where values are expected to be relatively small compared to the maximum value of their respective type.
 * <p>
 * This implementation currently does <b>not</b> support {@link java.math.BigInteger} values.
 */
@NotNullByDefault
public final class VariableLength {

    /**
     * Each segment contains 7 bits of data stored in the least significant positions.
     */
    private static final byte SEGMENT_MASK = 0b0111_1111;
    /**
     * The most significant bit indicates that the value is continued with the following byte in the sequence.
     */
    private static final byte CONTINUATION_BIT = (byte) 0b1000_0000;
    /**
     * The sign bit is the second high-order bit of the last byte in the sequence if the value ends abnormally and
     * indicates whether the value is negative.
     */
    private static final byte SIGN_BIT = 0b0100_0000;
    /**
     * The segment size used for shifting matching the {@link VariableLength#SEGMENT_MASK}.
     */
    private static final int SHIFT = 7;

    /**
     * Decodes the provided unsigned input variable length byte array into a long. If the size of the input array is
     * <code>0</code> this method returns <code>0</code> instantly.
     *
     * @param input the input byte array
     * @return the decoded value
     */
    public static long readUnsigned(final byte[] input) {

        if (input.length == 0)
            return 0;

        long result = 0;
        int index = 0, shift = 0;
        byte current;
        do {
            Preconditions.checkState(index < input.length, "Invalid input: continuation bit set on the last byte of the sequence.");
            Preconditions.checkState(shift < Long.SIZE, "Invalid input: the encoded value exceeds the maximum length of a long.");
            current = input[index++];
            result |= (long) (current & SEGMENT_MASK) << shift;
            shift += SHIFT;
        } while ((current & CONTINUATION_BIT) != 0);
        Preconditions.checkState(shift != 70 || (current & 0xFE) == 0, "Invalid input: the encoded value exceeds the maximum length of a long.");

        return result;

    }

    /**
     * Peeks a buffer of up to 10 bytes from the provided <code>ByteReader</code> before decoding it as a variable
     * length integer and skipping the actual amount of bytes the encoded value had. If the remaining size of the
     * <code>ByteReader</code> is <code>0</code> this method returns <code>0</code> instantly.
     *
     * @param byteReader the byte reader to read from
     * @return the decoded value
     */
    public static long readUnsigned(final ByteReader byteReader) {

        if (byteReader.getLength() - byteReader.getOffset() == 0)
            return 0;

        final byte[] buffer = byteReader.peekBytes(Math.min(10, (byteReader.getLength() - byteReader.getOffset())));
        final long value = readUnsigned(buffer);
        final int size = sizeUnsigned(value);
        byteReader.skip((buffer[size - 1] & CONTINUATION_BIT) == 0 ? size : sizeEncoded(buffer));

        return value;

    }

    /**
     * Encodes the provided unsigned input into a variable length byte array.
     *
     * @param input the input
     * @return the encoded byte array
     */
    public static byte[] writeUnsigned(long input) {

        final byte[] buffer = new byte[sizeUnsigned(input)];
        final int last = buffer.length - 1;
        for (int i = 0; i < last; i++) {
            buffer[i] = (byte) ((input & SEGMENT_MASK) | CONTINUATION_BIT);
            input >>>= SHIFT;
        }
        buffer[last] = (byte) (input & SEGMENT_MASK);

        return buffer;

    }

    /**
     * Calculates the encoded byte size for the provided input.
     *
     * @param input the input
     * @return the encoded byte size
     */
    public static int sizeUnsigned(final long input) {

        return (70 - Long.numberOfLeadingZeros(input | 1)) / 7;

    }

    /**
     * Decodes the provided signed input variable length byte array into a long. If the size of the input array is
     * <code>0</code> this method returns <code>0</code> instantly.
     *
     * @param input the input byte array
     * @return the decoded value
     */
    public static long readSigned(final byte[] input) {

        if (input.length == 0)
            return 0;

        long result = 0;
        int index = 0, shift = 0;
        byte current;
        do {
            Preconditions.checkState(index < input.length, "Invalid input: continuation bit set on the last byte of the sequence.");
            Preconditions.checkState(shift < Long.SIZE, "Invalid input: the encoded value exceeds the maximum length of a long.");
            current = input[index++];
            result |= (long) (current & SEGMENT_MASK) << shift;
            shift += SHIFT;
        } while ((current & CONTINUATION_BIT) != 0);
        Preconditions.checkState(shift != 70 || current == 0x00 || current == 0x7F, "Invalid input: the encoded value exceeds the maximum length of a long.");

        if (shift < Long.SIZE && (current & SIGN_BIT) != 0)
            result |= -(1L << shift);

        return result;

    }

    /**
     * Peeks a buffer of up to 10 bytes from the provided <code>ByteReader</code> before decoding it as a variable
     * length integer and skipping the actual amount of bytes the encoded value had. If the remaining size of the
     * <code>ByteReader</code> is <code>0</code> this method returns <code>0</code> instantly.
     *
     * @param byteReader the byte reader to read from
     * @return the decoded value
     */
    public static long readSigned(final ByteReader byteReader) {

        if (byteReader.getLength() - byteReader.getOffset() == 0)
            return 0;

        final byte[] buffer = byteReader.peekBytes(Math.min(10, (byteReader.getLength() - byteReader.getOffset())));
        final long value = readSigned(buffer);
        final int size = sizeSigned(value);
        byteReader.skip((buffer[size - 1] & CONTINUATION_BIT) == 0 ? size : sizeEncoded(buffer));

        return value;

    }

    /**
     * Encodes the provided signed input into a variable length byte array.
     *
     * @param input the input
     * @return the encoded byte array
     */
    public static byte[] writeSigned(long input) {

        final byte[] buffer = new byte[sizeSigned(input)];
        final int last = buffer.length - 1;
        for (int i = 0; i < last; i++) {
            buffer[i] = (byte) ((input & SEGMENT_MASK) | CONTINUATION_BIT);
            input >>= SHIFT;
        }
        buffer[last] = (byte) (input & SEGMENT_MASK);

        return buffer;

    }

    /**
     * Calculates the encoded byte size for the provided input.
     *
     * @param input the input
     * @return the encoded byte size
     */
    public static int sizeSigned(final long input) {

        return (71 - Long.numberOfLeadingZeros(input ^ (input >> 63))) / 7;

    }

    /**
     * Needed to determine the actual size of an encoded variable length integer input because of potential padding.
     * Only call this method if the input already decoded successfully (to ensure a terminating byte is present).
     */
    private static int sizeEncoded(final byte[] input) {

        int size = 0;
        while ((input[size] & CONTINUATION_BIT) != 0)
            size++;

        return size + 1;

    }

    private VariableLength() {

        throw new UnsupportedOperationException();

    }

}
