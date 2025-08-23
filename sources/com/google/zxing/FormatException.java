package com.google.zxing;

/* loaded from: classes11.dex */
public final class FormatException extends ReaderException {

    /* renamed from: f */
    public static final FormatException f64762f;

    static {
        FormatException formatException = new FormatException();
        f64762f = formatException;
        formatException.setStackTrace(ReaderException.f64765e);
    }

    private FormatException() {
    }

    /* renamed from: a */
    public static FormatException m55072a() {
        return ReaderException.f64764d ? new FormatException() : f64762f;
    }
}
