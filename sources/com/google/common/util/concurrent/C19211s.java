package com.google.common.util.concurrent;

import mm3.C52609q;

/* compiled from: Platform.java */
/* renamed from: com.google.common.util.concurrent.s */
/* loaded from: classes10.dex */
public final class C19211s {
    /* renamed from: a */
    public static boolean m52282a(Throwable th4, Class<? extends Throwable> cls) {
        return cls.isInstance(th4);
    }

    /* renamed from: b */
    public static void m52283b(Throwable th4) {
        C52609q.m165296q(th4);
        if (th4 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
