package androidx.datastore.preferences.protobuf;

/* compiled from: ExtensionSchemas.java */
/* renamed from: androidx.datastore.preferences.protobuf.r */
/* loaded from: classes.dex */
public final class C3916r {

    /* renamed from: a */
    public static final AbstractC3910p<?> f21699a = new C3913q();

    /* renamed from: b */
    public static final AbstractC3910p<?> f21700b = m17711c();

    /* renamed from: a */
    public static AbstractC3910p<?> m17709a() {
        AbstractC3910p<?> abstractC3910p = f21700b;
        if (abstractC3910p != null) {
            return abstractC3910p;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* renamed from: b */
    public static AbstractC3910p<?> m17710b() {
        return f21699a;
    }

    /* renamed from: c */
    public static AbstractC3910p<?> m17711c() {
        try {
            return (AbstractC3910p) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
