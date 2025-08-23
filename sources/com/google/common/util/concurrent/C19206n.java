package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* compiled from: LazyLogger.java */
/* renamed from: com.google.common.util.concurrent.n */
/* loaded from: classes10.dex */
public final class C19206n {

    /* renamed from: a */
    public final Object f63409a = new Object();

    /* renamed from: b */
    public final String f63410b;

    /* renamed from: c */
    public volatile Logger f63411c;

    public C19206n(Class<?> cls) {
        this.f63410b = cls.getName();
    }

    /* renamed from: a */
    public Logger m52276a() {
        Logger logger = this.f63411c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f63409a) {
            try {
                Logger logger2 = this.f63411c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f63410b);
                this.f63411c = logger3;
                return logger3;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
