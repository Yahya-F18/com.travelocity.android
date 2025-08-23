package p200e5;

import java.util.List;
import nm3.AbstractC55507l0;
import p200e5.AbstractC23998b0;

/* compiled from: BasePlayer.java */
/* renamed from: e5.g */
/* loaded from: classes.dex */
public abstract class AbstractC24007g implements InterfaceC24027x {

    /* renamed from: a */
    public final AbstractC23998b0.c f84490a = new AbstractC23998b0.c();

    @Override // p200e5.InterfaceC24027x
    /* renamed from: E */
    public final boolean mo70614E() {
        AbstractC23998b0 abstractC23998b0Mo20952U = mo20952U();
        return !abstractC23998b0Mo20952U.m70501q() && abstractC23998b0Mo20952U.m70500n(mo20977h0(), this.f84490a).f84300h;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: F */
    public final boolean mo70615F() {
        return mo20974g0() == 3 && mo21007v() && mo20950T() == 0;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: I */
    public final void mo70616I() {
        m70639w0(mo20930D(), 12);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: K */
    public final boolean mo70617K() {
        AbstractC23998b0 abstractC23998b0Mo20952U = mo20952U();
        return !abstractC23998b0Mo20952U.m70501q() && abstractC23998b0Mo20952U.m70500n(mo20977h0(), this.f84490a).m70528f();
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: L */
    public final void mo70618L() {
        mo20992n(0, Integer.MAX_VALUE);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: M */
    public final void mo70619M() {
        m70637u0(mo20977h0(), 4);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: O */
    public final void mo70620O() {
        if (mo20952U().m70501q() || mo20973g()) {
            return;
        }
        boolean zMo70625c0 = mo70625c0();
        if (mo70617K() && !mo70614E()) {
            if (zMo70625c0) {
                m70640x0(7);
            }
        } else if (!zMo70625c0 || mo20938J() > mo21010x()) {
            m70636t0(0L, 7);
        } else {
            m70640x0(7);
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: S */
    public final boolean mo70621S() {
        AbstractC23998b0 abstractC23998b0Mo20952U = mo20952U();
        return !abstractC23998b0Mo20952U.m70501q() && abstractC23998b0Mo20952U.m70500n(mo20977h0(), this.f84490a).f84301i;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: W */
    public final void mo70622W() {
        if (mo20952U().m70501q() || mo20973g()) {
            return;
        }
        if (mo70631q()) {
            m70638v0(9);
        } else if (mo70617K() && mo70621S()) {
            m70637u0(mo20977h0(), 9);
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: Y */
    public final void mo70623Y(int i14, long j14) {
        mo21002s0(i14, j14, 10, false);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: c */
    public final void mo70624c() {
        mo20946Q(false);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: c0 */
    public final boolean mo70625c0() {
        return m70630p0() != -1;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: d0 */
    public final void mo70626d0(long j14) {
        m70636t0(j14, 5);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: f */
    public final void mo70627f() {
        mo20946Q(true);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: l0 */
    public final void mo70628l0() {
        m70639w0(-mo20993n0(), 11);
    }

    /* renamed from: o0 */
    public final int m70629o0() {
        AbstractC23998b0 abstractC23998b0Mo20952U = mo20952U();
        if (abstractC23998b0Mo20952U.m70501q()) {
            return -1;
        }
        return abstractC23998b0Mo20952U.mo19573e(mo20977h0(), m70632q0(), mo20985k0());
    }

    /* renamed from: p0 */
    public final int m70630p0() {
        AbstractC23998b0 abstractC23998b0Mo20952U = mo20952U();
        if (abstractC23998b0Mo20952U.m70501q()) {
            return -1;
        }
        return abstractC23998b0Mo20952U.mo19576l(mo20977h0(), m70632q0(), mo20985k0());
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: q */
    public final boolean mo70631q() {
        return m70629o0() != -1;
    }

    /* renamed from: q0 */
    public final int m70632q0() {
        int iMo20934G = mo20934G();
        if (iMo20934G == 1) {
            return 0;
        }
        return iMo20934G;
    }

    /* renamed from: r0 */
    public final void m70633r0(int i14) {
        mo21002s0(mo20977h0(), -9223372036854775807L, i14, true);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: s */
    public final boolean mo70634s(int i14) {
        return mo20959Z().m70772b(i14);
    }

    /* renamed from: s0 */
    public abstract void mo21002s0(int i14, long j14, int i15, boolean z14);

    @Override // p200e5.InterfaceC24027x
    /* renamed from: t */
    public final void mo70635t(C24023t c24023t) {
        m70642y0(AbstractC55507l0.m172889B(c24023t));
    }

    /* renamed from: t0 */
    public final void m70636t0(long j14, int i14) {
        mo21002s0(mo20977h0(), j14, i14, false);
    }

    /* renamed from: u0 */
    public final void m70637u0(int i14, int i15) {
        mo21002s0(i14, -9223372036854775807L, i15, false);
    }

    /* renamed from: v0 */
    public final void m70638v0(int i14) {
        int iM70629o0 = m70629o0();
        if (iM70629o0 == -1) {
            return;
        }
        if (iM70629o0 == mo20977h0()) {
            m70633r0(i14);
        } else {
            m70637u0(iM70629o0, i14);
        }
    }

    /* renamed from: w0 */
    public final void m70639w0(long j14, int i14) {
        long jMo20938J = mo20938J() + j14;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jMo20938J = Math.min(jMo20938J, duration);
        }
        m70636t0(Math.max(jMo20938J, 0L), i14);
    }

    /* renamed from: x0 */
    public final void m70640x0(int i14) {
        int iM70630p0 = m70630p0();
        if (iM70630p0 == -1) {
            return;
        }
        if (iM70630p0 == mo20977h0()) {
            m70633r0(i14);
        } else {
            m70637u0(iM70630p0, i14);
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: y */
    public final long mo70641y() {
        AbstractC23998b0 abstractC23998b0Mo20952U = mo20952U();
        if (abstractC23998b0Mo20952U.m70501q()) {
            return -9223372036854775807L;
        }
        return abstractC23998b0Mo20952U.m70500n(mo20977h0(), this.f84490a).m70526d();
    }

    /* renamed from: y0 */
    public final void m70642y0(List<C24023t> list) {
        mo20982j(list, true);
    }
}
