package androidx.datastore.preferences.protobuf;

/* compiled from: NewInstanceSchemas.java */
/* renamed from: androidx.datastore.preferences.protobuf.w0 */
/* loaded from: classes.dex */
public final class C3928w0 {

    /* renamed from: a */
    public static final InterfaceC3924u0 f21804a = m17829c();

    /* renamed from: b */
    public static final InterfaceC3924u0 f21805b = new C3926v0();

    /* renamed from: a */
    public static InterfaceC3924u0 m17827a() {
        return f21804a;
    }

    /* renamed from: b */
    public static InterfaceC3924u0 m17828b() {
        return f21805b;
    }

    /* renamed from: c */
    public static InterfaceC3924u0 m17829c() {
        try {
            return (InterfaceC3924u0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
