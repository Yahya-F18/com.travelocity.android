package org.java_websocket.exceptions;

/* loaded from: classes11.dex */
public class InvalidDataException extends Exception {
    private static final long serialVersionUID = 3731842424390998726L;

    /* renamed from: d */
    public final int f231923d;

    public InvalidDataException(int i14) {
        this.f231923d = i14;
    }

    /* renamed from: a */
    public int m182410a() {
        return this.f231923d;
    }

    public InvalidDataException(int i14, String str) {
        super(str);
        this.f231923d = i14;
    }

    public InvalidDataException(int i14, Throwable th4) {
        super(th4);
        this.f231923d = i14;
    }
}
