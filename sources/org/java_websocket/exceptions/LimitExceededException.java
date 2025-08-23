package org.java_websocket.exceptions;

/* loaded from: classes11.dex */
public class LimitExceededException extends InvalidDataException {
    private static final long serialVersionUID = 6908339749836826785L;

    /* renamed from: e */
    public final int f231924e;

    public LimitExceededException() {
        this(Integer.MAX_VALUE);
    }

    /* renamed from: b */
    public int m182411b() {
        return this.f231924e;
    }

    public LimitExceededException(int i14) {
        super(1009);
        this.f231924e = i14;
    }

    public LimitExceededException(String str, int i14) {
        super(1009, str);
        this.f231924e = i14;
    }

    public LimitExceededException(String str) {
        this(str, Integer.MAX_VALUE);
    }
}
