package bj3;

import hj3.InterfaceC32264h;

/* compiled from: StreamReadCapability.java */
/* renamed from: bj3.n */
/* loaded from: classes9.dex */
public enum EnumC6663n implements InterfaceC32264h {
    DUPLICATE_PROPERTIES(false),
    SCALARS_AS_OBJECTS(false),
    UNTYPED_SCALARS(false);


    /* renamed from: d */
    public final boolean f35006d;

    /* renamed from: e */
    public final int f35007e = 1 << ordinal();

    EnumC6663n(boolean z14) {
        this.f35006d = z14;
    }

    @Override // hj3.InterfaceC32264h
    /* renamed from: a */
    public int mo28879a() {
        return this.f35007e;
    }

    @Override // hj3.InterfaceC32264h
    /* renamed from: b */
    public boolean mo28880b() {
        return this.f35006d;
    }
}
