package com.google.protobuf;

/* compiled from: RawMessageInfo.java */
/* renamed from: com.google.protobuf.g1 */
/* loaded from: classes11.dex */
public final class C19478g1 implements InterfaceC19507q0 {

    /* renamed from: a */
    public final InterfaceC19513s0 f64406a;

    /* renamed from: b */
    public final String f64407b;

    /* renamed from: c */
    public final Object[] f64408c;

    /* renamed from: d */
    public final int f64409d;

    public C19478g1(InterfaceC19513s0 interfaceC19513s0, String str, Object[] objArr) {
        this.f64406a = interfaceC19513s0;
        this.f64407b = str;
        this.f64408c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f64409d = cCharAt;
            return;
        }
        int i14 = cCharAt & 8191;
        int i15 = 13;
        int i16 = 1;
        while (true) {
            int i17 = i16 + 1;
            char cCharAt2 = str.charAt(i16);
            if (cCharAt2 < 55296) {
                this.f64409d = i14 | (cCharAt2 << i15);
                return;
            } else {
                i14 |= (cCharAt2 & 8191) << i15;
                i15 += 13;
                i16 = i17;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC19507q0
    /* renamed from: a */
    public boolean mo54266a() {
        return (this.f64409d & 2) == 2;
    }

    @Override // com.google.protobuf.InterfaceC19507q0
    /* renamed from: b */
    public InterfaceC19513s0 mo54267b() {
        return this.f64406a;
    }

    @Override // com.google.protobuf.InterfaceC19507q0
    /* renamed from: c */
    public EnumC19469d1 mo54268c() {
        int i14 = this.f64409d;
        return (i14 & 1) != 0 ? EnumC19469d1.PROTO2 : (i14 & 4) == 4 ? EnumC19469d1.EDITIONS : EnumC19469d1.PROTO3;
    }

    /* renamed from: d */
    public Object[] m54269d() {
        return this.f64408c;
    }

    /* renamed from: e */
    public String m54270e() {
        return this.f64407b;
    }
}
