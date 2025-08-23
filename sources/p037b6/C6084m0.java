package p037b6;

import p037b6.InterfaceC6078j0;

/* compiled from: SingleSampleSeekMap.java */
/* renamed from: b6.m0 */
/* loaded from: classes12.dex */
public final class C6084m0 implements InterfaceC6078j0 {

    /* renamed from: a */
    public final long f31861a;

    /* renamed from: b */
    public final long f31862b;

    public C6084m0(long j14) {
        this(j14, 0L);
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        return new InterfaceC6078j0.a(new C6080k0(j14, this.f31862b));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return true;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f31861a;
    }

    public C6084m0(long j14, long j15) {
        this.f31861a = j14;
        this.f31862b = j15;
    }
}
