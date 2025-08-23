package com.google.common.util.concurrent;

import java.util.concurrent.locks.LockSupport;

/* compiled from: OverflowAvoidingLockSupport.java */
/* renamed from: com.google.common.util.concurrent.r */
/* loaded from: classes10.dex */
public final class C19210r {
    /* renamed from: a */
    public static void m52281a(Object obj, long j14) {
        LockSupport.parkNanos(obj, Math.min(j14, 2147483647999999999L));
    }
}
