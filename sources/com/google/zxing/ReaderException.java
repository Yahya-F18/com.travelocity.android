package com.google.zxing;

/* loaded from: classes11.dex */
public abstract class ReaderException extends Exception {

    /* renamed from: d */
    public static final boolean f64764d;

    /* renamed from: e */
    public static final StackTraceElement[] f64765e;

    static {
        f64764d = System.getProperty("surefire.test.class.path") != null;
        f64765e = new StackTraceElement[0];
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
