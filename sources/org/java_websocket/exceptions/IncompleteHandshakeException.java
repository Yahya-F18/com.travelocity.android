package org.java_websocket.exceptions;

/* loaded from: classes11.dex */
public class IncompleteHandshakeException extends RuntimeException {
    private static final long serialVersionUID = 7906596804233893092L;

    /* renamed from: d */
    public final int f231922d;

    public IncompleteHandshakeException(int i14) {
        this.f231922d = i14;
    }

    /* renamed from: a */
    public int m182409a() {
        return this.f231922d;
    }

    public IncompleteHandshakeException() {
        this.f231922d = 0;
    }
}
