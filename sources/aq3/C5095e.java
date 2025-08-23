package aq3;

import bq3.C6899a;

/* compiled from: SimpleToken.java */
/* renamed from: aq3.e */
/* loaded from: classes11.dex */
public final class C5095e extends AbstractC5097g {

    /* renamed from: c */
    public final short f27640c;

    /* renamed from: d */
    public final short f27641d;

    public C5095e(AbstractC5097g abstractC5097g, int i14, int i15) {
        super(abstractC5097g);
        this.f27640c = (short) i14;
        this.f27641d = (short) i15;
    }

    @Override // aq3.AbstractC5097g
    /* renamed from: c */
    public void mo24051c(C6899a c6899a, byte[] bArr) {
        c6899a.m29650d(this.f27640c, this.f27641d);
    }

    public String toString() {
        short s14 = this.f27640c;
        short s15 = this.f27641d;
        return "<" + Integer.toBinaryString((1 << this.f27641d) | (s14 & ((1 << s15) - 1)) | (1 << s15)).substring(1) + '>';
    }
}
