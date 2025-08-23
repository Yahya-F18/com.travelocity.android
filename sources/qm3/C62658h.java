package qm3;

import mm3.C52609q;

/* compiled from: UnsignedBytes.java */
/* renamed from: qm3.h */
/* loaded from: classes10.dex */
public final class C62658h {
    /* renamed from: a */
    public static byte m194993a(long j14) {
        C52609q.m165290k((j14 >> 8) == 0, "out of range: %s", j14);
        return (byte) j14;
    }

    /* renamed from: b */
    public static int m194994b(byte b14) {
        return b14 & 255;
    }
}
