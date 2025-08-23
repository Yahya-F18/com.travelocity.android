package org.msgpack.core.buffer;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import org.msgpack.core.Preconditions;
import sun.misc.Unsafe;

/* loaded from: classes11.dex */
public class MessageBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int ARRAY_BYTE_BASE_OFFSET;
    private static final String BIGENDIAN_MESSAGE_BUFFER = "org.msgpack.core.buffer.MessageBufferBE";
    private static final String DEFAULT_MESSAGE_BUFFER = "org.msgpack.core.buffer.MessageBuffer";
    private static final String UNIVERSAL_MESSAGE_BUFFER = "org.msgpack.core.buffer.MessageBufferU";
    static final boolean isUniversalBuffer;
    private static final Constructor<?> mbArrConstructor;
    private static final Constructor<?> mbBBConstructor;
    static final Unsafe unsafe;
    protected final long address;
    protected final Object base;
    protected final ByteBuffer reference;
    protected final int size;

    /* JADX WARN: Can't wrap try/catch for region: R(16:81|3|4|(4:(16:85|6|(1:11)|79|19|20|22|(1:24)(1:25)|26|(1:32)|(3:34|90|(2:36|(1:38)(2:39|40))(2:45|46))|47|(3:50|(1:52)|53)|83|54|91)|83|54|91)|18|79|19|20|22|(0)(0)|26|(0)|32|(0)|47|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085 A[Catch: all -> 0x003c, Exception -> 0x003f, TRY_LEAVE, TryCatch #3 {Exception -> 0x003f, blocks: (B:3:0x0013, B:6:0x0022, B:22:0x0051, B:26:0x006c, B:34:0x0085, B:17:0x0043), top: B:81:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    static {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.msgpack.core.buffer.MessageBuffer.<clinit>():void");
    }

    public MessageBuffer(byte[] bArr, int i14, int i15) {
        this.base = bArr;
        this.address = ARRAY_BYTE_BASE_OFFSET + i14;
        this.size = i15;
        this.reference = null;
    }

    public static MessageBuffer allocate(int i14) {
        if (i14 >= 0) {
            return wrap(new byte[i14]);
        }
        throw new IllegalArgumentException("size must not be negative");
    }

    private static MessageBuffer newInstance(Constructor<?> constructor, Object... objArr) {
        try {
            return (MessageBuffer) constructor.newInstance(objArr);
        } catch (IllegalAccessException e14) {
            throw new IllegalStateException(e14);
        } catch (InstantiationException e15) {
            throw new IllegalStateException(e15);
        } catch (InvocationTargetException e16) {
            if (e16.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e16.getCause());
            }
            if (e16.getCause() instanceof Error) {
                throw ((Error) e16.getCause());
            }
            throw new IllegalStateException(e16.getCause());
        }
    }

    private static MessageBuffer newMessageBuffer(byte[] bArr, int i14, int i15) {
        Preconditions.checkNotNull(bArr);
        return newInstance(mbArrConstructor, bArr, Integer.valueOf(i14), Integer.valueOf(i15));
    }

    public static void releaseBuffer(MessageBuffer messageBuffer) {
        if (isUniversalBuffer || messageBuffer.hasArray()) {
            return;
        }
        if (DirectBufferAccess.isDirectByteBufferInstance(messageBuffer.reference)) {
            DirectBufferAccess.clean(messageBuffer.reference);
        } else {
            unsafe.freeMemory(messageBuffer.address);
        }
    }

    public static MessageBuffer wrap(byte[] bArr) {
        return newMessageBuffer(bArr, 0, bArr.length);
    }

    public byte[] array() {
        return (byte[]) this.base;
    }

    public int arrayOffset() {
        return ((int) this.address) - ARRAY_BYTE_BASE_OFFSET;
    }

    public void copyTo(int i14, MessageBuffer messageBuffer, int i15, int i16) {
        unsafe.copyMemory(this.base, this.address + i14, messageBuffer.base, messageBuffer.address + i15, i16);
    }

    public boolean getBoolean(int i14) {
        return unsafe.getBoolean(this.base, this.address + i14);
    }

    public byte getByte(int i14) {
        return unsafe.getByte(this.base, this.address + i14);
    }

    public void getBytes(int i14, byte[] bArr, int i15, int i16) {
        unsafe.copyMemory(this.base, this.address + i14, bArr, ARRAY_BYTE_BASE_OFFSET + i15, i16);
    }

    public double getDouble(int i14) {
        return Double.longBitsToDouble(getLong(i14));
    }

    public float getFloat(int i14) {
        return Float.intBitsToFloat(getInt(i14));
    }

    public int getInt(int i14) {
        return Integer.reverseBytes(unsafe.getInt(this.base, this.address + i14));
    }

    public long getLong(int i14) {
        return Long.reverseBytes(unsafe.getLong(this.base, this.address + i14));
    }

    public short getShort(int i14) {
        return Short.reverseBytes(unsafe.getShort(this.base, this.address + i14));
    }

    public boolean hasArray() {
        return this.base != null;
    }

    public void putBoolean(int i14, boolean z14) {
        unsafe.putBoolean(this.base, this.address + i14, z14);
    }

    public void putByte(int i14, byte b14) {
        unsafe.putByte(this.base, this.address + i14, b14);
    }

    public void putByteBuffer(int i14, ByteBuffer byteBuffer, int i15) {
        if (byteBuffer.isDirect()) {
            unsafe.copyMemory((Object) null, DirectBufferAccess.getAddress(byteBuffer) + byteBuffer.position(), this.base, this.address + i14, i15);
            byteBuffer.position(byteBuffer.position() + i15);
            return;
        }
        if (byteBuffer.hasArray()) {
            unsafe.copyMemory(byteBuffer.array(), ARRAY_BYTE_BASE_OFFSET + byteBuffer.position(), this.base, this.address + i14, i15);
            byteBuffer.position(byteBuffer.position() + i15);
        } else {
            if (hasArray()) {
                byteBuffer.get((byte[]) this.base, i14, i15);
                return;
            }
            for (int i16 = 0; i16 < i15; i16++) {
                unsafe.putByte(this.base, this.address + i14, byteBuffer.get());
            }
        }
    }

    public void putBytes(int i14, byte[] bArr, int i15, int i16) {
        unsafe.copyMemory(bArr, ARRAY_BYTE_BASE_OFFSET + i15, this.base, this.address + i14, i16);
    }

    public void putDouble(int i14, double d14) {
        putLong(i14, Double.doubleToRawLongBits(d14));
    }

    public void putFloat(int i14, float f14) {
        putInt(i14, Float.floatToRawIntBits(f14));
    }

    public void putInt(int i14, int i15) {
        unsafe.putInt(this.base, this.address + i14, Integer.reverseBytes(i15));
    }

    public void putLong(int i14, long j14) {
        unsafe.putLong(this.base, this.address + i14, Long.reverseBytes(j14));
    }

    public void putMessageBuffer(int i14, MessageBuffer messageBuffer, int i15, int i16) {
        unsafe.copyMemory(messageBuffer.base, messageBuffer.address + i15, this.base, this.address + i14, i16);
    }

    public void putShort(int i14, short s14) {
        unsafe.putShort(this.base, this.address + i14, Short.reverseBytes(s14));
    }

    public int size() {
        return this.size;
    }

    public MessageBuffer slice(int i14, int i15) {
        if (i14 == 0 && i15 == size()) {
            return this;
        }
        Preconditions.checkArgument(i14 + i15 <= size());
        return new MessageBuffer(this.base, this.address + i14, i15);
    }

    public ByteBuffer sliceAsByteBuffer(int i14, int i15) {
        return hasArray() ? ByteBuffer.wrap((byte[]) this.base, (int) ((this.address - ARRAY_BYTE_BASE_OFFSET) + i14), i15) : DirectBufferAccess.newByteBuffer(this.address, i14, i15, this.reference);
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        unsafe.copyMemory(this.base, this.address, bArr, ARRAY_BYTE_BASE_OFFSET, size());
        return bArr;
    }

    public String toHexString(int i14, int i15) {
        StringBuilder sb4 = new StringBuilder();
        for (int i16 = i14; i16 < i15; i16++) {
            if (i16 != i14) {
                sb4.append(" ");
            }
            sb4.append(String.format("%02x", Byte.valueOf(getByte(i16))));
        }
        return sb4.toString();
    }

    public static MessageBuffer wrap(byte[] bArr, int i14, int i15) {
        return newMessageBuffer(bArr, i14, i15);
    }

    public void getBytes(int i14, int i15, ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() < i15) {
            throw new BufferOverflowException();
        }
        byteBuffer.put(sliceAsByteBuffer(i14, i15));
    }

    private static MessageBuffer newMessageBuffer(ByteBuffer byteBuffer) {
        Preconditions.checkNotNull(byteBuffer);
        return newInstance(mbBBConstructor, byteBuffer);
    }

    public static MessageBuffer wrap(ByteBuffer byteBuffer) {
        return newMessageBuffer(byteBuffer);
    }

    public ByteBuffer sliceAsByteBuffer() {
        return sliceAsByteBuffer(0, size());
    }

    public MessageBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            if (!isUniversalBuffer) {
                this.base = null;
                this.address = DirectBufferAccess.getAddress(byteBuffer) + byteBuffer.position();
                this.size = byteBuffer.remaining();
                this.reference = byteBuffer;
                return;
            }
            throw new UnsupportedOperationException("Cannot create MessageBuffer from a DirectBuffer on this platform");
        }
        if (byteBuffer.hasArray()) {
            this.base = byteBuffer.array();
            this.address = ARRAY_BYTE_BASE_OFFSET + byteBuffer.arrayOffset() + byteBuffer.position();
            this.size = byteBuffer.remaining();
            this.reference = null;
            return;
        }
        throw new IllegalArgumentException("Only the array-backed ByteBuffer or DirectBuffer is supported");
    }

    public MessageBuffer(Object obj, long j14, int i14) {
        this.base = obj;
        this.address = j14;
        this.size = i14;
        this.reference = null;
    }
}
