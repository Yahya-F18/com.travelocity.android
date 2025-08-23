package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* compiled from: R8$$SyntheticClass */
/* renamed from: com.google.common.util.concurrent.c */
/* loaded from: classes10.dex */
public final /* synthetic */ class C19195c {
    /* renamed from: a */
    public static /* synthetic */ boolean m52258a(Unsafe unsafe, Object obj, long j14, Object obj2, Object obj3) {
        while (!unsafe.compareAndSwapObject(obj, j14, obj2, obj3)) {
            if (unsafe.getObject(obj, j14) != obj2) {
                return false;
            }
        }
        return true;
    }
}
