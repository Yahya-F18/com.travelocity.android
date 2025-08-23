package org.msgpack.core;

/* loaded from: classes11.dex */
public class MessagePackException extends RuntimeException {
    public static final IllegalStateException UNREACHABLE = new IllegalStateException("Cannot reach here");

    public MessagePackException() {
    }

    public static UnsupportedOperationException UNSUPPORTED(String str) {
        return new UnsupportedOperationException(str);
    }

    public MessagePackException(String str) {
        super(str);
    }

    public MessagePackException(String str, Throwable th4) {
        super(str, th4);
    }

    public MessagePackException(Throwable th4) {
        super(th4);
    }
}
