package pt3;

import java.util.concurrent.atomic.AtomicLong;
import tt3.C74134a;

/* compiled from: BackpressureHelper.java */
/* renamed from: pt3.d */
/* loaded from: classes11.dex */
public final class C60980d {
    /* renamed from: a */
    public static long m190442a(AtomicLong atomicLong, long j14) {
        long j15;
        do {
            j15 = atomicLong.get();
            if (j15 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j15, m190443b(j15, j14)));
        return j15;
    }

    /* renamed from: b */
    public static long m190443b(long j14, long j15) {
        long j16 = j14 + j15;
        if (j16 < 0) {
            return Long.MAX_VALUE;
        }
        return j16;
    }

    /* renamed from: c */
    public static long m190444c(AtomicLong atomicLong, long j14) {
        long j15;
        long j16;
        do {
            j15 = atomicLong.get();
            if (j15 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j16 = j15 - j14;
            if (j16 < 0) {
                C74134a.m233755t(new IllegalStateException("More produced than requested: " + j16));
                j16 = 0L;
            }
        } while (!atomicLong.compareAndSet(j15, j16));
        return j16;
    }
}
