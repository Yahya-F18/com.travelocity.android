package org.msgpack.core;

/* loaded from: classes11.dex */
public class MessageSizeException extends MessagePackException {
    private final long size;

    public MessageSizeException(long j14) {
        this.size = j14;
    }

    public long getSize() {
        return this.size;
    }

    public MessageSizeException(String str, long j14) {
        super(str);
        this.size = j14;
    }
}
