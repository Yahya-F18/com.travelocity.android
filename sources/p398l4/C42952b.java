package p398l4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: MetadataList.java */
/* renamed from: l4.b */
/* loaded from: classes.dex */
public final class C42952b extends C42953c {
    /* renamed from: h */
    public static C42952b m135502h(ByteBuffer byteBuffer) {
        return m135503i(byteBuffer, new C42952b());
    }

    /* renamed from: i */
    public static C42952b m135503i(ByteBuffer byteBuffer, C42952b c42952b) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return c42952b.m135504f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    /* renamed from: f */
    public C42952b m135504f(int i14, ByteBuffer byteBuffer) {
        m135505g(i14, byteBuffer);
        return this;
    }

    /* renamed from: g */
    public void m135505g(int i14, ByteBuffer byteBuffer) {
        m135511c(i14, byteBuffer);
    }

    /* renamed from: j */
    public C42951a m135506j(C42951a c42951a, int i14) {
        int iM135510b = m135510b(6);
        if (iM135510b != 0) {
            return c42951a.m135493f(m135509a(m135512d(iM135510b) + (i14 * 4)), this.f171230b);
        }
        return null;
    }

    /* renamed from: k */
    public int m135507k() {
        int iM135510b = m135510b(6);
        if (iM135510b != 0) {
            return m135513e(iM135510b);
        }
        return 0;
    }

    /* renamed from: l */
    public int m135508l() {
        int iM135510b = m135510b(4);
        if (iM135510b != 0) {
            return this.f171230b.getInt(iM135510b + this.f171229a);
        }
        return 0;
    }
}
