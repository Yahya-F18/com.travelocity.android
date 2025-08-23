package androidx.datastore.preferences.protobuf;

/* compiled from: ExtensionRegistryFactory.java */
/* renamed from: androidx.datastore.preferences.protobuf.n */
/* loaded from: classes.dex */
public final class C3904n {

    /* renamed from: a */
    public static final Class<?> f21622a = m17579c();

    /* renamed from: a */
    public static C3907o m17577a() {
        if (f21622a != null) {
            try {
                return m17578b("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return C3907o.f21632e;
    }

    /* renamed from: b */
    public static final C3907o m17578b(String str) throws Exception {
        return (C3907o) f21622a.getDeclaredMethod(str, null).invoke(null, null);
    }

    /* renamed from: c */
    public static Class<?> m17579c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
