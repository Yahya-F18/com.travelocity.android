package com.squareup.okhttp.internal.http;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public final class RouteException extends Exception {

    /* renamed from: e */
    public static final Method f69705e;

    /* renamed from: d */
    public IOException f69706d;

    static {
        Method declaredMethod;
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            declaredMethod = null;
        }
        f69705e = declaredMethod;
    }

    public RouteException(IOException iOException) {
        super(iOException);
        this.f69706d = iOException;
    }

    /* renamed from: a */
    public void m59090a(IOException iOException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m59091b(iOException, this.f69706d);
        this.f69706d = iOException;
    }

    /* renamed from: b */
    public final void m59091b(IOException iOException, IOException iOException2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = f69705e;
        if (method != null) {
            try {
                method.invoke(iOException, iOException2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    /* renamed from: c */
    public IOException m59092c() {
        return this.f69706d;
    }
}
