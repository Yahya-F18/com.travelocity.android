package org.msgpack.core;

import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.HashMap;
import org.msgpack.core.MessagePack;
import org.msgpack.core.buffer.MessageBuffer;
import org.msgpack.core.buffer.MessageBufferInput;
import px3.C61562v;
import px3.C61564x;
import px3.EnumC61563w;
import px3.InterfaceC61555o;
import px3.InterfaceC61561u;

/* loaded from: classes11.dex */
public class MessageUnpacker implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final MessageBuffer EMPTY_BUFFER = MessageBuffer.wrap(new byte[0]);
    private static final String EMPTY_STRING = "";
    private final CodingErrorAction actionOnMalformedString;
    private final CodingErrorAction actionOnUnmappableString;
    private final boolean allowReadingBinaryAsString;
    private final boolean allowReadingStringAsBinary;
    private CharBuffer decodeBuffer;
    private StringBuilder decodeStringBuffer;
    private CharsetDecoder decoder;

    /* renamed from: in */
    private MessageBufferInput f231979in;
    private int nextReadPosition;
    private int position;
    private final int stringDecoderBufferSize;
    private final int stringSizeLimit;
    private long totalReadBytes;
    private MessageBuffer buffer = EMPTY_BUFFER;
    private final MessageBuffer numberBuffer = MessageBuffer.allocate(8);

    /* renamed from: org.msgpack.core.MessageUnpacker$1 */
    public static /* synthetic */ class C582971 {
        static final /* synthetic */ int[] $SwitchMap$org$msgpack$core$MessageFormat;
        static final /* synthetic */ int[] $SwitchMap$org$msgpack$value$ValueType;

        static {
            int[] iArr = new int[EnumC61563w.values().length];
            $SwitchMap$org$msgpack$value$ValueType = iArr;
            try {
                iArr[EnumC61563w.NIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.INTEGER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.BINARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.ARRAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.MAP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$msgpack$value$ValueType[EnumC61563w.EXTENSION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[MessageFormat.values().length];
            $SwitchMap$org$msgpack$core$MessageFormat = iArr2;
            try {
                iArr2[MessageFormat.POSFIXINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.NEGFIXINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.NIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FIXMAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FIXARRAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FIXSTR.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.INT8.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.UINT8.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.INT16.ordinal()] = 10;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.UINT16.ordinal()] = 11;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.INT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FLOAT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.INT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.UINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FLOAT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.BIN8.ordinal()] = 18;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.STR8.ordinal()] = 19;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.BIN16.ordinal()] = 20;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.STR16.ordinal()] = 21;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.BIN32.ordinal()] = 22;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.STR32.ordinal()] = 23;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FIXEXT1.ordinal()] = 24;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FIXEXT2.ordinal()] = 25;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FIXEXT4.ordinal()] = 26;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FIXEXT8.ordinal()] = 27;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.FIXEXT16.ordinal()] = 28;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.EXT8.ordinal()] = 29;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.EXT16.ordinal()] = 30;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.EXT32.ordinal()] = 31;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.ARRAY16.ordinal()] = 32;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.ARRAY32.ordinal()] = 33;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.MAP16.ordinal()] = 34;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.MAP32.ordinal()] = 35;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                $SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.NEVER_USED.ordinal()] = 36;
            } catch (NoSuchFieldError unused45) {
            }
        }
    }

    public MessageUnpacker(MessageBufferInput messageBufferInput, MessagePack.UnpackerConfig unpackerConfig) {
        this.f231979in = (MessageBufferInput) Preconditions.checkNotNull(messageBufferInput, "MessageBufferInput is null");
        this.allowReadingStringAsBinary = unpackerConfig.getAllowReadingStringAsBinary();
        this.allowReadingBinaryAsString = unpackerConfig.getAllowReadingBinaryAsString();
        this.actionOnMalformedString = unpackerConfig.getActionOnMalformedString();
        this.actionOnUnmappableString = unpackerConfig.getActionOnUnmappableString();
        this.stringSizeLimit = unpackerConfig.getStringSizeLimit();
        this.stringDecoderBufferSize = unpackerConfig.getStringDecoderBufferSize();
    }

    private String decodeStringFastPath(int i14) throws CharacterCodingException {
        CodingErrorAction codingErrorAction = this.actionOnMalformedString;
        CodingErrorAction codingErrorAction2 = CodingErrorAction.REPLACE;
        if (codingErrorAction == codingErrorAction2 && this.actionOnUnmappableString == codingErrorAction2 && this.buffer.hasArray()) {
            String str = new String(this.buffer.array(), this.buffer.arrayOffset() + this.position, i14, MessagePack.UTF8);
            this.position += i14;
            return str;
        }
        try {
            CharBuffer charBufferDecode = this.decoder.decode(this.buffer.sliceAsByteBuffer(this.position, i14));
            this.position += i14;
            return charBufferDecode.toString();
        } catch (CharacterCodingException e14) {
            throw new MessageStringCodingException(e14);
        }
    }

    private boolean ensureBuffer() throws IOException {
        while (this.buffer.size() <= this.position) {
            MessageBuffer next = this.f231979in.next();
            if (next == null) {
                return false;
            }
            this.totalReadBytes += this.buffer.size();
            this.buffer = next;
            this.position = 0;
        }
        return true;
    }

    private MessageBuffer getNextBuffer() throws IOException {
        MessageBuffer next = this.f231979in.next();
        if (next == null) {
            throw new MessageInsufficientBufferException();
        }
        this.totalReadBytes += this.buffer.size();
        return next;
    }

    private void handleCoderError(CoderResult coderResult) throws CharacterCodingException {
        if ((coderResult.isMalformed() && this.actionOnMalformedString == CodingErrorAction.REPORT) || (coderResult.isUnmappable() && this.actionOnUnmappableString == CodingErrorAction.REPORT)) {
            coderResult.throwException();
        }
    }

    private void nextBuffer() throws IOException {
        this.buffer = getNextBuffer();
        this.position = 0;
    }

    private static MessageIntegerOverflowException overflowI16(short s14) {
        return new MessageIntegerOverflowException(BigInteger.valueOf(s14));
    }

    private static MessageIntegerOverflowException overflowI32(int i14) {
        return new MessageIntegerOverflowException(BigInteger.valueOf(i14));
    }

    private static MessageIntegerOverflowException overflowI64(long j14) {
        return new MessageIntegerOverflowException(BigInteger.valueOf(j14));
    }

    private static MessageIntegerOverflowException overflowU16(short s14) {
        return new MessageIntegerOverflowException(BigInteger.valueOf(s14 & 65535));
    }

    private static MessageIntegerOverflowException overflowU32(int i14) {
        return new MessageIntegerOverflowException(BigInteger.valueOf((i14 & Integer.MAX_VALUE) + 2147483648L));
    }

    private static MessageSizeException overflowU32Size(int i14) {
        return new MessageSizeException((i14 & Integer.MAX_VALUE) + 2147483648L);
    }

    private static MessageIntegerOverflowException overflowU64(long j14) {
        return new MessageIntegerOverflowException(BigInteger.valueOf(j14 - Long.MIN_VALUE).setBit(63));
    }

    private static MessageIntegerOverflowException overflowU8(byte b14) {
        return new MessageIntegerOverflowException(BigInteger.valueOf(b14 & 255));
    }

    private MessageBuffer prepareNumberBuffer(int i14) throws IOException {
        int size = this.buffer.size();
        int i15 = this.position;
        int i16 = size - i15;
        if (i16 >= i14) {
            this.nextReadPosition = i15;
            this.position = i15 + i14;
            return this.buffer;
        }
        if (i16 > 0) {
            this.numberBuffer.putMessageBuffer(0, this.buffer, i15, i16);
            i14 -= i16;
        } else {
            i16 = 0;
        }
        while (true) {
            nextBuffer();
            int size2 = this.buffer.size();
            if (size2 >= i14) {
                this.numberBuffer.putMessageBuffer(i16, this.buffer, 0, i14);
                this.position = i14;
                this.nextReadPosition = 0;
                return this.numberBuffer;
            }
            this.numberBuffer.putMessageBuffer(i16, this.buffer, 0, size2);
            i14 -= size2;
            i16 += size2;
        }
    }

    private byte readByte() throws IOException {
        int size = this.buffer.size();
        int i14 = this.position;
        if (size > i14) {
            byte b14 = this.buffer.getByte(i14);
            this.position++;
            return b14;
        }
        nextBuffer();
        if (this.buffer.size() <= 0) {
            return readByte();
        }
        byte b15 = this.buffer.getByte(0);
        this.position = 1;
        return b15;
    }

    private double readDouble() throws IOException {
        return prepareNumberBuffer(8).getDouble(this.nextReadPosition);
    }

    private float readFloat() throws IOException {
        return prepareNumberBuffer(4).getFloat(this.nextReadPosition);
    }

    private int readInt() throws IOException {
        return prepareNumberBuffer(4).getInt(this.nextReadPosition);
    }

    private long readLong() throws IOException {
        return prepareNumberBuffer(8).getLong(this.nextReadPosition);
    }

    private int readNextLength16() throws IOException {
        return readShort() & 65535;
    }

    private int readNextLength32() throws IOException {
        int i14 = readInt();
        if (i14 >= 0) {
            return i14;
        }
        throw overflowU32Size(i14);
    }

    private int readNextLength8() throws IOException {
        return readByte() & 255;
    }

    private short readShort() throws IOException {
        return prepareNumberBuffer(2).getShort(this.nextReadPosition);
    }

    private void resetDecoder() {
        CharsetDecoder charsetDecoder = this.decoder;
        if (charsetDecoder == null) {
            this.decodeBuffer = CharBuffer.allocate(this.stringDecoderBufferSize);
            this.decoder = MessagePack.UTF8.newDecoder().onMalformedInput(this.actionOnMalformedString).onUnmappableCharacter(this.actionOnUnmappableString);
        } else {
            charsetDecoder.reset();
        }
        StringBuilder sb4 = this.decodeStringBuffer;
        if (sb4 == null) {
            this.decodeStringBuffer = new StringBuilder();
        } else {
            sb4.setLength(0);
        }
    }

    private void skipPayload(int i14) throws IOException {
        while (true) {
            int size = this.buffer.size();
            int i15 = this.position;
            int i16 = size - i15;
            if (i16 >= i14) {
                this.position = i15 + i14;
                return;
            } else {
                this.position = i15 + i16;
                i14 -= i16;
                nextBuffer();
            }
        }
    }

    private int tryReadBinaryHeader(byte b14) throws IOException {
        switch (b14) {
            case -60:
                return readNextLength8();
            case -59:
                return readNextLength16();
            case -58:
                return readNextLength32();
            default:
                return -1;
        }
    }

    private int tryReadStringHeader(byte b14) throws IOException {
        switch (b14) {
            case -39:
                return readNextLength8();
            case -38:
                return readNextLength16();
            case -37:
                return readNextLength32();
            default:
                return -1;
        }
    }

    private static MessagePackException unexpected(String str, byte b14) {
        MessageFormat messageFormatValueOf = MessageFormat.valueOf(b14);
        if (messageFormatValueOf == MessageFormat.NEVER_USED) {
            return new MessageNeverUsedFormatException(String.format("Expected %s, but encountered 0xC1 \"NEVER_USED\" byte", str));
        }
        String strName = messageFormatValueOf.getValueType().name();
        return new MessageTypeException(String.format("Expected %s, but got %s (%02x)", str, strName.substring(0, 1) + strName.substring(1).toLowerCase(), Byte.valueOf(b14)));
    }

    private static int utf8MultibyteCharacterSize(byte b14) {
        return Integer.numberOfLeadingZeros((~(b14 & 255)) << 24);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.buffer = EMPTY_BUFFER;
        this.position = 0;
        this.f231979in.close();
    }

    public MessageFormat getNextFormat() throws IOException {
        if (ensureBuffer()) {
            return MessageFormat.valueOf(this.buffer.getByte(this.position));
        }
        throw new MessageInsufficientBufferException();
    }

    public long getTotalReadBytes() {
        return this.totalReadBytes + this.position;
    }

    public boolean hasNext() throws IOException {
        return ensureBuffer();
    }

    public void readPayload(ByteBuffer byteBuffer) throws IOException {
        while (true) {
            int iRemaining = byteBuffer.remaining();
            int size = this.buffer.size();
            int i14 = this.position;
            int i15 = size - i14;
            if (i15 >= iRemaining) {
                this.buffer.getBytes(i14, iRemaining, byteBuffer);
                this.position += iRemaining;
                return;
            } else {
                this.buffer.getBytes(i14, i15, byteBuffer);
                this.position += i15;
                nextBuffer();
            }
        }
    }

    public MessageBuffer readPayloadAsReference(int i14) throws IOException {
        int size = this.buffer.size();
        int i15 = this.position;
        if (size - i15 >= i14) {
            MessageBuffer messageBufferSlice = this.buffer.slice(i15, i14);
            this.position += i14;
            return messageBufferSlice;
        }
        MessageBuffer messageBufferAllocate = MessageBuffer.allocate(i14);
        readPayload(messageBufferAllocate.sliceAsByteBuffer());
        return messageBufferAllocate;
    }

    public MessageBufferInput reset(MessageBufferInput messageBufferInput) throws IOException {
        MessageBufferInput messageBufferInput2 = (MessageBufferInput) Preconditions.checkNotNull(messageBufferInput, "MessageBufferInput is null");
        MessageBufferInput messageBufferInput3 = this.f231979in;
        this.f231979in = messageBufferInput2;
        this.buffer = EMPTY_BUFFER;
        this.position = 0;
        this.totalReadBytes = 0L;
        return messageBufferInput3;
    }

    public void skipValue() throws IOException {
        skipValue(1);
    }

    public int unpackArrayHeader() throws IOException {
        byte b14 = readByte();
        if (MessagePack.Code.isFixedArray(b14)) {
            return b14 & 15;
        }
        if (b14 == -36) {
            return readNextLength16();
        }
        if (b14 == -35) {
            return readNextLength32();
        }
        throw unexpected("Array", b14);
    }

    public BigInteger unpackBigInteger() throws IOException {
        byte b14 = readByte();
        if (MessagePack.Code.isFixInt(b14)) {
            return BigInteger.valueOf(b14);
        }
        switch (b14) {
            case -52:
                return BigInteger.valueOf(readByte() & 255);
            case -51:
                return BigInteger.valueOf(readShort() & 65535);
            case -50:
                int i14 = readInt();
                return i14 < 0 ? BigInteger.valueOf((i14 & Integer.MAX_VALUE) + 2147483648L) : BigInteger.valueOf(i14);
            case -49:
                long j14 = readLong();
                return j14 < 0 ? BigInteger.valueOf(j14 - Long.MIN_VALUE).setBit(63) : BigInteger.valueOf(j14);
            case -48:
                return BigInteger.valueOf(readByte());
            case -47:
                return BigInteger.valueOf(readShort());
            case -46:
                return BigInteger.valueOf(readInt());
            case -45:
                return BigInteger.valueOf(readLong());
            default:
                throw unexpected("Integer", b14);
        }
    }

    public int unpackBinaryHeader() throws IOException {
        int iTryReadStringHeader;
        byte b14 = readByte();
        if (MessagePack.Code.isFixedRaw(b14)) {
            return b14 & 31;
        }
        int iTryReadBinaryHeader = tryReadBinaryHeader(b14);
        if (iTryReadBinaryHeader >= 0) {
            return iTryReadBinaryHeader;
        }
        if (!this.allowReadingStringAsBinary || (iTryReadStringHeader = tryReadStringHeader(b14)) < 0) {
            throw unexpected("Binary", b14);
        }
        return iTryReadStringHeader;
    }

    public boolean unpackBoolean() throws IOException {
        byte b14 = readByte();
        if (b14 == -62) {
            return false;
        }
        if (b14 == -61) {
            return true;
        }
        throw unexpected("boolean", b14);
    }

    public byte unpackByte() throws IOException {
        long j14;
        byte b14 = readByte();
        if (MessagePack.Code.isFixInt(b14)) {
            return b14;
        }
        switch (b14) {
            case -52:
                byte b15 = readByte();
                if (b15 >= 0) {
                    return b15;
                }
                throw overflowU8(b15);
            case -51:
                short s14 = readShort();
                if (s14 < 0 || s14 > 127) {
                    throw overflowU16(s14);
                }
                return (byte) s14;
            case -50:
                int i14 = readInt();
                if (i14 < 0 || i14 > 127) {
                    throw overflowU32(i14);
                }
                return (byte) i14;
            case -49:
                j14 = readLong();
                if (j14 < 0 || j14 > 127) {
                    throw overflowU64(j14);
                }
                break;
            case -48:
                return readByte();
            case -47:
                short s15 = readShort();
                if (s15 < -128 || s15 > 127) {
                    throw overflowI16(s15);
                }
                return (byte) s15;
            case -46:
                int i15 = readInt();
                if (i15 < -128 || i15 > 127) {
                    throw overflowI32(i15);
                }
                return (byte) i15;
            case -45:
                j14 = readLong();
                if (j14 < -128 || j14 > 127) {
                    throw overflowI64(j14);
                }
                break;
            default:
                throw unexpected("Integer", b14);
        }
        return (byte) j14;
    }

    public double unpackDouble() throws IOException {
        byte b14 = readByte();
        if (b14 == -54) {
            return readFloat();
        }
        if (b14 == -53) {
            return readDouble();
        }
        throw unexpected("Float", b14);
    }

    public ExtensionTypeHeader unpackExtensionTypeHeader() throws IOException {
        byte b14 = readByte();
        switch (b14) {
            case -57:
                MessageBuffer messageBufferPrepareNumberBuffer = prepareNumberBuffer(2);
                return new ExtensionTypeHeader(messageBufferPrepareNumberBuffer.getByte(this.nextReadPosition + 1), messageBufferPrepareNumberBuffer.getByte(this.nextReadPosition) & 255);
            case -56:
                MessageBuffer messageBufferPrepareNumberBuffer2 = prepareNumberBuffer(3);
                return new ExtensionTypeHeader(messageBufferPrepareNumberBuffer2.getByte(this.nextReadPosition + 2), messageBufferPrepareNumberBuffer2.getShort(this.nextReadPosition) & 65535);
            case -55:
                MessageBuffer messageBufferPrepareNumberBuffer3 = prepareNumberBuffer(5);
                int i14 = messageBufferPrepareNumberBuffer3.getInt(this.nextReadPosition);
                if (i14 >= 0) {
                    return new ExtensionTypeHeader(messageBufferPrepareNumberBuffer3.getByte(this.nextReadPosition + 4), i14);
                }
                throw overflowU32Size(i14);
            default:
                switch (b14) {
                    case -44:
                        return new ExtensionTypeHeader(readByte(), 1);
                    case -43:
                        return new ExtensionTypeHeader(readByte(), 2);
                    case -42:
                        return new ExtensionTypeHeader(readByte(), 4);
                    case -41:
                        return new ExtensionTypeHeader(readByte(), 8);
                    case -40:
                        return new ExtensionTypeHeader(readByte(), 16);
                    default:
                        throw unexpected("Ext", b14);
                }
        }
    }

    public float unpackFloat() throws IOException {
        byte b14 = readByte();
        if (b14 == -54) {
            return readFloat();
        }
        if (b14 == -53) {
            return (float) readDouble();
        }
        throw unexpected("Float", b14);
    }

    public int unpackInt() throws IOException {
        byte b14 = readByte();
        if (MessagePack.Code.isFixInt(b14)) {
            return b14;
        }
        switch (b14) {
            case -52:
                return readByte() & 255;
            case -51:
                return readShort() & 65535;
            case -50:
                int i14 = readInt();
                if (i14 >= 0) {
                    return i14;
                }
                throw overflowU32(i14);
            case -49:
                long j14 = readLong();
                if (j14 < 0 || j14 > 2147483647L) {
                    throw overflowU64(j14);
                }
                return (int) j14;
            case -48:
                return readByte();
            case -47:
                return readShort();
            case -46:
                return readInt();
            case -45:
                long j15 = readLong();
                if (j15 < -2147483648L || j15 > 2147483647L) {
                    throw overflowI64(j15);
                }
                return (int) j15;
            default:
                throw unexpected("Integer", b14);
        }
    }

    public long unpackLong() throws IOException {
        byte b14 = readByte();
        if (MessagePack.Code.isFixInt(b14)) {
            return b14;
        }
        switch (b14) {
            case -52:
                return readByte() & 255;
            case -51:
                return readShort() & 65535;
            case -50:
                int i14 = readInt();
                return i14 < 0 ? (i14 & Integer.MAX_VALUE) + 2147483648L : i14;
            case -49:
                long j14 = readLong();
                if (j14 >= 0) {
                    return j14;
                }
                throw overflowU64(j14);
            case -48:
                return readByte();
            case -47:
                return readShort();
            case -46:
                return readInt();
            case -45:
                return readLong();
            default:
                throw unexpected("Integer", b14);
        }
    }

    public int unpackMapHeader() throws IOException {
        byte b14 = readByte();
        if (MessagePack.Code.isFixedMap(b14)) {
            return b14 & 15;
        }
        if (b14 == -34) {
            return readNextLength16();
        }
        if (b14 == -33) {
            return readNextLength32();
        }
        throw unexpected("Map", b14);
    }

    public void unpackNil() throws IOException {
        byte b14 = readByte();
        if (b14 != -64) {
            throw unexpected("Nil", b14);
        }
    }

    public int unpackRawStringHeader() throws IOException {
        int iTryReadBinaryHeader;
        byte b14 = readByte();
        if (MessagePack.Code.isFixedRaw(b14)) {
            return b14 & 31;
        }
        int iTryReadStringHeader = tryReadStringHeader(b14);
        if (iTryReadStringHeader >= 0) {
            return iTryReadStringHeader;
        }
        if (!this.allowReadingBinaryAsString || (iTryReadBinaryHeader = tryReadBinaryHeader(b14)) < 0) {
            throw unexpected("String", b14);
        }
        return iTryReadBinaryHeader;
    }

    public short unpackShort() throws IOException {
        int i14;
        long j14;
        byte b14 = readByte();
        if (MessagePack.Code.isFixInt(b14)) {
            return b14;
        }
        switch (b14) {
            case -52:
                i14 = readByte() & 255;
                return (short) i14;
            case -51:
                short s14 = readShort();
                if (s14 >= 0) {
                    return s14;
                }
                throw overflowU16(s14);
            case -50:
                int i15 = readInt();
                if (i15 < 0 || i15 > 32767) {
                    throw overflowU32(i15);
                }
                return (short) i15;
            case -49:
                j14 = readLong();
                if (j14 < 0 || j14 > 32767) {
                    throw overflowU64(j14);
                }
                i14 = (int) j14;
                return (short) i14;
            case -48:
                i14 = readByte();
                return (short) i14;
            case -47:
                return readShort();
            case -46:
                int i16 = readInt();
                if (i16 < -32768 || i16 > 32767) {
                    throw overflowI32(i16);
                }
                return (short) i16;
            case -45:
                j14 = readLong();
                if (j14 < -32768 || j14 > 32767) {
                    throw overflowI64(j14);
                }
                i14 = (int) j14;
                return (short) i14;
            default:
                throw unexpected("Integer", b14);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x011c, code lost:
    
        return r8.decodeStringBuffer.toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String unpackString() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.msgpack.core.MessageUnpacker.unpackString():java.lang.String");
    }

    public InterfaceC61555o unpackValue() throws IOException {
        MessageFormat nextFormat = getNextFormat();
        int i14 = 0;
        switch (C582971.$SwitchMap$org$msgpack$value$ValueType[nextFormat.getValueType().ordinal()]) {
            case 1:
                readByte();
                return C61562v.m192265i();
            case 2:
                return C61562v.m192259c(unpackBoolean());
            case 3:
                return C582971.$SwitchMap$org$msgpack$core$MessageFormat[nextFormat.ordinal()] != 16 ? C61562v.m192262f(unpackLong()) : C61562v.m192263g(unpackBigInteger());
            case 4:
                return C61562v.m192261e(unpackDouble());
            case 5:
                return C61562v.m192267k(readPayload(unpackRawStringHeader()), true);
            case 6:
                return C61562v.m192258b(readPayload(unpackBinaryHeader()), true);
            case 7:
                int iUnpackArrayHeader = unpackArrayHeader();
                InterfaceC61561u[] interfaceC61561uArr = new InterfaceC61561u[iUnpackArrayHeader];
                while (i14 < iUnpackArrayHeader) {
                    interfaceC61561uArr[i14] = unpackValue();
                    i14++;
                }
                return C61562v.m192257a(interfaceC61561uArr, true);
            case 8:
                int iUnpackMapHeader = unpackMapHeader() * 2;
                InterfaceC61561u[] interfaceC61561uArr2 = new InterfaceC61561u[iUnpackMapHeader];
                while (i14 < iUnpackMapHeader) {
                    interfaceC61561uArr2[i14] = unpackValue();
                    interfaceC61561uArr2[i14 + 1] = unpackValue();
                    i14 += 2;
                }
                return C61562v.m192264h(interfaceC61561uArr2, true);
            case 9:
                ExtensionTypeHeader extensionTypeHeaderUnpackExtensionTypeHeader = unpackExtensionTypeHeader();
                return C61562v.m192260d(extensionTypeHeaderUnpackExtensionTypeHeader.getType(), readPayload(extensionTypeHeaderUnpackExtensionTypeHeader.getLength()));
            default:
                throw new MessageNeverUsedFormatException("Unknown value type");
        }
    }

    public void skipValue(int i14) throws IOException {
        int nextLength16;
        int nextLength162;
        while (i14 > 0) {
            byte b14 = readByte();
            switch (C582971.$SwitchMap$org$msgpack$core$MessageFormat[MessageFormat.valueOf(b14).ordinal()]) {
                case 5:
                    nextLength16 = b14 & 15;
                    nextLength162 = nextLength16 * 2;
                    i14 += nextLength162;
                    i14--;
                case 6:
                    nextLength162 = b14 & 15;
                    i14 += nextLength162;
                    i14--;
                case 7:
                    skipPayload(b14 & 31);
                    i14--;
                case 8:
                case 9:
                    skipPayload(1);
                    i14--;
                case 10:
                case 11:
                    skipPayload(2);
                    i14--;
                case 12:
                case 13:
                case 14:
                    skipPayload(4);
                    i14--;
                case 15:
                case 16:
                case 17:
                    skipPayload(8);
                    i14--;
                case 18:
                case 19:
                    skipPayload(readNextLength8());
                    i14--;
                case 20:
                case 21:
                    skipPayload(readNextLength16());
                    i14--;
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                    skipPayload(readNextLength32());
                    i14--;
                case 24:
                    skipPayload(2);
                    i14--;
                case 25:
                    skipPayload(3);
                    i14--;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    skipPayload(5);
                    i14--;
                case 27:
                    skipPayload(9);
                    i14--;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    skipPayload(17);
                    i14--;
                case 29:
                    skipPayload(readNextLength8() + 1);
                    i14--;
                case 30:
                    skipPayload(readNextLength16() + 1);
                    i14--;
                case 31:
                    skipPayload(readNextLength32() + 1);
                    i14--;
                case 32:
                    nextLength162 = readNextLength16();
                    i14 += nextLength162;
                    i14--;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    nextLength162 = readNextLength32();
                    i14 += nextLength162;
                    i14--;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    nextLength16 = readNextLength16();
                    nextLength162 = nextLength16 * 2;
                    i14 += nextLength162;
                    i14--;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    nextLength16 = readNextLength32();
                    nextLength162 = nextLength16 * 2;
                    i14 += nextLength162;
                    i14--;
                case 36:
                    throw new MessageNeverUsedFormatException("Encountered 0xC1 \"NEVER_USED\" byte");
                default:
                    i14--;
            }
        }
    }

    public void readPayload(byte[] bArr) throws IOException {
        readPayload(bArr, 0, bArr.length);
    }

    public byte[] readPayload(int i14) throws IOException {
        byte[] bArr = new byte[i14];
        readPayload(bArr);
        return bArr;
    }

    public void readPayload(byte[] bArr, int i14, int i15) throws IOException {
        readPayload(ByteBuffer.wrap(bArr, i14, i15));
    }

    public C61564x unpackValue(C61564x c61564x) throws IOException {
        MessageFormat nextFormat = getNextFormat();
        int i14 = 0;
        switch (C582971.$SwitchMap$org$msgpack$value$ValueType[nextFormat.getValueType().ordinal()]) {
            case 1:
                readByte();
                throw null;
            case 2:
                unpackBoolean();
                throw null;
            case 3:
                if (C582971.$SwitchMap$org$msgpack$core$MessageFormat[nextFormat.ordinal()] != 16) {
                    unpackLong();
                    throw null;
                }
                unpackBigInteger();
                throw null;
            case 4:
                unpackDouble();
                throw null;
            case 5:
                readPayload(unpackRawStringHeader());
                throw null;
            case 6:
                readPayload(unpackBinaryHeader());
                throw null;
            case 7:
                int iUnpackArrayHeader = unpackArrayHeader();
                ArrayList arrayList = new ArrayList(iUnpackArrayHeader);
                while (i14 < iUnpackArrayHeader) {
                    arrayList.add(unpackValue());
                    i14++;
                }
                throw null;
            case 8:
                int iUnpackMapHeader = unpackMapHeader();
                HashMap map = new HashMap();
                while (i14 < iUnpackMapHeader) {
                    map.put(unpackValue(), unpackValue());
                    i14++;
                }
                throw null;
            case 9:
                ExtensionTypeHeader extensionTypeHeaderUnpackExtensionTypeHeader = unpackExtensionTypeHeader();
                extensionTypeHeaderUnpackExtensionTypeHeader.getType();
                readPayload(extensionTypeHeaderUnpackExtensionTypeHeader.getLength());
                throw null;
            default:
                throw new MessageFormatException("Unknown value type");
        }
    }
}
