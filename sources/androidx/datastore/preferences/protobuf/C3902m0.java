package androidx.datastore.preferences.protobuf;

/* compiled from: MapFieldSchemas.java */
/* renamed from: androidx.datastore.preferences.protobuf.m0 */
/* loaded from: classes.dex */
public final class C3902m0 {

    /* renamed from: a */
    public static final InterfaceC3896k0 f21620a = m17560c();

    /* renamed from: b */
    public static final InterfaceC3896k0 f21621b = new C3899l0();

    /* renamed from: a */
    public static InterfaceC3896k0 m17558a() {
        return f21620a;
    }

    /* renamed from: b */
    public static InterfaceC3896k0 m17559b() {
        return f21621b;
    }

    /* renamed from: c */
    public static InterfaceC3896k0 m17560c() {
        try {
            return (InterfaceC3896k0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
