package com.google.protobuf;

/* compiled from: ManifestSchemaFactory.java */
/* renamed from: com.google.protobuf.k0 */
/* loaded from: classes11.dex */
public final class C19489k0 implements InterfaceC19490k1 {

    /* renamed from: b */
    public static final InterfaceC19510r0 f64495b = new a();

    /* renamed from: a */
    public final InterfaceC19510r0 f64496a;

    /* compiled from: ManifestSchemaFactory.java */
    /* renamed from: com.google.protobuf.k0$a */
    public class a implements InterfaceC19510r0 {
        @Override // com.google.protobuf.InterfaceC19510r0
        /* renamed from: a */
        public InterfaceC19507q0 mo54555a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.InterfaceC19510r0
        /* renamed from: b */
        public boolean mo54556b(Class<?> cls) {
            return false;
        }
    }

    /* compiled from: ManifestSchemaFactory.java */
    /* renamed from: com.google.protobuf.k0$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64497a;

        static {
            int[] iArr = new int[EnumC19469d1.values().length];
            f64497a = iArr;
            try {
                iArr[EnumC19469d1.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: ManifestSchemaFactory.java */
    /* renamed from: com.google.protobuf.k0$c */
    public static class c implements InterfaceC19510r0 {

        /* renamed from: a */
        public InterfaceC19510r0[] f64498a;

        public c(InterfaceC19510r0... interfaceC19510r0Arr) {
            this.f64498a = interfaceC19510r0Arr;
        }

        @Override // com.google.protobuf.InterfaceC19510r0
        /* renamed from: a */
        public InterfaceC19507q0 mo54555a(Class<?> cls) {
            for (InterfaceC19510r0 interfaceC19510r0 : this.f64498a) {
                if (interfaceC19510r0.mo54556b(cls)) {
                    return interfaceC19510r0.mo54555a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.protobuf.InterfaceC19510r0
        /* renamed from: b */
        public boolean mo54556b(Class<?> cls) {
            for (InterfaceC19510r0 interfaceC19510r0 : this.f64498a) {
                if (interfaceC19510r0.mo54556b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C19489k0() {
        this(m54551c());
    }

    /* renamed from: b */
    public static boolean m54550b(InterfaceC19507q0 interfaceC19507q0) {
        return b.f64497a[interfaceC19507q0.mo54268c().ordinal()] != 1;
    }

    /* renamed from: c */
    public static InterfaceC19510r0 m54551c() {
        return new c(C19524w.m55033c(), m54552d());
    }

    /* renamed from: d */
    public static InterfaceC19510r0 m54552d() {
        try {
            return (InterfaceC19510r0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f64495b;
        }
    }

    /* renamed from: e */
    public static <T> InterfaceC19487j1<T> m54553e(Class<T> cls, InterfaceC19507q0 interfaceC19507q0) {
        return AbstractC19527x.class.isAssignableFrom(cls) ? m54550b(interfaceC19507q0) ? C19522v0.m54965T(cls, interfaceC19507q0, C19532z0.m55070b(), AbstractC19483i0.m54446b(), C19493l1.m54585L(), C19509r.m54748b(), C19504p0.m54703b()) : C19522v0.m54965T(cls, interfaceC19507q0, C19532z0.m55070b(), AbstractC19483i0.m54446b(), C19493l1.m54585L(), null, C19504p0.m54703b()) : m54550b(interfaceC19507q0) ? C19522v0.m54965T(cls, interfaceC19507q0, C19532z0.m55069a(), AbstractC19483i0.m54445a(), C19493l1.m54584K(), C19509r.m54747a(), C19504p0.m54702a()) : C19522v0.m54965T(cls, interfaceC19507q0, C19532z0.m55069a(), AbstractC19483i0.m54445a(), C19493l1.m54584K(), null, C19504p0.m54702a());
    }

    @Override // com.google.protobuf.InterfaceC19490k1
    /* renamed from: a */
    public <T> InterfaceC19487j1<T> mo54554a(Class<T> cls) {
        C19493l1.m54581H(cls);
        InterfaceC19507q0 interfaceC19507q0Mo54555a = this.f64496a.mo54555a(cls);
        return interfaceC19507q0Mo54555a.mo54266a() ? AbstractC19527x.class.isAssignableFrom(cls) ? C19525w0.m55036m(C19493l1.m54585L(), C19509r.m54748b(), interfaceC19507q0Mo54555a.mo54267b()) : C19525w0.m55036m(C19493l1.m54584K(), C19509r.m54747a(), interfaceC19507q0Mo54555a.mo54267b()) : m54553e(cls, interfaceC19507q0Mo54555a);
    }

    public C19489k0(InterfaceC19510r0 interfaceC19510r0) {
        this.f64496a = (InterfaceC19510r0) C19531z.m55060b(interfaceC19510r0, "messageInfoFactory");
    }
}
