package com.etdon.commons.vm;

import com.etdon.commons.io.ByteBuffer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * @see Memory
 */
public class MemoryTest {

    @Test
    public void compressOop_Example_Success() {

        assertEquals(3291226829L, Integer.toUnsignedLong(Memory.compressOop(26329814632L)));

    }

    @Test
    public void compressOopUnsigned_Example_Success() {

        assertEquals(3291226829L, Memory.compressOopUnsigned(26329814632L));

    }

    @Test
    public void compressOop_InvalidAlignment_Throws() {

        assertThrows(IllegalArgumentException.class, () -> Memory.compressOop(4));

    }

    @Test
    public void decompressOop_Example_Success() {

        assertEquals(26329814632L, Memory.decompressOop(3291226829L));

    }

    @Test
    public void decompressOop_ByteBufferExample_Success() {

        assertEquals(26329814632L, Memory.decompressOop(ByteBuffer.size(4).put((int) 3291226829L).get()));

    }

    @Test
    public void decompressOop_InvalidSizeByteBuffer_Throws() {

        assertThrows(IllegalArgumentException.class, () -> Memory.decompressOop(new byte[]{1, 2, 3, 4, 5}));

    }

    @Test
    public void oop_RoundTrip_Success() {

        final long input = 26329814632L;
        assertEquals(input, Memory.decompressOop(Memory.compressOop(input)));

    }

}
