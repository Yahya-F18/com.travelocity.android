package bj3;

import hj3.InterfaceC32264h;

/* compiled from: StreamWriteCapability.java */
/* renamed from: bj3.o */
/* loaded from: classes9.dex */
public enum EnumC6664o implements InterfaceC32264h {
    CAN_WRITE_BINARY_NATIVELY(false),
    CAN_WRITE_FORMATTED_NUMBERS(false);


    /* renamed from: d */
    public final boolean f35011d;

    /* renamed from: e */
    public final int f35012e = 1 << ordinal();

    EnumC6664o(boolean z14) {
        this.f35011d = z14;
    }

    @Override // hj3.InterfaceC32264h
    /* renamed from: a */
    public int mo28879a() {
        return this.f35012e;
    }

    @Override // hj3.InterfaceC32264h
    /* renamed from: b */
    public boolean mo28880b() {
        return this.f35011d;
    }
}
