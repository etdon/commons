package com.etdon.commons.vm;

import com.etdon.commons.conditional.Preconditions;
import com.etdon.commons.util.Bytes;

/**
 * Utilities for VM memory work. The implementations found here are not guaranteed to work with any VM implementation
 * other than HotSpot. Compatibility with a specific HotSpot version is not guaranteed. Use with care, misuse can
 * lead to VM crashes.
 */
public final class Memory {

    /**
     * Mask used to convert signed integers to unsigned longs.
     */
    private static final long INTEGER_MASK = 0xFF_FF_FF_FFL;
    /**
     * Mask used to extract the 32 value bits of an 8-byte aligned long.
     */
    private static final long ALIGNED_MASK = 0b111_1111_1111_1111_1111_1111_1111_1111_1000L;

    /**
     * Compresses an 8-byte aligned 35-bit oop with 32 value bits to an integer equivalent to the compression applied
     * by the VM with the <code>UseCompressedOops</code> option enabled. Since the returned integer is signed consider
     * using {@link Integer#toUnsignedLong(int)} on the return value or {@link Memory#compressOopUnsigned(long)} if you
     * need an unsigned value.
     *
     * @param input the input oop
     * @return the compressed oop
     */
    public static int compressOop(final long input) {

        Preconditions.checkArgument(input % 8 == 0, "Oop compression requires 8-byte multiple alignment.");
        return (int) ((input & ALIGNED_MASK) >> 3);

    }

    /**
     * Compresses an 8-byte aligned 35-bit oop with 32 value bits to a long with the 4 least significant bytes holding
     * the unsigned value. The compression applied is equivalent to the VM's with the <code>UseCompressedOops</code>
     * option enabled. Unless you explicitly need an unsigned value consider using {@link Memory#compressOop(long)}
     * instead.
     *
     * @param input the input oop
     * @return the compressed oop
     */
    public static long compressOopUnsigned(final long input) {

        Preconditions.checkArgument(input % 8 == 0, "Oop compression requires 8-byte multiple alignment.");
        return ((input & ALIGNED_MASK) >> 3);

    }

    /**
     * Decompresses an 8-byte aligned oop equivalent to the decompression applied by the VM with the <code>UseCompressedOops</code>
     * option enabled.
     *
     * @param input the compressed oop
     * @return the decompressed oop
     */
    public static long decompressOop(final int input) {

        return (input & INTEGER_MASK) << 3;

    }

    /**
     * Decompresses an 8-byte aligned oop equivalent to the decompression applied by the VM with the <code>UseCompressedOops</code>
     * option enabled.
     *
     * @param input the compressed oop
     * @return the decompressed oop
     */
    public static long decompressOop(final long input) {

        return (input & INTEGER_MASK) << 3;

    }

    /**
     * Decompresses the oop stored in the provided byte buffer equivalent to the decompression applied by the VM with
     * the <code>UseCompressedOops</code> option enabled. The byte buffer is expected to contain exactly 4 bytes.
     *
     * @param buffer the byte buffer
     * @return the decompressed oop
     */
    public static long decompressOop(final byte[] buffer) {

        Preconditions.checkArgument(buffer.length == 4, "Failed to decompress oop. The provided buffer doesn't contain exactly 4 bytes: {}", Bytes.toHexString(buffer));
        return ((buffer[0] & 0xFF) |
                (long) (buffer[1] & 0xFF) << 8 |
                (long) (buffer[2] & 0xFF) << 16 |
                (long) (buffer[3] & 0xFF) << 24
        ) << 3;

    }

    private Memory() {

        throw new UnsupportedOperationException();

    }

}
