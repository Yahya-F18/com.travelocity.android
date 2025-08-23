package androidx.datastore.preferences.protobuf;

/* compiled from: RawMessageInfo.java */
/* renamed from: androidx.datastore.preferences.protobuf.c1 */
/* loaded from: classes.dex */
public final class C3873c1 implements InterfaceC3905n0 {

    /* renamed from: a */
    public final InterfaceC3911p0 f21501a;

    /* renamed from: b */
    public final String f21502b;

    /* renamed from: c */
    public final Object[] f21503c;

    /* renamed from: d */
    public final int f21504d;

    public C3873c1(InterfaceC3911p0 interfaceC3911p0, String str, Object[] objArr) {
        this.f21501a = interfaceC3911p0;
        this.f21502b = str;
        this.f21503c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f21504d = cCharAt;
            return;
        }
        int i14 = cCharAt & 8191;
        int i15 = 13;
        int i16 = 1;
        while (true) {
            int i17 = i16 + 1;
            char cCharAt2 = str.charAt(i16);
            if (cCharAt2 < 55296) {
                this.f21504d = i14 | (cCharAt2 << i15);
                return;
            } else {
                i14 |= (cCharAt2 & 8191) << i15;
                i15 += 13;
                i16 = i17;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3905n0
    /* renamed from: a */
    public boolean mo17108a() {
        return (this.f21504d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3905n0
    /* renamed from: b */
    public InterfaceC3911p0 mo17109b() {
        return this.f21501a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3905n0
    /* renamed from: c */
    public EnumC3934z0 mo17110c() {
        return (this.f21504d & 1) == 1 ? EnumC3934z0.PROTO2 : EnumC3934z0.PROTO3;
    }

    /* renamed from: d */
    public Object[] m17111d() {
        return this.f21503c;
    }

    /* renamed from: e */
    public String m17112e() {
        return this.f21502b;
    }
}
