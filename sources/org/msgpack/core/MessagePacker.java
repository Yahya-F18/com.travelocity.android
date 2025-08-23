package org.msgpack.core;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import org.msgpack.core.MessagePack;
import org.msgpack.core.buffer.MessageBuffer;
import org.msgpack.core.buffer.MessageBufferOutput;
import px3.InterfaceC61561u;

/* loaded from: classes11.dex */
public class MessagePacker implements Closeable, Flushable {
    private static final int UTF_8_MAX_CHAR_SIZE = 6;
    private MessageBuffer buffer;
    private final int bufferFlushThreshold;
    private CharsetEncoder encoder;
    protected MessageBufferOutput out;
    private final int smallStringOptimizationThreshold;
    private final boolean str8FormatSupport;
    private int position = 0;
    private long totalFlushBytes = 0;

    public MessagePacker(MessageBufferOutput messageBufferOutput, MessagePack.PackerConfig packerConfig) {
        this.out = (MessageBufferOutput) Preconditions.checkNotNull(messageBufferOutput, "MessageBufferOutput is null");
        this.smallStringOptimizationThreshold = packerConfig.getSmallStringOptimizationThreshold();
        this.bufferFlushThreshold = packerConfig.getBufferFlushThreshold();
        this.str8FormatSupport = packerConfig.isStr8FormatSupport();
    }

    private int encodeStringToBufferAt(int i14, String str) throws CharacterCodingException {
        prepareEncoder();
        MessageBuffer messageBuffer = this.buffer;
        ByteBuffer byteBufferSliceAsByteBuffer = messageBuffer.sliceAsByteBuffer(i14, messageBuffer.size() - i14);
        int iPosition = byteBufferSliceAsByteBuffer.position();
        CoderResult coderResultEncode = this.encoder.encode(CharBuffer.wrap(str), byteBufferSliceAsByteBuffer, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e14) {
                throw new MessageStringCodingException(e14);
            }
        }
        if (coderResultEncode.isUnderflow() && !coderResultEncode.isOverflow() && this.encoder.flush(byteBufferSliceAsByteBuffer).isUnderflow()) {
            return byteBufferSliceAsByteBuffer.position() - iPosition;
        }
        return -1;
    }

    private void ensureCapacity(int i14) throws IOException {
        MessageBuffer messageBuffer = this.buffer;
        if (messageBuffer == null) {
            this.buffer = this.out.next(i14);
        } else if (this.position + i14 >= messageBuffer.size()) {
            flushBuffer();
            this.buffer = this.out.next(i14);
        }
    }

    private void flushBuffer() throws IOException {
        this.out.writeBuffer(this.position);
        this.buffer = null;
        this.totalFlushBytes += this.position;
        this.position = 0;
    }

    private void packStringWithGetBytes(String str) throws IOException {
        byte[] bytes = str.getBytes(MessagePack.UTF8);
        packRawStringHeader(bytes.length);
        addPayload(bytes);
    }

    private void prepareEncoder() {
        if (this.encoder == null) {
            CharsetEncoder charsetEncoderNewEncoder = MessagePack.UTF8.newEncoder();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            this.encoder = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        }
        this.encoder.reset();
    }

    private void writeByte(byte b14) throws IOException {
        ensureCapacity(1);
        MessageBuffer messageBuffer = this.buffer;
        int i14 = this.position;
        this.position = i14 + 1;
        messageBuffer.putByte(i14, b14);
    }

    private void writeByteAndByte(byte b14, byte b15) throws IOException {
        ensureCapacity(2);
        MessageBuffer messageBuffer = this.buffer;
        int i14 = this.position;
        this.position = i14 + 1;
        messageBuffer.putByte(i14, b14);
        MessageBuffer messageBuffer2 = this.buffer;
        int i15 = this.position;
        this.position = i15 + 1;
        messageBuffer2.putByte(i15, b15);
    }

    private void writeByteAndDouble(byte b14, double d14) throws IOException {
        ensureCapacity(9);
        MessageBuffer messageBuffer = this.buffer;
        int i14 = this.position;
        this.position = i14 + 1;
        messageBuffer.putByte(i14, b14);
        this.buffer.putDouble(this.position, d14);
        this.position += 8;
    }

    private void writeByteAndFloat(byte b14, float f14) throws IOException {
        ensureCapacity(5);
        MessageBuffer messageBuffer = this.buffer;
        int i14 = this.position;
        this.position = i14 + 1;
        messageBuffer.putByte(i14, b14);
        this.buffer.putFloat(this.position, f14);
        this.position += 4;
    }

    private void writeByteAndInt(byte b14, int i14) throws IOException {
        ensureCapacity(5);
        MessageBuffer messageBuffer = this.buffer;
        int i15 = this.position;
        this.position = i15 + 1;
        messageBuffer.putByte(i15, b14);
        this.buffer.putInt(this.position, i14);
        this.position += 4;
    }

    private void writeByteAndLong(byte b14, long j14) throws IOException {
        ensureCapacity(9);
        MessageBuffer messageBuffer = this.buffer;
        int i14 = this.position;
        this.position = i14 + 1;
        messageBuffer.putByte(i14, b14);
        this.buffer.putLong(this.position, j14);
        this.position += 8;
    }

    private void writeByteAndShort(byte b14, short s14) throws IOException {
        ensureCapacity(3);
        MessageBuffer messageBuffer = this.buffer;
        int i14 = this.position;
        this.position = i14 + 1;
        messageBuffer.putByte(i14, b14);
        this.buffer.putShort(this.position, s14);
        this.position += 2;
    }

    private void writeInt(int i14) throws IOException {
        ensureCapacity(4);
        this.buffer.putInt(this.position, i14);
        this.position += 4;
    }

    private void writeLong(long j14) throws IOException {
        ensureCapacity(8);
        this.buffer.putLong(this.position, j14);
        this.position += 8;
    }

    private void writeShort(short s14) throws IOException {
        ensureCapacity(2);
        this.buffer.putShort(this.position, s14);
        this.position += 2;
    }

    public MessagePacker addPayload(byte[] bArr) throws IOException {
        return addPayload(bArr, 0, bArr.length);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
        } finally {
            this.out.close();
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.position > 0) {
            flushBuffer();
        }
        this.out.flush();
    }

    public long getTotalWrittenBytes() {
        return this.totalFlushBytes + this.position;
    }

    public MessagePacker packArrayHeader(int i14) throws IOException {
        if (i14 < 0) {
            throw new IllegalArgumentException("array size must be >= 0");
        }
        if (i14 < 16) {
            writeByte((byte) (i14 | (-112)));
            return this;
        }
        if (i14 < 65536) {
            writeByteAndShort(MessagePack.Code.ARRAY16, (short) i14);
            return this;
        }
        writeByteAndInt(MessagePack.Code.ARRAY32, i14);
        return this;
    }

    public MessagePacker packBigInteger(BigInteger bigInteger) throws IOException {
        if (bigInteger.bitLength() <= 63) {
            packLong(bigInteger.longValue());
            return this;
        }
        if (bigInteger.bitLength() != 64 || bigInteger.signum() != 1) {
            throw new IllegalArgumentException("MessagePack cannot serialize BigInteger larger than 2^64-1");
        }
        writeByteAndLong(MessagePack.Code.UINT64, bigInteger.longValue());
        return this;
    }

    public MessagePacker packBinaryHeader(int i14) throws IOException {
        if (i14 < 256) {
            writeByteAndByte(MessagePack.Code.BIN8, (byte) i14);
            return this;
        }
        if (i14 < 65536) {
            writeByteAndShort(MessagePack.Code.BIN16, (short) i14);
            return this;
        }
        writeByteAndInt(MessagePack.Code.BIN32, i14);
        return this;
    }

    public MessagePacker packBoolean(boolean z14) throws IOException {
        writeByte(z14 ? MessagePack.Code.TRUE : MessagePack.Code.FALSE);
        return this;
    }

    public MessagePacker packByte(byte b14) throws IOException {
        if (b14 < -32) {
            writeByteAndByte(MessagePack.Code.INT8, b14);
            return this;
        }
        writeByte(b14);
        return this;
    }

    public MessagePacker packDouble(double d14) throws IOException {
        writeByteAndDouble(MessagePack.Code.FLOAT64, d14);
        return this;
    }

    public MessagePacker packExtensionTypeHeader(byte b14, int i14) throws IOException {
        if (i14 >= 256) {
            if (i14 < 65536) {
                writeByteAndShort(MessagePack.Code.EXT16, (short) i14);
                writeByte(b14);
                return this;
            }
            writeByteAndInt(MessagePack.Code.EXT32, i14);
            writeByte(b14);
            return this;
        }
        if (i14 <= 0 || ((i14 - 1) & i14) != 0) {
            writeByteAndByte(MessagePack.Code.EXT8, (byte) i14);
            writeByte(b14);
            return this;
        }
        if (i14 == 1) {
            writeByteAndByte(MessagePack.Code.FIXEXT1, b14);
            return this;
        }
        if (i14 == 2) {
            writeByteAndByte(MessagePack.Code.FIXEXT2, b14);
            return this;
        }
        if (i14 == 4) {
            writeByteAndByte(MessagePack.Code.FIXEXT4, b14);
            return this;
        }
        if (i14 == 8) {
            writeByteAndByte(MessagePack.Code.FIXEXT8, b14);
            return this;
        }
        if (i14 == 16) {
            writeByteAndByte(MessagePack.Code.FIXEXT16, b14);
            return this;
        }
        writeByteAndByte(MessagePack.Code.EXT8, (byte) i14);
        writeByte(b14);
        return this;
    }

    public MessagePacker packFloat(float f14) throws IOException {
        writeByteAndFloat(MessagePack.Code.FLOAT32, f14);
        return this;
    }

    public MessagePacker packInt(int i14) throws IOException {
        if (i14 < -32) {
            if (i14 < -32768) {
                writeByteAndInt(MessagePack.Code.INT32, i14);
                return this;
            }
            if (i14 < -128) {
                writeByteAndShort(MessagePack.Code.INT16, (short) i14);
                return this;
            }
            writeByteAndByte(MessagePack.Code.INT8, (byte) i14);
            return this;
        }
        if (i14 < 128) {
            writeByte((byte) i14);
            return this;
        }
        if (i14 < 256) {
            writeByteAndByte(MessagePack.Code.UINT8, (byte) i14);
            return this;
        }
        if (i14 < 65536) {
            writeByteAndShort(MessagePack.Code.UINT16, (short) i14);
            return this;
        }
        writeByteAndInt(MessagePack.Code.UINT32, i14);
        return this;
    }

    public MessagePacker packLong(long j14) throws IOException {
        if (j14 < -32) {
            if (j14 < -32768) {
                if (j14 < -2147483648L) {
                    writeByteAndLong(MessagePack.Code.INT64, j14);
                    return this;
                }
                writeByteAndInt(MessagePack.Code.INT32, (int) j14);
                return this;
            }
            if (j14 < -128) {
                writeByteAndShort(MessagePack.Code.INT16, (short) j14);
                return this;
            }
            writeByteAndByte(MessagePack.Code.INT8, (byte) j14);
            return this;
        }
        if (j14 < 128) {
            writeByte((byte) j14);
            return this;
        }
        if (j14 < 65536) {
            if (j14 < 256) {
                writeByteAndByte(MessagePack.Code.UINT8, (byte) j14);
                return this;
            }
            writeByteAndShort(MessagePack.Code.UINT16, (short) j14);
            return this;
        }
        if (j14 < 4294967296L) {
            writeByteAndInt(MessagePack.Code.UINT32, (int) j14);
            return this;
        }
        writeByteAndLong(MessagePack.Code.UINT64, j14);
        return this;
    }

    public MessagePacker packMapHeader(int i14) throws IOException {
        if (i14 < 0) {
            throw new IllegalArgumentException("map size must be >= 0");
        }
        if (i14 < 16) {
            writeByte((byte) (i14 | (-128)));
            return this;
        }
        if (i14 < 65536) {
            writeByteAndShort(MessagePack.Code.MAP16, (short) i14);
            return this;
        }
        writeByteAndInt(MessagePack.Code.MAP32, i14);
        return this;
    }

    public MessagePacker packNil() throws IOException {
        writeByte(MessagePack.Code.NIL);
        return this;
    }

    public MessagePacker packRawStringHeader(int i14) throws IOException {
        if (i14 < 32) {
            writeByte((byte) (i14 | (-96)));
            return this;
        }
        if (this.str8FormatSupport && i14 < 256) {
            writeByteAndByte(MessagePack.Code.STR8, (byte) i14);
            return this;
        }
        if (i14 < 65536) {
            writeByteAndShort(MessagePack.Code.STR16, (short) i14);
            return this;
        }
        writeByteAndInt(MessagePack.Code.STR32, i14);
        return this;
    }

    public MessagePacker packShort(short s14) throws IOException {
        if (s14 < -32) {
            if (s14 < -128) {
                writeByteAndShort(MessagePack.Code.INT16, s14);
                return this;
            }
            writeByteAndByte(MessagePack.Code.INT8, (byte) s14);
            return this;
        }
        if (s14 < 128) {
            writeByte((byte) s14);
            return this;
        }
        if (s14 < 256) {
            writeByteAndByte(MessagePack.Code.UINT8, (byte) s14);
            return this;
        }
        writeByteAndShort(MessagePack.Code.UINT16, s14);
        return this;
    }

    public MessagePacker packString(String str) throws IOException {
        if (str.length() <= 0) {
            packRawStringHeader(0);
            return this;
        }
        if (str.length() < this.smallStringOptimizationThreshold) {
            packStringWithGetBytes(str);
            return this;
        }
        if (str.length() < 256) {
            ensureCapacity((str.length() * 6) + 3);
            int iEncodeStringToBufferAt = encodeStringToBufferAt(this.position + 2, str);
            if (iEncodeStringToBufferAt >= 0) {
                if (this.str8FormatSupport && iEncodeStringToBufferAt < 256) {
                    MessageBuffer messageBuffer = this.buffer;
                    int i14 = this.position;
                    this.position = i14 + 1;
                    messageBuffer.putByte(i14, MessagePack.Code.STR8);
                    MessageBuffer messageBuffer2 = this.buffer;
                    int i15 = this.position;
                    this.position = i15 + 1;
                    messageBuffer2.putByte(i15, (byte) iEncodeStringToBufferAt);
                    this.position += iEncodeStringToBufferAt;
                    return this;
                }
                if (iEncodeStringToBufferAt >= 65536) {
                    throw new IllegalArgumentException("Unexpected UTF-8 encoder state");
                }
                MessageBuffer messageBuffer3 = this.buffer;
                int i16 = this.position;
                messageBuffer3.putMessageBuffer(i16 + 3, messageBuffer3, i16 + 2, iEncodeStringToBufferAt);
                MessageBuffer messageBuffer4 = this.buffer;
                int i17 = this.position;
                this.position = i17 + 1;
                messageBuffer4.putByte(i17, MessagePack.Code.STR16);
                this.buffer.putShort(this.position, (short) iEncodeStringToBufferAt);
                this.position = this.position + 2 + iEncodeStringToBufferAt;
                return this;
            }
        } else if (str.length() < 65536) {
            ensureCapacity((str.length() * 6) + 5);
            int iEncodeStringToBufferAt2 = encodeStringToBufferAt(this.position + 3, str);
            if (iEncodeStringToBufferAt2 >= 0) {
                if (iEncodeStringToBufferAt2 < 65536) {
                    MessageBuffer messageBuffer5 = this.buffer;
                    int i18 = this.position;
                    this.position = i18 + 1;
                    messageBuffer5.putByte(i18, MessagePack.Code.STR16);
                    this.buffer.putShort(this.position, (short) iEncodeStringToBufferAt2);
                    this.position = this.position + 2 + iEncodeStringToBufferAt2;
                    return this;
                }
                if (iEncodeStringToBufferAt2 >= 4294967296L) {
                    throw new IllegalArgumentException("Unexpected UTF-8 encoder state");
                }
                MessageBuffer messageBuffer6 = this.buffer;
                int i19 = this.position;
                messageBuffer6.putMessageBuffer(i19 + 5, messageBuffer6, i19 + 3, iEncodeStringToBufferAt2);
                MessageBuffer messageBuffer7 = this.buffer;
                int i24 = this.position;
                this.position = i24 + 1;
                messageBuffer7.putByte(i24, MessagePack.Code.STR32);
                this.buffer.putInt(this.position, iEncodeStringToBufferAt2);
                this.position = this.position + 4 + iEncodeStringToBufferAt2;
                return this;
            }
        }
        packStringWithGetBytes(str);
        return this;
    }

    public MessagePacker packValue(InterfaceC61561u interfaceC61561u) throws IOException {
        interfaceC61561u.mo192252s(this);
        return this;
    }

    public MessageBufferOutput reset(MessageBufferOutput messageBufferOutput) throws IOException {
        MessageBufferOutput messageBufferOutput2 = (MessageBufferOutput) Preconditions.checkNotNull(messageBufferOutput, "MessageBufferOutput is null");
        flush();
        MessageBufferOutput messageBufferOutput3 = this.out;
        this.out = messageBufferOutput2;
        this.totalFlushBytes = 0L;
        return messageBufferOutput3;
    }

    public MessagePacker writePayload(byte[] bArr) throws IOException {
        return writePayload(bArr, 0, bArr.length);
    }

    public MessagePacker addPayload(byte[] bArr, int i14, int i15) throws IOException {
        MessageBuffer messageBuffer = this.buffer;
        if (messageBuffer != null) {
            int size = messageBuffer.size();
            int i16 = this.position;
            if (size - i16 >= i15 && i15 <= this.bufferFlushThreshold) {
                this.buffer.putBytes(i16, bArr, i14, i15);
                this.position += i15;
                return this;
            }
        }
        flush();
        this.out.add(bArr, i14, i15);
        this.totalFlushBytes += i15;
        return this;
    }

    public MessagePacker writePayload(byte[] bArr, int i14, int i15) throws IOException {
        MessageBuffer messageBuffer = this.buffer;
        if (messageBuffer != null) {
            int size = messageBuffer.size();
            int i16 = this.position;
            if (size - i16 >= i15 && i15 <= this.bufferFlushThreshold) {
                this.buffer.putBytes(i16, bArr, i14, i15);
                this.position += i15;
                return this;
            }
        }
        flush();
        this.out.write(bArr, i14, i15);
        this.totalFlushBytes += i15;
        return this;
    }
}
