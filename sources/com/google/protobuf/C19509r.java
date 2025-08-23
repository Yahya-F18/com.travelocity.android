package com.google.protobuf;

/* compiled from: ExtensionSchemas.java */
/* renamed from: com.google.protobuf.r */
/* loaded from: classes11.dex */
public final class C19509r {

    /* renamed from: a */
    public static final AbstractC19503p<?> f64558a = new C19506q();

    /* renamed from: b */
    public static final AbstractC19503p<?> f64559b = m54749c();

    /* renamed from: a */
    public static AbstractC19503p<?> m54747a() {
        AbstractC19503p<?> abstractC19503p = f64559b;
        if (abstractC19503p != null) {
            return abstractC19503p;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* renamed from: b */
    public static AbstractC19503p<?> m54748b() {
        return f64558a;
    }

    /* renamed from: c */
    public static AbstractC19503p<?> m54749c() {
        try {
            return (AbstractC19503p) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
