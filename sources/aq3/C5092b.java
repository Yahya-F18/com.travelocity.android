package aq3;

import bq3.C6899a;

/* compiled from: BinaryShiftToken.java */
/* renamed from: aq3.b */
/* loaded from: classes11.dex */
public final class C5092b extends AbstractC5097g {

    /* renamed from: c */
    public final short f27631c;

    /* renamed from: d */
    public final short f27632d;

    public C5092b(AbstractC5097g abstractC5097g, int i14, int i15) {
        super(abstractC5097g);
        this.f27631c = (short) i14;
        this.f27632d = (short) i15;
    }

    @Override // aq3.AbstractC5097g
    /* renamed from: c */
    public void mo24051c(C6899a c6899a, byte[] bArr) {
        int i14 = 0;
        while (true) {
            short s14 = this.f27632d;
            if (i14 >= s14) {
                return;
            }
            if (i14 == 0 || (i14 == 31 && s14 <= 62)) {
                c6899a.m29650d(31, 5);
                short s15 = this.f27632d;
                if (s15 > 62) {
                    c6899a.m29650d(s15 - 31, 16);
                } else if (i14 == 0) {
                    c6899a.m29650d(Math.min((int) s15, 31), 5);
                } else {
                    c6899a.m29650d(s15 - 31, 5);
                }
            }
            c6899a.m29650d(bArr[this.f27631c + i14], 8);
            i14++;
        }
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder("<");
        sb4.append((int) this.f27631c);
        sb4.append("::");
        sb4.append((this.f27631c + this.f27632d) - 1);
        sb4.append('>');
        return sb4.toString();
    }
}
