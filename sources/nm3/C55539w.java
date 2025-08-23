package nm3;

import mm3.C52609q;

/* compiled from: CollectPreconditions.java */
/* renamed from: nm3.w */
/* loaded from: classes10.dex */
public final class C55539w {
    /* renamed from: a */
    public static void m173096a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* renamed from: b */
    public static int m173097b(int i14, String str) {
        if (i14 >= 0) {
            return i14;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i14);
    }

    /* renamed from: c */
    public static void m173098c(boolean z14) {
        C52609q.m165303x(z14, "no calls to next() since the last call to remove()");
    }
}
