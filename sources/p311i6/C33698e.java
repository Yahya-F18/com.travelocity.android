package p311i6;

import p037b6.C6062b0;
import p037b6.C6080k0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;

/* compiled from: StartOffsetExtractorOutput.java */
/* renamed from: i6.e */
/* loaded from: classes12.dex */
public final class C33698e implements InterfaceC6095s {

    /* renamed from: d */
    public final long f127220d;

    /* renamed from: e */
    public final InterfaceC6095s f127221e;

    /* compiled from: StartOffsetExtractorOutput.java */
    /* renamed from: i6.e$a */
    public class a extends C6062b0 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6078j0 f127222b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC6078j0 interfaceC6078j0, InterfaceC6078j0 interfaceC6078j02) {
            super(interfaceC6078j0);
            this.f127222b = interfaceC6078j02;
        }

        @Override // p037b6.C6062b0, p037b6.InterfaceC6078j0
        /* renamed from: c */
        public InterfaceC6078j0.a mo26900c(long j14) {
            InterfaceC6078j0.a aVarMo26900c = this.f127222b.mo26900c(j14);
            C6080k0 c6080k0 = aVarMo26900c.f31822a;
            C6080k0 c6080k02 = new C6080k0(c6080k0.f31827a, c6080k0.f31828b + C33698e.this.f127220d);
            C6080k0 c6080k03 = aVarMo26900c.f31823b;
            return new InterfaceC6078j0.a(c6080k02, new C6080k0(c6080k03.f31827a, c6080k03.f31828b + C33698e.this.f127220d));
        }
    }

    public C33698e(long j14, InterfaceC6095s interfaceC6095s) {
        this.f127220d = j14;
        this.f127221e = interfaceC6095s;
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: a */
    public void mo21244a(InterfaceC6078j0 interfaceC6078j0) {
        this.f127221e.mo21244a(new a(interfaceC6078j0, interfaceC6078j0));
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: k */
    public void mo21254k() {
        this.f127221e.mo21254k();
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: m */
    public InterfaceC6086n0 mo21255m(int i14, int i15) {
        return this.f127221e.mo21255m(i14, i15);
    }
}
