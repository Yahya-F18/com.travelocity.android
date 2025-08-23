package androidx.datastore.preferences.protobuf;

/* compiled from: ManifestSchemaFactory.java */
/* renamed from: androidx.datastore.preferences.protobuf.h0 */
/* loaded from: classes.dex */
public final class C3887h0 implements InterfaceC3882f1 {

    /* renamed from: b */
    public static final InterfaceC3908o0 f21543b = new a();

    /* renamed from: a */
    public final InterfaceC3908o0 f21544a;

    /* compiled from: ManifestSchemaFactory.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h0$a */
    public static class a implements InterfaceC3908o0 {
        @Override // androidx.datastore.preferences.protobuf.InterfaceC3908o0
        /* renamed from: a */
        public InterfaceC3905n0 mo17326a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3908o0
        /* renamed from: b */
        public boolean mo17327b(Class<?> cls) {
            return false;
        }
    }

    /* compiled from: ManifestSchemaFactory.java */
    /* renamed from: androidx.datastore.preferences.protobuf.h0$b */
    public static class b implements InterfaceC3908o0 {

        /* renamed from: a */
        public InterfaceC3908o0[] f21545a;

        public b(InterfaceC3908o0... interfaceC3908o0Arr) {
            this.f21545a = interfaceC3908o0Arr;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3908o0
        /* renamed from: a */
        public InterfaceC3905n0 mo17326a(Class<?> cls) {
            for (InterfaceC3908o0 interfaceC3908o0 : this.f21545a) {
                if (interfaceC3908o0.mo17327b(cls)) {
                    return interfaceC3908o0.mo17326a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3908o0
        /* renamed from: b */
        public boolean mo17327b(Class<?> cls) {
            for (InterfaceC3908o0 interfaceC3908o0 : this.f21545a) {
                if (interfaceC3908o0.mo17327b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C3887h0() {
        this(m17322b());
    }

    /* renamed from: b */
    public static InterfaceC3908o0 m17322b() {
        return new b(C3927w.m17826c(), m17323c());
    }

    /* renamed from: c */
    public static InterfaceC3908o0 m17323c() {
        try {
            return (InterfaceC3908o0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f21543b;
        }
    }

    /* renamed from: d */
    public static boolean m17324d(InterfaceC3905n0 interfaceC3905n0) {
        return interfaceC3905n0.mo17110c() == EnumC3934z0.PROTO2;
    }

    /* renamed from: e */
    public static <T> InterfaceC3879e1<T> m17325e(Class<T> cls, InterfaceC3905n0 interfaceC3905n0) {
        return AbstractC3929x.class.isAssignableFrom(cls) ? m17324d(interfaceC3905n0) ? C3920s0.m17721N(cls, interfaceC3905n0, C3928w0.m17828b(), AbstractC3881f0.m17213b(), C3885g1.m17245M(), C3916r.m17710b(), C3902m0.m17559b()) : C3920s0.m17721N(cls, interfaceC3905n0, C3928w0.m17828b(), AbstractC3881f0.m17213b(), C3885g1.m17245M(), null, C3902m0.m17559b()) : m17324d(interfaceC3905n0) ? C3920s0.m17721N(cls, interfaceC3905n0, C3928w0.m17827a(), AbstractC3881f0.m17212a(), C3885g1.m17240H(), C3916r.m17709a(), C3902m0.m17558a()) : C3920s0.m17721N(cls, interfaceC3905n0, C3928w0.m17827a(), AbstractC3881f0.m17212a(), C3885g1.m17241I(), null, C3902m0.m17558a());
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3882f1
    /* renamed from: a */
    public <T> InterfaceC3879e1<T> mo17220a(Class<T> cls) {
        C3885g1.m17242J(cls);
        InterfaceC3905n0 interfaceC3905n0Mo17326a = this.f21544a.mo17326a(cls);
        return interfaceC3905n0Mo17326a.mo17108a() ? AbstractC3929x.class.isAssignableFrom(cls) ? C3922t0.m17809l(C3885g1.m17245M(), C3916r.m17710b(), interfaceC3905n0Mo17326a.mo17109b()) : C3922t0.m17809l(C3885g1.m17240H(), C3916r.m17709a(), interfaceC3905n0Mo17326a.mo17109b()) : m17325e(cls, interfaceC3905n0Mo17326a);
    }

    public C3887h0(InterfaceC3908o0 interfaceC3908o0) {
        this.f21544a = (InterfaceC3908o0) C3933z.m17878b(interfaceC3908o0, "messageInfoFactory");
    }
}
