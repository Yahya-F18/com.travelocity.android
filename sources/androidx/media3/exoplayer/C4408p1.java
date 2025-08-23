package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.InterfaceC4198l;
import androidx.media3.exoplayer.C4381m1;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import nm3.AbstractC55507l0;
import p200e5.AbstractC23998b0;
import p425m5.InterfaceC46179a;

/* compiled from: MediaPeriodQueue.java */
/* renamed from: androidx.media3.exoplayer.p1 */
/* loaded from: classes.dex */
public final class C4408p1 {

    /* renamed from: a */
    public final AbstractC23998b0.b f24358a = new AbstractC23998b0.b();

    /* renamed from: b */
    public final AbstractC23998b0.c f24359b = new AbstractC23998b0.c();

    /* renamed from: c */
    public final InterfaceC46179a f24360c;

    /* renamed from: d */
    public final InterfaceC4198l f24361d;

    /* renamed from: e */
    public final C4381m1.a f24362e;

    /* renamed from: f */
    public long f24363f;

    /* renamed from: g */
    public int f24364g;

    /* renamed from: h */
    public boolean f24365h;

    /* renamed from: i */
    public C4381m1 f24366i;

    /* renamed from: j */
    public C4381m1 f24367j;

    /* renamed from: k */
    public C4381m1 f24368k;

    /* renamed from: l */
    public int f24369l;

    /* renamed from: m */
    public Object f24370m;

    /* renamed from: n */
    public long f24371n;

    public C4408p1(InterfaceC46179a interfaceC46179a, InterfaceC4198l interfaceC4198l, C4381m1.a aVar) {
        this.f24360c = interfaceC46179a;
        this.f24361d = interfaceC4198l;
        this.f24362e = aVar;
    }

    /* renamed from: D */
    public static InterfaceC4434l.b m20824D(AbstractC23998b0 abstractC23998b0, Object obj, long j14, long j15, AbstractC23998b0.c cVar, AbstractC23998b0.b bVar) {
        abstractC23998b0.mo19575h(obj, bVar);
        abstractC23998b0.m70500n(bVar.f84271c, cVar);
        for (int iMo19571b = abstractC23998b0.mo19571b(obj); m20826z(bVar) && iMo19571b <= cVar.f84308p; iMo19571b++) {
            abstractC23998b0.mo19574g(iMo19571b, bVar, true);
            obj = C4176a.m19074e(bVar.f84270b);
        }
        abstractC23998b0.mo19575h(obj, bVar);
        int iM70507e = bVar.m70507e(j14);
        return iM70507e == -1 ? new InterfaceC4434l.b(obj, j15, bVar.m70506d(j14)) : new InterfaceC4434l.b(obj, iM70507e, bVar.m70513k(iM70507e), j15);
    }

    /* renamed from: z */
    public static boolean m20826z(AbstractC23998b0.b bVar) {
        int iM70505c = bVar.m70505c();
        if (iM70505c != 0 && ((iM70505c != 1 || !bVar.m70519q(0)) && bVar.m70520r(bVar.m70517o()))) {
            long jM70511i = 0;
            if (bVar.m70507e(0L) == -1) {
                if (bVar.f84272d == 0) {
                    return true;
                }
                int i14 = iM70505c - (bVar.m70519q(iM70505c + (-1)) ? 2 : 1);
                for (int i15 = 0; i15 <= i14; i15++) {
                    jM70511i += bVar.m70511i(i15);
                }
                if (bVar.f84272d <= jM70511i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: A */
    public final void m20827A() {
        final AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
        for (C4381m1 c4381m1M20611j = this.f24366i; c4381m1M20611j != null; c4381m1M20611j = c4381m1M20611j.m20611j()) {
            aVarM172898s.mo172869a(c4381m1M20611j.f24191f.f24328a);
        }
        C4381m1 c4381m1 = this.f24367j;
        final InterfaceC4434l.b bVar = c4381m1 == null ? null : c4381m1.f24191f.f24328a;
        this.f24361d.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.o1
            @Override // java.lang.Runnable
            public final void run() {
                this.f24344d.f24360c.mo145629B(aVarM172898s.m172910k(), bVar);
            }
        });
    }

    /* renamed from: B */
    public void m20828B(long j14) {
        C4381m1 c4381m1 = this.f24368k;
        if (c4381m1 != null) {
            c4381m1.m20620s(j14);
        }
    }

    /* renamed from: C */
    public boolean m20829C(C4381m1 c4381m1) {
        C4176a.m19078i(c4381m1);
        boolean z14 = false;
        if (c4381m1.equals(this.f24368k)) {
            return false;
        }
        this.f24368k = c4381m1;
        while (c4381m1.m20611j() != null) {
            c4381m1 = (C4381m1) C4176a.m19074e(c4381m1.m20611j());
            if (c4381m1 == this.f24367j) {
                this.f24367j = this.f24366i;
                z14 = true;
            }
            c4381m1.m20621t();
            this.f24369l--;
        }
        ((C4381m1) C4176a.m19074e(this.f24368k)).m20623w(null);
        m20827A();
        return z14;
    }

    /* renamed from: E */
    public InterfaceC4434l.b m20830E(AbstractC23998b0 abstractC23998b0, Object obj, long j14) {
        long jM20831F = m20831F(abstractC23998b0, obj);
        abstractC23998b0.mo19575h(obj, this.f24358a);
        abstractC23998b0.m70500n(this.f24358a.f84271c, this.f24359b);
        boolean z14 = false;
        for (int iMo19571b = abstractC23998b0.mo19571b(obj); iMo19571b >= this.f24359b.f84307o; iMo19571b--) {
            abstractC23998b0.mo19574g(iMo19571b, this.f24358a, true);
            boolean z15 = this.f24358a.m70505c() > 0;
            z14 |= z15;
            AbstractC23998b0.b bVar = this.f24358a;
            if (bVar.m70507e(bVar.f84272d) != -1) {
                obj = C4176a.m19074e(this.f24358a.f84270b);
            }
            if (z14 && (!z15 || this.f24358a.f84272d != 0)) {
                break;
            }
        }
        return m20824D(abstractC23998b0, obj, j14, jM20831F, this.f24359b, this.f24358a);
    }

    /* renamed from: F */
    public final long m20831F(AbstractC23998b0 abstractC23998b0, Object obj) {
        int iMo19571b;
        int i14 = abstractC23998b0.mo19575h(obj, this.f24358a).f84271c;
        Object obj2 = this.f24370m;
        if (obj2 != null && (iMo19571b = abstractC23998b0.mo19571b(obj2)) != -1 && abstractC23998b0.m70497f(iMo19571b, this.f24358a).f84271c == i14) {
            return this.f24371n;
        }
        for (C4381m1 c4381m1M20611j = this.f24366i; c4381m1M20611j != null; c4381m1M20611j = c4381m1M20611j.m20611j()) {
            if (c4381m1M20611j.f24187b.equals(obj)) {
                return c4381m1M20611j.f24191f.f24328a.f24600d;
            }
        }
        for (C4381m1 c4381m1M20611j2 = this.f24366i; c4381m1M20611j2 != null; c4381m1M20611j2 = c4381m1M20611j2.m20611j()) {
            int iMo19571b2 = abstractC23998b0.mo19571b(c4381m1M20611j2.f24187b);
            if (iMo19571b2 != -1 && abstractC23998b0.m70497f(iMo19571b2, this.f24358a).f84271c == i14) {
                return c4381m1M20611j2.f24191f.f24328a.f24600d;
            }
        }
        long j14 = this.f24363f;
        this.f24363f = 1 + j14;
        if (this.f24366i == null) {
            this.f24370m = obj;
            this.f24371n = j14;
        }
        return j14;
    }

    /* renamed from: G */
    public boolean m20832G() {
        C4381m1 c4381m1 = this.f24368k;
        if (c4381m1 != null) {
            return !c4381m1.f24191f.f24336i && c4381m1.m20618q() && this.f24368k.f24191f.f24332e != -9223372036854775807L && this.f24369l < 100;
        }
        return true;
    }

    /* renamed from: H */
    public final boolean m20833H(AbstractC23998b0 abstractC23998b0) {
        AbstractC23998b0 abstractC23998b02;
        C4381m1 c4381m1M20611j = this.f24366i;
        if (c4381m1M20611j == null) {
            return true;
        }
        int iMo19571b = abstractC23998b0.mo19571b(c4381m1M20611j.f24187b);
        while (true) {
            abstractC23998b02 = abstractC23998b0;
            iMo19571b = abstractC23998b02.m70496d(iMo19571b, this.f24358a, this.f24359b, this.f24364g, this.f24365h);
            while (((C4381m1) C4176a.m19074e(c4381m1M20611j)).m20611j() != null && !c4381m1M20611j.f24191f.f24334g) {
                c4381m1M20611j = c4381m1M20611j.m20611j();
            }
            C4381m1 c4381m1M20611j2 = c4381m1M20611j.m20611j();
            if (iMo19571b == -1 || c4381m1M20611j2 == null || abstractC23998b02.mo19571b(c4381m1M20611j2.f24187b) != iMo19571b) {
                break;
            }
            c4381m1M20611j = c4381m1M20611j2;
            abstractC23998b0 = abstractC23998b02;
        }
        boolean zM20829C = m20829C(c4381m1M20611j);
        c4381m1M20611j.f24191f = m20855t(abstractC23998b02, c4381m1M20611j.f24191f);
        return !zM20829C;
    }

    /* renamed from: I */
    public boolean m20834I(AbstractC23998b0 abstractC23998b0, long j14, long j15) {
        boolean zM20829C;
        C4399n1 c4399n1M20855t;
        C4381m1 c4381m1M20611j = this.f24366i;
        C4381m1 c4381m1 = null;
        while (c4381m1M20611j != null) {
            C4399n1 c4399n1 = c4381m1M20611j.f24191f;
            if (c4381m1 != null) {
                C4399n1 c4399n1M20845j = m20845j(abstractC23998b0, c4381m1, j14);
                if (c4399n1M20845j == null) {
                    zM20829C = m20829C(c4381m1);
                } else if (m20840e(c4399n1, c4399n1M20845j)) {
                    c4399n1M20855t = c4399n1M20845j;
                } else {
                    zM20829C = m20829C(c4381m1);
                }
                return !zM20829C;
            }
            c4399n1M20855t = m20855t(abstractC23998b0, c4399n1);
            c4381m1M20611j.f24191f = c4399n1M20855t.m20817a(c4399n1.f24330c);
            if (!m20839d(c4399n1.f24332e, c4399n1M20855t.f24332e)) {
                c4381m1M20611j.m20602A();
                long j16 = c4399n1M20855t.f24332e;
                return (m20829C(c4381m1M20611j) || (c4381m1M20611j == this.f24367j && !c4381m1M20611j.f24191f.f24333f && ((j15 > Long.MIN_VALUE ? 1 : (j15 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j15 > ((j16 > (-9223372036854775807L) ? 1 : (j16 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c4381m1M20611j.m20626z(j16)) ? 1 : (j15 == ((j16 > (-9223372036854775807L) ? 1 : (j16 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c4381m1M20611j.m20626z(j16)) ? 0 : -1)) >= 0))) ? false : true;
            }
            c4381m1 = c4381m1M20611j;
            c4381m1M20611j = c4381m1M20611j.m20611j();
        }
        return true;
    }

    /* renamed from: J */
    public boolean m20835J(AbstractC23998b0 abstractC23998b0, int i14) {
        this.f24364g = i14;
        return m20833H(abstractC23998b0);
    }

    /* renamed from: K */
    public boolean m20836K(AbstractC23998b0 abstractC23998b0, boolean z14) {
        this.f24365h = z14;
        return m20833H(abstractC23998b0);
    }

    /* renamed from: b */
    public C4381m1 m20837b() {
        C4381m1 c4381m1 = this.f24366i;
        if (c4381m1 == null) {
            return null;
        }
        if (c4381m1 == this.f24367j) {
            this.f24367j = c4381m1.m20611j();
        }
        this.f24366i.m20621t();
        int i14 = this.f24369l - 1;
        this.f24369l = i14;
        if (i14 == 0) {
            this.f24368k = null;
            C4381m1 c4381m12 = this.f24366i;
            this.f24370m = c4381m12.f24187b;
            this.f24371n = c4381m12.f24191f.f24328a.f24600d;
        }
        this.f24366i = this.f24366i.m20611j();
        m20827A();
        return this.f24366i;
    }

    /* renamed from: c */
    public C4381m1 m20838c() {
        this.f24367j = ((C4381m1) C4176a.m19078i(this.f24367j)).m20611j();
        m20827A();
        return (C4381m1) C4176a.m19078i(this.f24367j);
    }

    /* renamed from: d */
    public final boolean m20839d(long j14, long j15) {
        return j14 == -9223372036854775807L || j14 == j15;
    }

    /* renamed from: e */
    public final boolean m20840e(C4399n1 c4399n1, C4399n1 c4399n12) {
        return c4399n1.f24329b == c4399n12.f24329b && c4399n1.f24328a.equals(c4399n12.f24328a);
    }

    /* renamed from: f */
    public void m20841f() {
        if (this.f24369l == 0) {
            return;
        }
        C4381m1 c4381m1M20611j = (C4381m1) C4176a.m19078i(this.f24366i);
        this.f24370m = c4381m1M20611j.f24187b;
        this.f24371n = c4381m1M20611j.f24191f.f24328a.f24600d;
        while (c4381m1M20611j != null) {
            c4381m1M20611j.m20621t();
            c4381m1M20611j = c4381m1M20611j.m20611j();
        }
        this.f24366i = null;
        this.f24368k = null;
        this.f24367j = null;
        this.f24369l = 0;
        m20827A();
    }

    /* renamed from: g */
    public C4381m1 m20842g(C4399n1 c4399n1) {
        C4381m1 c4381m1 = this.f24368k;
        C4381m1 c4381m1Mo20191a = this.f24362e.mo20191a(c4399n1, c4381m1 == null ? 1000000000000L : (c4381m1.m20613l() + this.f24368k.f24191f.f24332e) - c4399n1.f24329b);
        C4381m1 c4381m12 = this.f24368k;
        if (c4381m12 != null) {
            c4381m12.m20623w(c4381m1Mo20191a);
        } else {
            this.f24366i = c4381m1Mo20191a;
            this.f24367j = c4381m1Mo20191a;
        }
        this.f24370m = null;
        this.f24368k = c4381m1Mo20191a;
        this.f24369l++;
        m20827A();
        return c4381m1Mo20191a;
    }

    /* renamed from: h */
    public final C4399n1 m20843h(C4343f2 c4343f2) {
        return m20848m(c4343f2.f23771a, c4343f2.f23772b, c4343f2.f23773c, c4343f2.f23788r);
    }

    /* renamed from: i */
    public final C4399n1 m20844i(AbstractC23998b0 abstractC23998b0, C4381m1 c4381m1, long j14) {
        Object obj;
        long j15;
        C4399n1 c4399n1 = c4381m1.f24191f;
        int iM70496d = abstractC23998b0.m70496d(abstractC23998b0.mo19571b(c4399n1.f24328a.f24597a), this.f24358a, this.f24359b, this.f24364g, this.f24365h);
        if (iM70496d == -1) {
            return null;
        }
        int i14 = abstractC23998b0.mo19574g(iM70496d, this.f24358a, true).f84271c;
        Object objM19074e = C4176a.m19074e(this.f24358a.f84270b);
        long j16 = c4399n1.f24328a.f24600d;
        long j17 = 0;
        if (abstractC23998b0.m70500n(i14, this.f24359b).f84307o == iM70496d) {
            Pair<Object, Long> pairM70499k = abstractC23998b0.m70499k(this.f24359b, this.f24358a, i14, -9223372036854775807L, Math.max(0L, j14));
            if (pairM70499k == null) {
                return null;
            }
            Object obj2 = pairM70499k.first;
            long jLongValue = ((Long) pairM70499k.second).longValue();
            C4381m1 c4381m1M20611j = c4381m1.m20611j();
            if (c4381m1M20611j == null || !c4381m1M20611j.f24187b.equals(obj2)) {
                j16 = this.f24363f;
                this.f24363f = 1 + j16;
            } else {
                j16 = c4381m1M20611j.f24191f.f24328a.f24600d;
            }
            obj = obj2;
            j15 = jLongValue;
            j17 = -9223372036854775807L;
        } else {
            obj = objM19074e;
            j15 = 0;
        }
        InterfaceC4434l.b bVarM20824D = m20824D(abstractC23998b0, obj, j15, j16, this.f24359b, this.f24358a);
        if (j17 != -9223372036854775807L && c4399n1.f24330c != -9223372036854775807L) {
            boolean zM20856u = m20856u(c4399n1.f24328a.f24597a, abstractC23998b0);
            if (bVarM20824D.m21155b() && zM20856u) {
                j17 = c4399n1.f24330c;
            } else if (zM20856u) {
                j15 = c4399n1.f24330c;
            }
        }
        return m20848m(abstractC23998b0, bVarM20824D, j17, j15);
    }

    /* renamed from: j */
    public final C4399n1 m20845j(AbstractC23998b0 abstractC23998b0, C4381m1 c4381m1, long j14) {
        C4399n1 c4399n1 = c4381m1.f24191f;
        long jM20613l = (c4381m1.m20613l() + c4399n1.f24332e) - j14;
        return c4399n1.f24334g ? m20844i(abstractC23998b0, c4381m1, jM20613l) : m20846k(abstractC23998b0, c4381m1, jM20613l);
    }

    /* renamed from: k */
    public final C4399n1 m20846k(AbstractC23998b0 abstractC23998b0, C4381m1 c4381m1, long j14) {
        C4399n1 c4399n1 = c4381m1.f24191f;
        InterfaceC4434l.b bVar = c4399n1.f24328a;
        abstractC23998b0.mo19575h(bVar.f24597a, this.f24358a);
        if (!bVar.m21155b()) {
            int i14 = bVar.f24601e;
            if (i14 != -1 && this.f24358a.m70519q(i14)) {
                return m20844i(abstractC23998b0, c4381m1, j14);
            }
            int iM70513k = this.f24358a.m70513k(bVar.f24601e);
            boolean z14 = this.f24358a.m70520r(bVar.f24601e) && this.f24358a.m70510h(bVar.f24601e, iM70513k) == 3;
            if (iM70513k == this.f24358a.m70503a(bVar.f24601e) || z14) {
                return m20850o(abstractC23998b0, bVar.f24597a, m20851p(abstractC23998b0, bVar.f24597a, bVar.f24601e), c4399n1.f24332e, bVar.f24600d);
            }
            return m20849n(abstractC23998b0, bVar.f24597a, bVar.f24601e, iM70513k, c4399n1.f24332e, bVar.f24600d);
        }
        int i15 = bVar.f24598b;
        int iM70503a = this.f24358a.m70503a(i15);
        if (iM70503a == -1) {
            return null;
        }
        int iM70514l = this.f24358a.m70514l(i15, bVar.f24599c);
        if (iM70514l < iM70503a) {
            return m20849n(abstractC23998b0, bVar.f24597a, i15, iM70514l, c4399n1.f24330c, bVar.f24600d);
        }
        long jLongValue = c4399n1.f24330c;
        if (jLongValue == -9223372036854775807L) {
            AbstractC23998b0.c cVar = this.f24359b;
            AbstractC23998b0.b bVar2 = this.f24358a;
            Pair<Object, Long> pairM70499k = abstractC23998b0.m70499k(cVar, bVar2, bVar2.f84271c, -9223372036854775807L, Math.max(0L, j14));
            if (pairM70499k == null) {
                return null;
            }
            jLongValue = ((Long) pairM70499k.second).longValue();
        }
        return m20850o(abstractC23998b0, bVar.f24597a, Math.max(m20851p(abstractC23998b0, bVar.f24597a, bVar.f24598b), jLongValue), c4399n1.f24330c, bVar.f24600d);
    }

    /* renamed from: l */
    public C4381m1 m20847l() {
        return this.f24368k;
    }

    /* renamed from: m */
    public final C4399n1 m20848m(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar, long j14, long j15) {
        abstractC23998b0.mo19575h(bVar.f24597a, this.f24358a);
        return bVar.m21155b() ? m20849n(abstractC23998b0, bVar.f24597a, bVar.f24598b, bVar.f24599c, j14, bVar.f24600d) : m20850o(abstractC23998b0, bVar.f24597a, j15, j14, bVar.f24600d);
    }

    /* renamed from: n */
    public final C4399n1 m20849n(AbstractC23998b0 abstractC23998b0, Object obj, int i14, int i15, long j14, long j15) {
        InterfaceC4434l.b bVar = new InterfaceC4434l.b(obj, i14, i15, j15);
        long jM70504b = abstractC23998b0.mo19575h(bVar.f24597a, this.f24358a).m70504b(bVar.f24598b, bVar.f24599c);
        long jM70509g = i15 == this.f24358a.m70513k(i14) ? this.f24358a.m70509g() : 0L;
        boolean zM70520r = this.f24358a.m70520r(bVar.f24598b);
        if (jM70504b != -9223372036854775807L && jM70509g >= jM70504b) {
            jM70509g = Math.max(0L, jM70504b - 1);
        }
        return new C4399n1(bVar, jM70509g, j14, -9223372036854775807L, jM70504b, zM70520r, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.media3.exoplayer.C4399n1 m20850o(p200e5.AbstractC23998b0 r26, java.lang.Object r27, long r28, long r30, long r32) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            r3 = r28
            e5.b0$b r5 = r0.f24358a
            r1.mo19575h(r2, r5)
            e5.b0$b r5 = r0.f24358a
            int r5 = r5.m70506d(r3)
            r6 = 0
            r7 = 1
            r8 = -1
            if (r5 == r8) goto L22
            e5.b0$b r9 = r0.f24358a
            boolean r9 = r9.m70519q(r5)
            if (r9 == 0) goto L22
            r9 = r7
            goto L23
        L22:
            r9 = r6
        L23:
            if (r5 != r8) goto L3b
            e5.b0$b r10 = r0.f24358a
            int r10 = r10.m70505c()
            if (r10 <= 0) goto L5a
            e5.b0$b r10 = r0.f24358a
            int r11 = r10.m70517o()
            boolean r10 = r10.m70520r(r11)
            if (r10 == 0) goto L5a
            r10 = r7
            goto L5b
        L3b:
            e5.b0$b r10 = r0.f24358a
            boolean r10 = r10.m70520r(r5)
            if (r10 == 0) goto L5a
            e5.b0$b r10 = r0.f24358a
            long r10 = r10.m70508f(r5)
            e5.b0$b r12 = r0.f24358a
            long r13 = r12.f84272d
            int r10 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r10 != 0) goto L5a
            boolean r10 = r12.m70518p(r5)
            if (r10 == 0) goto L5a
            r10 = r7
            r5 = r8
            goto L5b
        L5a:
            r10 = r6
        L5b:
            androidx.media3.exoplayer.source.l$b r12 = new androidx.media3.exoplayer.source.l$b
            r13 = r32
            r12.<init>(r2, r13, r5)
            boolean r2 = r0.m20857v(r12)
            boolean r23 = r0.m20859x(r1, r12)
            boolean r24 = r0.m20858w(r1, r12, r2)
            if (r5 == r8) goto L7d
            e5.b0$b r1 = r0.f24358a
            boolean r1 = r1.m70520r(r5)
            if (r1 == 0) goto L7d
            if (r9 != 0) goto L7d
            r21 = r7
            goto L7f
        L7d:
            r21 = r6
        L7f:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 == r8) goto L91
            if (r9 != 0) goto L91
            e5.b0$b r1 = r0.f24358a
            long r8 = r1.m70508f(r5)
        L8e:
            r17 = r8
            goto L9a
        L91:
            if (r10 == 0) goto L98
            e5.b0$b r1 = r0.f24358a
            long r8 = r1.f84272d
            goto L8e
        L98:
            r17 = r13
        L9a:
            int r1 = (r17 > r13 ? 1 : (r17 == r13 ? 0 : -1))
            if (r1 == 0) goto La8
            r8 = -9223372036854775808
            int r1 = (r17 > r8 ? 1 : (r17 == r8 ? 0 : -1))
            if (r1 != 0) goto La5
            goto La8
        La5:
            r19 = r17
            goto Lae
        La8:
            e5.b0$b r0 = r0.f24358a
            long r0 = r0.f84272d
            r19 = r0
        Lae:
            int r0 = (r19 > r13 ? 1 : (r19 == r13 ? 0 : -1))
            if (r0 == 0) goto Lc6
            int r0 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r0 < 0) goto Lc6
            if (r24 != 0) goto Lba
            if (r10 != 0) goto Lbb
        Lba:
            r6 = r7
        Lbb:
            long r0 = (long) r6
            long r0 = r19 - r0
            r3 = 0
            long r0 = java.lang.Math.max(r3, r0)
            r13 = r0
            goto Lc7
        Lc6:
            r13 = r3
        Lc7:
            androidx.media3.exoplayer.n1 r11 = new androidx.media3.exoplayer.n1
            r15 = r30
            r22 = r2
            r11.<init>(r12, r13, r15, r17, r19, r21, r22, r23, r24)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C4408p1.m20850o(e5.b0, java.lang.Object, long, long, long):androidx.media3.exoplayer.n1");
    }

    /* renamed from: p */
    public final long m20851p(AbstractC23998b0 abstractC23998b0, Object obj, int i14) {
        abstractC23998b0.mo19575h(obj, this.f24358a);
        long jM70508f = this.f24358a.m70508f(i14);
        return jM70508f == Long.MIN_VALUE ? this.f24358a.f84272d : jM70508f + this.f24358a.m70511i(i14);
    }

    /* renamed from: q */
    public C4399n1 m20852q(long j14, C4343f2 c4343f2) {
        C4381m1 c4381m1 = this.f24368k;
        return c4381m1 == null ? m20843h(c4343f2) : m20845j(c4343f2.f23771a, c4381m1, j14);
    }

    /* renamed from: r */
    public C4381m1 m20853r() {
        return this.f24366i;
    }

    /* renamed from: s */
    public C4381m1 m20854s() {
        return this.f24367j;
    }

    /* renamed from: t */
    public C4399n1 m20855t(AbstractC23998b0 abstractC23998b0, C4399n1 c4399n1) {
        boolean zM70520r;
        int i14;
        InterfaceC4434l.b bVar = c4399n1.f24328a;
        boolean zM20857v = m20857v(bVar);
        boolean zM20859x = m20859x(abstractC23998b0, bVar);
        boolean zM20858w = m20858w(abstractC23998b0, bVar, zM20857v);
        abstractC23998b0.mo19575h(c4399n1.f24328a.f24597a, this.f24358a);
        long jM70508f = (bVar.m21155b() || (i14 = bVar.f24601e) == -1) ? -9223372036854775807L : this.f24358a.m70508f(i14);
        long jM70504b = bVar.m21155b() ? this.f24358a.m70504b(bVar.f24598b, bVar.f24599c) : (jM70508f == -9223372036854775807L || jM70508f == Long.MIN_VALUE) ? this.f24358a.m70512j() : jM70508f;
        if (bVar.m21155b()) {
            zM70520r = this.f24358a.m70520r(bVar.f24598b);
        } else {
            int i15 = bVar.f24601e;
            zM70520r = i15 != -1 && this.f24358a.m70520r(i15);
        }
        return new C4399n1(bVar, c4399n1.f24329b, c4399n1.f24330c, jM70508f, jM70504b, zM70520r, zM20857v, zM20859x, zM20858w);
    }

    /* renamed from: u */
    public final boolean m20856u(Object obj, AbstractC23998b0 abstractC23998b0) {
        int iM70505c = abstractC23998b0.mo19575h(obj, this.f24358a).m70505c();
        int iM70517o = this.f24358a.m70517o();
        if (iM70505c <= 0 || !this.f24358a.m70520r(iM70517o)) {
            return false;
        }
        return iM70505c > 1 || this.f24358a.m70508f(iM70517o) != Long.MIN_VALUE;
    }

    /* renamed from: v */
    public final boolean m20857v(InterfaceC4434l.b bVar) {
        return !bVar.m21155b() && bVar.f24601e == -1;
    }

    /* renamed from: w */
    public final boolean m20858w(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar, boolean z14) {
        int iMo19571b = abstractC23998b0.mo19571b(bVar.f24597a);
        return !abstractC23998b0.m70500n(abstractC23998b0.m70497f(iMo19571b, this.f24358a).f84271c, this.f24359b).f84301i && abstractC23998b0.m70502r(iMo19571b, this.f24358a, this.f24359b, this.f24364g, this.f24365h) && z14;
    }

    /* renamed from: x */
    public final boolean m20859x(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar) {
        if (m20857v(bVar)) {
            return abstractC23998b0.m70500n(abstractC23998b0.mo19575h(bVar.f24597a, this.f24358a).f84271c, this.f24359b).f84308p == abstractC23998b0.mo19571b(bVar.f24597a);
        }
        return false;
    }

    /* renamed from: y */
    public boolean m20860y(InterfaceC4433k interfaceC4433k) {
        C4381m1 c4381m1 = this.f24368k;
        return c4381m1 != null && c4381m1.f24186a == interfaceC4433k;
    }
}
