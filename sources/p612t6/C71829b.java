package p612t6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.util.Arrays;
import p037b6.C6099w;
import p037b6.C6100x;
import p037b6.C6101y;
import p037b6.C6102z;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6093r;
import p612t6.AbstractC71836i;

/* compiled from: FlacReader.java */
/* renamed from: t6.b */
/* loaded from: classes12.dex */
public final class C71829b extends AbstractC71836i {

    /* renamed from: n */
    public C6102z f287929n;

    /* renamed from: o */
    public a f287930o;

    /* compiled from: FlacReader.java */
    /* renamed from: t6.b$a */
    public static final class a implements InterfaceC71834g {

        /* renamed from: a */
        public C6102z f287931a;

        /* renamed from: b */
        public C6102z.a f287932b;

        /* renamed from: c */
        public long f287933c = -1;

        /* renamed from: d */
        public long f287934d = -1;

        public a(C6102z c6102z, C6102z.a aVar) {
            this.f287931a = c6102z;
            this.f287932b = aVar;
        }

        @Override // p612t6.InterfaceC71834g
        /* renamed from: a */
        public long mo224193a(InterfaceC6093r interfaceC6093r) {
            long j14 = this.f287934d;
            if (j14 < 0) {
                return -1L;
            }
            long j15 = -(j14 + 2);
            this.f287934d = -1L;
            return j15;
        }

        @Override // p612t6.InterfaceC71834g
        /* renamed from: b */
        public InterfaceC6078j0 mo224194b() {
            C4176a.m19076g(this.f287933c != -1);
            return new C6101y(this.f287931a, this.f287933c);
        }

        @Override // p612t6.InterfaceC71834g
        /* renamed from: c */
        public void mo224195c(long j14) {
            long[] jArr = this.f287932b.f31929a;
            this.f287934d = jArr[C4197k0.m19257h(jArr, j14, true, true)];
        }

        /* renamed from: d */
        public void m224206d(long j14) {
            this.f287933c = j14;
        }
    }

    /* renamed from: o */
    public static boolean m224200o(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* renamed from: p */
    public static boolean m224201p(C4212y c4212y) {
        return c4212y.m19404a() >= 5 && c4212y.m19388H() == 127 && c4212y.m19390J() == 1179402563;
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: f */
    public long mo224202f(C4212y c4212y) {
        if (m224200o(c4212y.m19408e())) {
            return m224205n(c4212y);
        }
        return -1L;
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: h */
    public boolean mo224203h(C4212y c4212y, long j14, AbstractC71836i.b bVar) {
        byte[] bArrM19408e = c4212y.m19408e();
        C6102z c6102z = this.f287929n;
        if (c6102z == null) {
            C6102z c6102z2 = new C6102z(bArrM19408e, 17);
            this.f287929n = c6102z2;
            bVar.f287971a = c6102z2.m27087g(Arrays.copyOfRange(bArrM19408e, 9, c4212y.m19410g()), null);
            return true;
        }
        if ((bArrM19408e[0] & Byte.MAX_VALUE) == 3) {
            C6102z.a aVarM27074f = C6100x.m27074f(c4212y);
            C6102z c6102zM27083b = c6102z.m27083b(aVarM27074f);
            this.f287929n = c6102zM27083b;
            this.f287930o = new a(c6102zM27083b, aVarM27074f);
            return true;
        }
        if (!m224200o(bArrM19408e)) {
            return true;
        }
        a aVar = this.f287930o;
        if (aVar != null) {
            aVar.m224206d(j14);
            bVar.f287972b = this.f287930o;
        }
        C4176a.m19074e(bVar.f287971a);
        return false;
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: l */
    public void mo224204l(boolean z14) {
        super.mo224204l(z14);
        if (z14) {
            this.f287929n = null;
            this.f287930o = null;
        }
    }

    /* renamed from: n */
    public final int m224205n(C4212y c4212y) {
        int i14 = (c4212y.m19408e()[2] & 255) >> 4;
        if (i14 == 6 || i14 == 7) {
            c4212y.m19402V(4);
            c4212y.m19395O();
        }
        int iM27068j = C6099w.m27068j(c4212y, i14);
        c4212y.m19401U(0);
        return iM27068j;
    }
}
