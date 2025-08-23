package com.google.crypto.tink.shaded.protobuf;

/* compiled from: RawMessageInfo.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.d1 */
/* loaded from: classes10.dex */
public final class C19228d1 implements InterfaceC19260o0 {

    /* renamed from: a */
    public final InterfaceC19266q0 f63475a;

    /* renamed from: b */
    public final String f63476b;

    /* renamed from: c */
    public final Object[] f63477c;

    /* renamed from: d */
    public final int f63478d;

    public C19228d1(InterfaceC19266q0 interfaceC19266q0, String str, Object[] objArr) {
        this.f63475a = interfaceC19266q0;
        this.f63476b = str;
        this.f63477c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f63478d = cCharAt;
            return;
        }
        int i14 = cCharAt & 8191;
        int i15 = 13;
        int i16 = 1;
        while (true) {
            int i17 = i16 + 1;
            char cCharAt2 = str.charAt(i16);
            if (cCharAt2 < 55296) {
                this.f63478d = i14 | (cCharAt2 << i15);
                return;
            } else {
                i14 |= (cCharAt2 & 8191) << i15;
                i15 += 13;
                i16 = i17;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19260o0
    /* renamed from: a */
    public boolean mo52453a() {
        return (this.f63478d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19260o0
    /* renamed from: b */
    public InterfaceC19266q0 mo52454b() {
        return this.f63475a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19260o0
    /* renamed from: c */
    public EnumC19219a1 mo52455c() {
        return (this.f63478d & 1) == 1 ? EnumC19219a1.PROTO2 : EnumC19219a1.PROTO3;
    }

    /* renamed from: d */
    public Object[] m52456d() {
        return this.f63477c;
    }

    /* renamed from: e */
    public String m52457e() {
        return this.f63476b;
    }
}
