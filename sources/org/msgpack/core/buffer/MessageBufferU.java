package org.msgpack.core.buffer;

import java.nio.ByteBuffer;
import org.msgpack.core.Preconditions;

/* loaded from: classes11.dex */
public class MessageBufferU extends MessageBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final ByteBuffer wrap;

    public MessageBufferU(byte[] bArr, int i14, int i15) {
        super(bArr, i14, i15);
        this.wrap = ByteBuffer.wrap(bArr, i14, i15).slice();
    }

    private void resetBufferPosition() {
        this.wrap.position(0);
        this.wrap.limit(this.size);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void copyTo(int i14, MessageBuffer messageBuffer, int i15, int i16) {
        try {
            this.wrap.position(i14);
            messageBuffer.putByteBuffer(i15, this.wrap, i16);
        } finally {
            resetBufferPosition();
        }
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public boolean getBoolean(int i14) {
        return this.wrap.get(i14) != 0;
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public byte getByte(int i14) {
        return this.wrap.get(i14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void getBytes(int i14, int i15, ByteBuffer byteBuffer) {
        try {
            this.wrap.position(i14);
            this.wrap.limit(i14 + i15);
            byteBuffer.put(this.wrap);
        } finally {
            resetBufferPosition();
        }
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public double getDouble(int i14) {
        return this.wrap.getDouble(i14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public float getFloat(int i14) {
        return this.wrap.getFloat(i14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public int getInt(int i14) {
        return this.wrap.getInt(i14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public long getLong(int i14) {
        return this.wrap.getLong(i14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public short getShort(int i14) {
        return this.wrap.getShort(i14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putBoolean(int i14, boolean z14) {
        this.wrap.put(i14, z14 ? (byte) 1 : (byte) 0);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putByte(int i14, byte b14) {
        this.wrap.put(i14, b14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putByteBuffer(int i14, ByteBuffer byteBuffer, int i15) {
        if (byteBuffer.hasArray()) {
            putBytes(i14, byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), i15);
            byteBuffer.position(byteBuffer.position() + i15);
            return;
        }
        int iLimit = byteBuffer.limit();
        try {
            byteBuffer.limit(byteBuffer.position() + i15);
            this.wrap.position(i14);
            this.wrap.put(byteBuffer);
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putBytes(int i14, byte[] bArr, int i15, int i16) {
        try {
            this.wrap.position(i14);
            this.wrap.put(bArr, i15, i16);
        } finally {
            resetBufferPosition();
        }
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putDouble(int i14, double d14) {
        this.wrap.putDouble(i14, d14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putFloat(int i14, float f14) {
        this.wrap.putFloat(i14, f14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putInt(int i14, int i15) {
        this.wrap.putInt(i14, i15);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putLong(int i14, long j14) {
        this.wrap.putLong(i14, j14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putMessageBuffer(int i14, MessageBuffer messageBuffer, int i15, int i16) {
        putBytes(i14, messageBuffer.toByteArray(), i15, i16);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void putShort(int i14, short s14) {
        this.wrap.putShort(i14, s14);
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public ByteBuffer sliceAsByteBuffer(int i14, int i15) {
        try {
            this.wrap.position(i14);
            this.wrap.limit(i14 + i15);
            return this.wrap.slice();
        } finally {
            resetBufferPosition();
        }
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public byte[] toByteArray() {
        int size = size();
        byte[] bArr = new byte[size];
        getBytes(0, bArr, 0, size);
        return bArr;
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public MessageBufferU slice(int i14, int i15) {
        if (i14 == 0 && i15 == size()) {
            return this;
        }
        int i16 = i14 + i15;
        Preconditions.checkArgument(i16 <= size());
        try {
            this.wrap.position(i14);
            this.wrap.limit(i16);
            return new MessageBufferU(this.base, i14 + this.address, i15, this.wrap.slice());
        } finally {
            resetBufferPosition();
        }
    }

    public MessageBufferU(ByteBuffer byteBuffer) {
        super(byteBuffer);
        this.wrap = byteBuffer.slice();
    }

    private MessageBufferU(Object obj, long j14, int i14, ByteBuffer byteBuffer) {
        super(obj, j14, i14);
        this.wrap = byteBuffer;
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public void getBytes(int i14, byte[] bArr, int i15, int i16) {
        try {
            this.wrap.position(i14);
            this.wrap.get(bArr, i15, i16);
        } finally {
            resetBufferPosition();
        }
    }

    @Override // org.msgpack.core.buffer.MessageBuffer
    public ByteBuffer sliceAsByteBuffer() {
        return sliceAsByteBuffer(0, this.size);
    }
}
