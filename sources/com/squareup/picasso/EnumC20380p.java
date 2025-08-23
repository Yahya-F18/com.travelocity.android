package com.squareup.picasso;

/* compiled from: NetworkPolicy.java */
/* renamed from: com.squareup.picasso.p */
/* loaded from: classes11.dex */
public enum EnumC20380p {
    NO_CACHE(1),
    NO_STORE(2),
    OFFLINE(4);


    /* renamed from: d */
    public final int f69822d;

    EnumC20380p(int i14) {
        this.f69822d = i14;
    }

    /* renamed from: a */
    public static boolean m59218a(int i14) {
        return (i14 & OFFLINE.f69822d) != 0;
    }

    /* renamed from: b */
    public static boolean m59219b(int i14) {
        return (i14 & NO_CACHE.f69822d) == 0;
    }

    /* renamed from: i */
    public static boolean m59220i(int i14) {
        return (i14 & NO_STORE.f69822d) == 0;
    }
}
