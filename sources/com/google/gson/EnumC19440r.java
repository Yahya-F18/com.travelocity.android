package com.google.gson;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LongSerializationPolicy.java */
/* renamed from: com.google.gson.r */
/* loaded from: classes10.dex */
public abstract class EnumC19440r {

    /* renamed from: d */
    public static final EnumC19440r f64294d;

    /* renamed from: e */
    public static final EnumC19440r f64295e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC19440r[] f64296f;

    /* compiled from: LongSerializationPolicy.java */
    /* renamed from: com.google.gson.r$a */
    public enum a extends EnumC19440r {
        public a(String str, int i14) {
            super(str, i14, null);
        }
    }

    static {
        a aVar = new a(OneKeyLoyaltyFragment.DEFAULT, 0);
        f64294d = aVar;
        EnumC19440r enumC19440r = new EnumC19440r("STRING", 1) { // from class: com.google.gson.r.b
            {
                a aVar2 = null;
            }
        };
        f64295e = enumC19440r;
        f64296f = new EnumC19440r[]{aVar, enumC19440r};
    }

    public EnumC19440r(String str, int i14) {
    }

    public static EnumC19440r valueOf(String str) {
        return (EnumC19440r) Enum.valueOf(EnumC19440r.class, str);
    }

    public static EnumC19440r[] values() {
        return (EnumC19440r[]) f64296f.clone();
    }

    public /* synthetic */ EnumC19440r(String str, int i14, a aVar) {
        this(str, i14);
    }
}
