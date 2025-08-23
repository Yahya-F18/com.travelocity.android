package qm3;

import mm3.C52609q;

/* compiled from: Chars.java */
/* renamed from: qm3.b */
/* loaded from: classes10.dex */
public final class C62652b {
    /* renamed from: a */
    public static char m194973a(long j14) {
        char c14 = (char) j14;
        C52609q.m165290k(((long) c14) == j14, "Out of range: %s", j14);
        return c14;
    }

    /* renamed from: b */
    public static boolean m194974b(char[] cArr, char c14) {
        for (char c15 : cArr) {
            if (c15 == c14) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static char m194975c(byte b14, byte b15) {
        return (char) ((b14 << 8) | (b15 & 255));
    }
}
