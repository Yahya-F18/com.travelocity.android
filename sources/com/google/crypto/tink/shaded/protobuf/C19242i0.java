package com.google.crypto.tink.shaded.protobuf;

/* compiled from: ManifestSchemaFactory.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.i0 */
/* loaded from: classes10.dex */
public final class C19242i0 implements InterfaceC19237g1 {

    /* renamed from: b */
    public static final InterfaceC19263p0 f63519b = new a();

    /* renamed from: a */
    public final InterfaceC19263p0 f63520a;

    /* compiled from: ManifestSchemaFactory.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i0$a */
    public class a implements InterfaceC19263p0 {
        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19263p0
        /* renamed from: a */
        public InterfaceC19260o0 mo52709a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19263p0
        /* renamed from: b */
        public boolean mo52710b(Class<?> cls) {
            return false;
        }
    }

    /* compiled from: ManifestSchemaFactory.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.i0$b */
    public static class b implements InterfaceC19263p0 {

        /* renamed from: a */
        public InterfaceC19263p0[] f63521a;

        public b(InterfaceC19263p0... interfaceC19263p0Arr) {
            this.f63521a = interfaceC19263p0Arr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19263p0
        /* renamed from: a */
        public InterfaceC19260o0 mo52709a(Class<?> cls) {
            for (InterfaceC19263p0 interfaceC19263p0 : this.f63521a) {
                if (interfaceC19263p0.mo52710b(cls)) {
                    return interfaceC19263p0.mo52709a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19263p0
        /* renamed from: b */
        public boolean mo52710b(Class<?> cls) {
            for (InterfaceC19263p0 interfaceC19263p0 : this.f63521a) {
                if (interfaceC19263p0.mo52710b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C19242i0() {
        this(m52705b());
    }

    /* renamed from: b */
    public static InterfaceC19263p0 m52705b() {
        return new b(C19282x.m53185c(), m52706c());
    }

    /* renamed from: c */
    public static InterfaceC19263p0 m52706c() {
        try {
            return (InterfaceC19263p0) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f63519b;
        }
    }

    /* renamed from: d */
    public static boolean m52707d(InterfaceC19260o0 interfaceC19260o0) {
        return interfaceC19260o0.mo52455c() == EnumC19219a1.PROTO2;
    }

    /* renamed from: e */
    public static <T> InterfaceC19234f1<T> m52708e(Class<T> cls, InterfaceC19260o0 interfaceC19260o0) {
        return AbstractC19284y.class.isAssignableFrom(cls) ? m52707d(interfaceC19260o0) ? C19275t0.m53076Q(cls, interfaceC19260o0, C19283x0.m53187b(), AbstractC19236g0.m52595b(), C19240h1.m52627M(), C19271s.m53064b(), C19257n0.m52915b()) : C19275t0.m53076Q(cls, interfaceC19260o0, C19283x0.m53187b(), AbstractC19236g0.m52595b(), C19240h1.m52627M(), null, C19257n0.m52915b()) : m52707d(interfaceC19260o0) ? C19275t0.m53076Q(cls, interfaceC19260o0, C19283x0.m53186a(), AbstractC19236g0.m52594a(), C19240h1.m52622H(), C19271s.m53063a(), C19257n0.m52914a()) : C19275t0.m53076Q(cls, interfaceC19260o0, C19283x0.m53186a(), AbstractC19236g0.m52594a(), C19240h1.m52623I(), null, C19257n0.m52914a());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19237g1
    /* renamed from: a */
    public <T> InterfaceC19234f1<T> mo52602a(Class<T> cls) {
        C19240h1.m52624J(cls);
        InterfaceC19260o0 interfaceC19260o0Mo52709a = this.f63520a.mo52709a(cls);
        return interfaceC19260o0Mo52709a.mo52453a() ? AbstractC19284y.class.isAssignableFrom(cls) ? C19277u0.m53168m(C19240h1.m52627M(), C19271s.m53064b(), interfaceC19260o0Mo52709a.mo52454b()) : C19277u0.m53168m(C19240h1.m52622H(), C19271s.m53063a(), interfaceC19260o0Mo52709a.mo52454b()) : m52708e(cls, interfaceC19260o0Mo52709a);
    }

    public C19242i0(InterfaceC19263p0 interfaceC19263p0) {
        this.f63520a = (InterfaceC19263p0) C19218a0.m52413b(interfaceC19263p0, "messageInfoFactory");
    }
}
