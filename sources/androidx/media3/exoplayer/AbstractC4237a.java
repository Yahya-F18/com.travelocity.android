package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.util.C4176a;
import p200e5.AbstractC23998b0;
import p632u5.InterfaceC74778d0;

/* compiled from: AbstractConcatenatedTimeline.java */
/* renamed from: androidx.media3.exoplayer.a */
/* loaded from: classes.dex */
public abstract class AbstractC4237a extends AbstractC23998b0 {

    /* renamed from: f */
    public final int f23259f;

    /* renamed from: g */
    public final InterfaceC74778d0 f23260g;

    /* renamed from: h */
    public final boolean f23261h;

    public AbstractC4237a(boolean z14, InterfaceC74778d0 interfaceC74778d0) {
        this.f23261h = z14;
        this.f23260g = interfaceC74778d0;
        this.f23259f = interfaceC74778d0.getLength();
    }

    /* renamed from: v */
    public static Object m19563v(Object obj) {
        return ((Pair) obj).second;
    }

    /* renamed from: w */
    public static Object m19564w(Object obj) {
        return ((Pair) obj).first;
    }

    /* renamed from: y */
    public static Object m19565y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* renamed from: A */
    public abstract int mo19566A(int i14);

    /* renamed from: B */
    public final int m19567B(int i14, boolean z14) {
        if (z14) {
            return this.f23260g.mo235061b(i14);
        }
        if (i14 < this.f23259f - 1) {
            return i14 + 1;
        }
        return -1;
    }

    /* renamed from: C */
    public final int m19568C(int i14, boolean z14) {
        if (z14) {
            return this.f23260g.mo235060a(i14);
        }
        if (i14 > 0) {
            return i14 - 1;
        }
        return -1;
    }

    /* renamed from: D */
    public abstract AbstractC23998b0 mo19569D(int i14);

    @Override // p200e5.AbstractC23998b0
    /* renamed from: a */
    public int mo19570a(boolean z14) {
        if (this.f23259f == 0) {
            return -1;
        }
        if (this.f23261h) {
            z14 = false;
        }
        int iMo235064e = z14 ? this.f23260g.mo235064e() : 0;
        while (mo19569D(iMo235064e).m70501q()) {
            iMo235064e = m19567B(iMo235064e, z14);
            if (iMo235064e == -1) {
                return -1;
            }
        }
        return mo19566A(iMo235064e) + mo19569D(iMo235064e).mo19570a(z14);
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: b */
    public final int mo19571b(Object obj) {
        int iMo19571b;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objM19564w = m19564w(obj);
        Object objM19563v = m19563v(obj);
        int iMo19579s = mo19579s(objM19564w);
        if (iMo19579s == -1 || (iMo19571b = mo19569D(iMo19579s).mo19571b(objM19563v)) == -1) {
            return -1;
        }
        return mo19583z(iMo19579s) + iMo19571b;
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: c */
    public int mo19572c(boolean z14) {
        int i14 = this.f23259f;
        if (i14 == 0) {
            return -1;
        }
        if (this.f23261h) {
            z14 = false;
        }
        int iMo235062c = z14 ? this.f23260g.mo235062c() : i14 - 1;
        while (mo19569D(iMo235062c).m70501q()) {
            iMo235062c = m19568C(iMo235062c, z14);
            if (iMo235062c == -1) {
                return -1;
            }
        }
        return mo19566A(iMo235062c) + mo19569D(iMo235062c).mo19572c(z14);
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: e */
    public int mo19573e(int i14, int i15, boolean z14) {
        if (this.f23261h) {
            if (i15 == 1) {
                i15 = 2;
            }
            z14 = false;
        }
        int iMo19581u = mo19581u(i14);
        int iMo19566A = mo19566A(iMo19581u);
        int iMo19573e = mo19569D(iMo19581u).mo19573e(i14 - iMo19566A, i15 != 2 ? i15 : 0, z14);
        if (iMo19573e != -1) {
            return iMo19566A + iMo19573e;
        }
        int iM19567B = m19567B(iMo19581u, z14);
        while (iM19567B != -1 && mo19569D(iM19567B).m70501q()) {
            iM19567B = m19567B(iM19567B, z14);
        }
        if (iM19567B != -1) {
            return mo19566A(iM19567B) + mo19569D(iM19567B).mo19570a(z14);
        }
        if (i15 == 2) {
            return mo19570a(z14);
        }
        return -1;
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: g */
    public final AbstractC23998b0.b mo19574g(int i14, AbstractC23998b0.b bVar, boolean z14) {
        int iMo19580t = mo19580t(i14);
        int iMo19566A = mo19566A(iMo19580t);
        mo19569D(iMo19580t).mo19574g(i14 - mo19583z(iMo19580t), bVar, z14);
        bVar.f84271c += iMo19566A;
        if (z14) {
            bVar.f84270b = m19565y(mo19582x(iMo19580t), C4176a.m19074e(bVar.f84270b));
        }
        return bVar;
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: h */
    public final AbstractC23998b0.b mo19575h(Object obj, AbstractC23998b0.b bVar) {
        Object objM19564w = m19564w(obj);
        Object objM19563v = m19563v(obj);
        int iMo19579s = mo19579s(objM19564w);
        int iMo19566A = mo19566A(iMo19579s);
        mo19569D(iMo19579s).mo19575h(objM19563v, bVar);
        bVar.f84271c += iMo19566A;
        bVar.f84270b = obj;
        return bVar;
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: l */
    public int mo19576l(int i14, int i15, boolean z14) {
        if (this.f23261h) {
            if (i15 == 1) {
                i15 = 2;
            }
            z14 = false;
        }
        int iMo19581u = mo19581u(i14);
        int iMo19566A = mo19566A(iMo19581u);
        int iMo19576l = mo19569D(iMo19581u).mo19576l(i14 - iMo19566A, i15 != 2 ? i15 : 0, z14);
        if (iMo19576l != -1) {
            return iMo19566A + iMo19576l;
        }
        int iM19568C = m19568C(iMo19581u, z14);
        while (iM19568C != -1 && mo19569D(iM19568C).m70501q()) {
            iM19568C = m19568C(iM19568C, z14);
        }
        if (iM19568C != -1) {
            return mo19566A(iM19568C) + mo19569D(iM19568C).mo19572c(z14);
        }
        if (i15 == 2) {
            return mo19572c(z14);
        }
        return -1;
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: m */
    public final Object mo19577m(int i14) {
        int iMo19580t = mo19580t(i14);
        return m19565y(mo19582x(iMo19580t), mo19569D(iMo19580t).mo19577m(i14 - mo19583z(iMo19580t)));
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: o */
    public final AbstractC23998b0.c mo19578o(int i14, AbstractC23998b0.c cVar, long j14) {
        int iMo19581u = mo19581u(i14);
        int iMo19566A = mo19566A(iMo19581u);
        int iMo19583z = mo19583z(iMo19581u);
        mo19569D(iMo19581u).mo19578o(i14 - iMo19566A, cVar, j14);
        Object objMo19582x = mo19582x(iMo19581u);
        if (!AbstractC23998b0.c.f84284r.equals(cVar.f84293a)) {
            objMo19582x = m19565y(objMo19582x, cVar.f84293a);
        }
        cVar.f84293a = objMo19582x;
        cVar.f84307o += iMo19583z;
        cVar.f84308p += iMo19583z;
        return cVar;
    }

    /* renamed from: s */
    public abstract int mo19579s(Object obj);

    /* renamed from: t */
    public abstract int mo19580t(int i14);

    /* renamed from: u */
    public abstract int mo19581u(int i14);

    /* renamed from: x */
    public abstract Object mo19582x(int i14);

    /* renamed from: z */
    public abstract int mo19583z(int i14);
}
