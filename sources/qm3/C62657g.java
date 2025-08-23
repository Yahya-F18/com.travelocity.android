package qm3;

import mm3.C52609q;

/* compiled from: Longs.java */
/* renamed from: qm3.g */
/* loaded from: classes10.dex */
public final class C62657g {
    /* renamed from: a */
    public static int m194991a(long j14) {
        return (int) (j14 ^ (j14 >>> 32));
    }

    /* renamed from: b */
    public static long m194992b(long... jArr) {
        C52609q.m165283d(jArr.length > 0);
        long j14 = jArr[0];
        for (int i14 = 1; i14 < jArr.length; i14++) {
            long j15 = jArr[i14];
            if (j15 > j14) {
                j14 = j15;
            }
        }
        return j14;
    }
}
