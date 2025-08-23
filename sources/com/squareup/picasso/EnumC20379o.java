package com.squareup.picasso;

/* compiled from: MemoryPolicy.java */
/* renamed from: com.squareup.picasso.o */
/* loaded from: classes11.dex */
public enum EnumC20379o {
    NO_CACHE(1),
    NO_STORE(2);


    /* renamed from: d */
    public final int f69817d;

    EnumC20379o(int i14) {
        this.f69817d = i14;
    }

    /* renamed from: a */
    public static boolean m59216a(int i14) {
        return (i14 & NO_CACHE.f69817d) == 0;
    }

    /* renamed from: b */
    public static boolean m59217b(int i14) {
        return (i14 & NO_STORE.f69817d) == 0;
    }
}
