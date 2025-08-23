package p398l4;

import java.nio.ByteBuffer;

/* compiled from: MetadataItem.java */
/* renamed from: l4.a */
/* loaded from: classes.dex */
public final class C42951a extends C42953c {
    /* renamed from: f */
    public C42951a m135493f(int i14, ByteBuffer byteBuffer) {
        m135494g(i14, byteBuffer);
        return this;
    }

    /* renamed from: g */
    public void m135494g(int i14, ByteBuffer byteBuffer) {
        m135511c(i14, byteBuffer);
    }

    /* renamed from: h */
    public int m135495h(int i14) {
        int iM135510b = m135510b(16);
        if (iM135510b != 0) {
            return this.f171230b.getInt(m135512d(iM135510b) + (i14 * 4));
        }
        return 0;
    }

    /* renamed from: i */
    public int m135496i() {
        int iM135510b = m135510b(16);
        if (iM135510b != 0) {
            return m135513e(iM135510b);
        }
        return 0;
    }

    /* renamed from: j */
    public boolean m135497j() {
        int iM135510b = m135510b(6);
        return (iM135510b == 0 || this.f171230b.get(iM135510b + this.f171229a) == 0) ? false : true;
    }

    /* renamed from: k */
    public short m135498k() {
        int iM135510b = m135510b(14);
        if (iM135510b != 0) {
            return this.f171230b.getShort(iM135510b + this.f171229a);
        }
        return (short) 0;
    }

    /* renamed from: l */
    public int m135499l() {
        int iM135510b = m135510b(4);
        if (iM135510b != 0) {
            return this.f171230b.getInt(iM135510b + this.f171229a);
        }
        return 0;
    }

    /* renamed from: m */
    public short m135500m() {
        int iM135510b = m135510b(8);
        if (iM135510b != 0) {
            return this.f171230b.getShort(iM135510b + this.f171229a);
        }
        return (short) 0;
    }

    /* renamed from: n */
    public short m135501n() {
        int iM135510b = m135510b(12);
        if (iM135510b != 0) {
            return this.f171230b.getShort(iM135510b + this.f171229a);
        }
        return (short) 0;
    }
}
