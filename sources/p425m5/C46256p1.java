package p425m5;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.C4165a;
import androidx.media3.common.C4171b;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4202o;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.common.util.InterfaceC4198l;
import androidx.media3.exoplayer.C4336e;
import androidx.media3.exoplayer.C4340f;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import com.google.android.gms.location.GeofenceStatusCodes;
import java.io.IOException;
import java.util.List;
import mm3.C52605m;
import nm3.AbstractC55507l0;
import nm3.AbstractC55510m0;
import nm3.C55528s0;
import p200e5.AbstractC23998b0;
import p200e5.C24004e0;
import p200e5.C24006f0;
import p200e5.C24012i0;
import p200e5.C24017n;
import p200e5.C24021r;
import p200e5.C24023t;
import p200e5.C24026w;
import p200e5.InterfaceC24027x;
import p261g5.C28880a;
import p261g5.C28881b;
import p425m5.InterfaceC46184b;
import p632u5.C74793n;
import p632u5.C74794o;

/* compiled from: DefaultAnalyticsCollector.java */
/* renamed from: m5.p1 */
/* loaded from: classes.dex */
public class C46256p1 implements InterfaceC46179a {

    /* renamed from: d */
    public final InterfaceC4182d f185539d;

    /* renamed from: e */
    public final AbstractC23998b0.b f185540e;

    /* renamed from: f */
    public final AbstractC23998b0.c f185541f;

    /* renamed from: g */
    public final a f185542g;

    /* renamed from: h */
    public final SparseArray<InterfaceC46184b.a> f185543h;

    /* renamed from: i */
    public C4202o<InterfaceC46184b> f185544i;

    /* renamed from: j */
    public InterfaceC24027x f185545j;

    /* renamed from: k */
    public InterfaceC4198l f185546k;

    /* renamed from: l */
    public boolean f185547l;

    /* compiled from: DefaultAnalyticsCollector.java */
    /* renamed from: m5.p1$a */
    public static final class a {

        /* renamed from: a */
        public final AbstractC23998b0.b f185548a;

        /* renamed from: b */
        public AbstractC55507l0<InterfaceC4434l.b> f185549b = AbstractC55507l0.m172888A();

        /* renamed from: c */
        public AbstractC55510m0<InterfaceC4434l.b, AbstractC23998b0> f185550c = AbstractC55510m0.m172918o();

        /* renamed from: d */
        public InterfaceC4434l.b f185551d;

        /* renamed from: e */
        public InterfaceC4434l.b f185552e;

        /* renamed from: f */
        public InterfaceC4434l.b f185553f;

        public a(AbstractC23998b0.b bVar) {
            this.f185548a = bVar;
        }

        /* renamed from: c */
        public static InterfaceC4434l.b m145833c(InterfaceC24027x interfaceC24027x, AbstractC55507l0<InterfaceC4434l.b> abstractC55507l0, InterfaceC4434l.b bVar, AbstractC23998b0.b bVar2) {
            AbstractC23998b0 abstractC23998b0Mo20952U = interfaceC24027x.mo20952U();
            int iMo21011z = interfaceC24027x.mo21011z();
            Object objMo19577m = abstractC23998b0Mo20952U.m70501q() ? null : abstractC23998b0Mo20952U.mo19577m(iMo21011z);
            int iM70506d = (interfaceC24027x.mo20973g() || abstractC23998b0Mo20952U.m70501q()) ? -1 : abstractC23998b0Mo20952U.m70497f(iMo21011z, bVar2).m70506d(C4197k0.m19219R0(interfaceC24027x.mo20938J()) - bVar2.m70516n());
            for (int i14 = 0; i14 < abstractC55507l0.size(); i14++) {
                InterfaceC4434l.b bVar3 = abstractC55507l0.get(i14);
                if (m145834i(bVar3, objMo19577m, interfaceC24027x.mo20973g(), interfaceC24027x.mo21000r(), interfaceC24027x.mo20927B(), iM70506d)) {
                    return bVar3;
                }
            }
            if (abstractC55507l0.isEmpty() && bVar != null && m145834i(bVar, objMo19577m, interfaceC24027x.mo20973g(), interfaceC24027x.mo21000r(), interfaceC24027x.mo20927B(), iM70506d)) {
                return bVar;
            }
            return null;
        }

        /* renamed from: i */
        public static boolean m145834i(InterfaceC4434l.b bVar, Object obj, boolean z14, int i14, int i15, int i16) {
            if (!bVar.f24597a.equals(obj)) {
                return false;
            }
            if (z14 && bVar.f24598b == i14 && bVar.f24599c == i15) {
                return true;
            }
            return !z14 && bVar.f24598b == -1 && bVar.f24601e == i16;
        }

        /* renamed from: b */
        public final void m145835b(AbstractC55510m0.a<InterfaceC4434l.b, AbstractC23998b0> aVar, InterfaceC4434l.b bVar, AbstractC23998b0 abstractC23998b0) {
            if (bVar == null) {
                return;
            }
            if (abstractC23998b0.mo19571b(bVar.f24597a) != -1) {
                aVar.m172937f(bVar, abstractC23998b0);
                return;
            }
            AbstractC23998b0 abstractC23998b02 = this.f185550c.get(bVar);
            if (abstractC23998b02 != null) {
                aVar.m172937f(bVar, abstractC23998b02);
            }
        }

        /* renamed from: d */
        public InterfaceC4434l.b m145836d() {
            return this.f185551d;
        }

        /* renamed from: e */
        public InterfaceC4434l.b m145837e() {
            if (this.f185549b.isEmpty()) {
                return null;
            }
            return (InterfaceC4434l.b) C55528s0.m173034e(this.f185549b);
        }

        /* renamed from: f */
        public AbstractC23998b0 m145838f(InterfaceC4434l.b bVar) {
            return this.f185550c.get(bVar);
        }

        /* renamed from: g */
        public InterfaceC4434l.b m145839g() {
            return this.f185552e;
        }

        /* renamed from: h */
        public InterfaceC4434l.b m145840h() {
            return this.f185553f;
        }

        /* renamed from: j */
        public void m145841j(InterfaceC24027x interfaceC24027x) {
            this.f185551d = m145833c(interfaceC24027x, this.f185549b, this.f185552e, this.f185548a);
        }

        /* renamed from: k */
        public void m145842k(List<InterfaceC4434l.b> list, InterfaceC4434l.b bVar, InterfaceC24027x interfaceC24027x) {
            this.f185549b = AbstractC55507l0.m172900u(list);
            if (!list.isEmpty()) {
                this.f185552e = list.get(0);
                this.f185553f = (InterfaceC4434l.b) C4176a.m19074e(bVar);
            }
            if (this.f185551d == null) {
                this.f185551d = m145833c(interfaceC24027x, this.f185549b, this.f185552e, this.f185548a);
            }
            m145844m(interfaceC24027x.mo20952U());
        }

        /* renamed from: l */
        public void m145843l(InterfaceC24027x interfaceC24027x) {
            this.f185551d = m145833c(interfaceC24027x, this.f185549b, this.f185552e, this.f185548a);
            m145844m(interfaceC24027x.mo20952U());
        }

        /* renamed from: m */
        public final void m145844m(AbstractC23998b0 abstractC23998b0) {
            AbstractC55510m0.a<InterfaceC4434l.b, AbstractC23998b0> aVarM172914a = AbstractC55510m0.m172914a();
            if (this.f185549b.isEmpty()) {
                m145835b(aVarM172914a, this.f185552e, abstractC23998b0);
                if (!C52605m.m165271a(this.f185553f, this.f185552e)) {
                    m145835b(aVarM172914a, this.f185553f, abstractC23998b0);
                }
                if (!C52605m.m165271a(this.f185551d, this.f185552e) && !C52605m.m165271a(this.f185551d, this.f185553f)) {
                    m145835b(aVarM172914a, this.f185551d, abstractC23998b0);
                }
            } else {
                for (int i14 = 0; i14 < this.f185549b.size(); i14++) {
                    m145835b(aVarM172914a, this.f185549b.get(i14), abstractC23998b0);
                }
                if (!this.f185549b.contains(this.f185551d)) {
                    m145835b(aVarM172914a, this.f185551d, abstractC23998b0);
                }
            }
            this.f185550c = aVarM172914a.m172934c();
        }
    }

    public C46256p1(InterfaceC4182d interfaceC4182d) {
        this.f185539d = (InterfaceC4182d) C4176a.m19074e(interfaceC4182d);
        this.f185544i = new C4202o<>(C4197k0.m19226V(), interfaceC4182d, new C4202o.b() { // from class: m5.v
            @Override // androidx.media3.common.util.C4202o.b
            /* renamed from: a */
            public final void mo19331a(Object obj, C24021r c24021r) {
                C46256p1.m145785T0((InterfaceC46184b) obj, c24021r);
            }
        });
        AbstractC23998b0.b bVar = new AbstractC23998b0.b();
        this.f185540e = bVar;
        this.f185541f = new AbstractC23998b0.c();
        this.f185542g = new a(bVar);
        this.f185543h = new SparseArray<>();
    }

    /* renamed from: H0 */
    public static /* synthetic */ void m145763H0(InterfaceC46184b.a aVar, String str, long j14, long j15, InterfaceC46184b interfaceC46184b) {
        interfaceC46184b.m145717v(aVar, str, j14);
        interfaceC46184b.m145656B(aVar, str, j15, j14);
    }

    /* renamed from: O */
    public static /* synthetic */ void m145774O(InterfaceC46184b.a aVar, C24012i0 c24012i0, InterfaceC46184b interfaceC46184b) {
        interfaceC46184b.mo145665K(aVar, c24012i0);
        interfaceC46184b.m145711s(aVar, c24012i0.f84502a, c24012i0.f84503b, c24012i0.f84504c, c24012i0.f84505d);
    }

    /* renamed from: P */
    public static /* synthetic */ void m145776P(InterfaceC46184b.a aVar, String str, long j14, long j15, InterfaceC46184b interfaceC46184b) {
        interfaceC46184b.m145695j0(aVar, str, j14);
        interfaceC46184b.m145683c0(aVar, str, j15, j14);
    }

    /* renamed from: Q */
    public static /* synthetic */ void m145778Q(InterfaceC46184b.a aVar, int i14, InterfaceC24027x.e eVar, InterfaceC24027x.e eVar2, InterfaceC46184b interfaceC46184b) {
        interfaceC46184b.m145689g(aVar, i14);
        interfaceC46184b.mo145709r(aVar, eVar, eVar2, i14);
    }

    /* renamed from: S0 */
    public static /* synthetic */ void m145783S0(InterfaceC46184b.a aVar, int i14, InterfaceC46184b interfaceC46184b) {
        interfaceC46184b.m145691h0(aVar);
        interfaceC46184b.m145710r0(aVar, i14);
    }

    /* renamed from: Y */
    public static /* synthetic */ void m145793Y(InterfaceC46184b.a aVar, C4165a c4165a, C4340f c4340f, InterfaceC46184b interfaceC46184b) {
        interfaceC46184b.m145704o0(aVar, c4165a);
        interfaceC46184b.m145674V(aVar, c4165a, c4340f);
    }

    /* renamed from: l0 */
    public static /* synthetic */ void m145806l0(InterfaceC46184b.a aVar, C4165a c4165a, C4340f c4340f, InterfaceC46184b interfaceC46184b) {
        interfaceC46184b.m145679a0(aVar, c4165a);
        interfaceC46184b.m145657C(aVar, c4165a, c4340f);
    }

    /* renamed from: r0 */
    public static /* synthetic */ void m145812r0(InterfaceC46184b.a aVar, boolean z14, InterfaceC46184b interfaceC46184b) {
        interfaceC46184b.m145720w0(aVar, z14);
        interfaceC46184b.m145715u(aVar, z14);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
    /* renamed from: A */
    public final void mo20065A(int i14, InterfaceC4434l.b bVar) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1027, new C4202o.a() { // from class: m5.e1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145678a(aVarM145825d1);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: B */
    public final void mo145629B(List<InterfaceC4434l.b> list, InterfaceC4434l.b bVar) {
        this.f185542g.m145842k(list, bVar, (InterfaceC24027x) C4176a.m19074e(this.f185545j));
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4435m
    /* renamed from: C */
    public final void mo20180C(int i14, InterfaceC4434l.b bVar, final C74793n c74793n, final C74794o c74794o) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1002, new C4202o.a() { // from class: m5.x0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145696k(aVarM145825d1, c74793n, c74794o);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4435m
    /* renamed from: D */
    public final void mo20181D(int i14, InterfaceC4434l.b bVar, final C74794o c74794o) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION, new C4202o.a() { // from class: m5.q0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).mo145714t0(aVarM145825d1, c74794o);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
    /* renamed from: E */
    public final void mo20066E(int i14, InterfaceC4434l.b bVar, final int i15) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1022, new C4202o.a() { // from class: m5.y0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                C46256p1.m145783S0(aVarM145825d1, i15, (InterfaceC46184b) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
    /* renamed from: G */
    public final void mo20068G(int i14, InterfaceC4434l.b bVar) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1026, new C4202o.a() { // from class: m5.h1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145702n0(aVarM145825d1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
    /* renamed from: H */
    public final void mo20069H(int i14, InterfaceC4434l.b bVar, final Exception exc) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1024, new C4202o.a() { // from class: m5.z0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145658D(aVarM145825d1, exc);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
    /* renamed from: I */
    public final void mo20070I(int i14, InterfaceC4434l.b bVar) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1025, new C4202o.a() { // from class: m5.i1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145722y(aVarM145825d1);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: N */
    public void mo145630N(final InterfaceC24027x interfaceC24027x, Looper looper) {
        C4176a.m19076g(this.f185545j == null || this.f185542g.f185549b.isEmpty());
        this.f185545j = (InterfaceC24027x) C4176a.m19074e(interfaceC24027x);
        this.f185546k = this.f185539d.mo19089b(looper, null);
        this.f185544i = this.f185544i.m19323e(looper, new C4202o.b() { // from class: m5.h
            @Override // androidx.media3.common.util.C4202o.b
            /* renamed from: a */
            public final void mo19331a(Object obj, C24021r c24021r) {
                InterfaceC46184b interfaceC46184b = (InterfaceC46184b) obj;
                interfaceC46184b.mo145670R(interfaceC24027x, new InterfaceC46184b.b(c24021r, this.f185485a.f185543h));
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: U */
    public void mo145631U(InterfaceC46184b interfaceC46184b) {
        C4176a.m19074e(interfaceC46184b);
        this.f185544i.m19321c(interfaceC46184b);
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: Z */
    public final void mo145632Z() {
        if (this.f185547l) {
            return;
        }
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        this.f185547l = true;
        m145831i1(aVarM145821Z0, -1, new C4202o.a() { // from class: m5.e0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145685d0(aVarM145821Z0);
            }
        });
    }

    /* renamed from: Z0 */
    public final InterfaceC46184b.a m145821Z0() {
        return m145822a1(this.f185542g.m145836d());
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: a */
    public void mo145633a(final AudioSink.C4246a c4246a) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1031, new C4202o.a() { // from class: m5.d0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145723z(aVarM145827f1, c4246a);
            }
        });
    }

    /* renamed from: a1 */
    public final InterfaceC46184b.a m145822a1(InterfaceC4434l.b bVar) {
        C4176a.m19074e(this.f185545j);
        AbstractC23998b0 abstractC23998b0M145838f = bVar == null ? null : this.f185542g.m145838f(bVar);
        if (bVar != null && abstractC23998b0M145838f != null) {
            return m145823b1(abstractC23998b0M145838f, abstractC23998b0M145838f.mo19575h(bVar.f24597a, this.f185540e).f84271c, bVar);
        }
        int iMo20977h0 = this.f185545j.mo20977h0();
        AbstractC23998b0 abstractC23998b0Mo20952U = this.f185545j.mo20952U();
        if (iMo20977h0 >= abstractC23998b0Mo20952U.mo20394p()) {
            abstractC23998b0Mo20952U = AbstractC23998b0.f84258a;
        }
        return m145823b1(abstractC23998b0Mo20952U, iMo20977h0, null);
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: b */
    public void mo145634b(final AudioSink.C4246a c4246a) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1032, new C4202o.a() { // from class: m5.k1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145712s0(aVarM145827f1, c4246a);
            }
        });
    }

    /* renamed from: b1 */
    public final InterfaceC46184b.a m145823b1(AbstractC23998b0 abstractC23998b0, int i14, InterfaceC4434l.b bVar) {
        InterfaceC4434l.b bVar2 = abstractC23998b0.m70501q() ? null : bVar;
        long jElapsedRealtime = this.f185539d.elapsedRealtime();
        boolean z14 = abstractC23998b0.equals(this.f185545j.mo20952U()) && i14 == this.f185545j.mo20977h0();
        long jM70524b = 0;
        if (bVar2 == null || !bVar2.m21155b()) {
            if (z14) {
                jM70524b = this.f185545j.mo20971f0();
            } else if (!abstractC23998b0.m70501q()) {
                jM70524b = abstractC23998b0.m70500n(i14, this.f185541f).m70524b();
            }
        } else if (z14 && this.f185545j.mo21000r() == bVar2.f24598b && this.f185545j.mo20927B() == bVar2.f24599c) {
            jM70524b = this.f185545j.mo20938J();
        }
        return new InterfaceC46184b.a(jElapsedRealtime, abstractC23998b0, i14, bVar2, jM70524b, this.f185545j.mo20952U(), this.f185545j.mo20977h0(), this.f185542g.m145836d(), this.f185545j.mo20938J(), this.f185545j.mo20979i());
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: c */
    public final void mo145635c(final Exception exc) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1014, new C4202o.a() { // from class: m5.n0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145693i0(aVarM145827f1, exc);
            }
        });
    }

    /* renamed from: c1 */
    public final InterfaceC46184b.a m145824c1() {
        return m145822a1(this.f185542g.m145837e());
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: d */
    public final void mo145636d(final String str) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1019, new C4202o.a() { // from class: m5.p
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145719w(aVarM145827f1, str);
            }
        });
    }

    /* renamed from: d1 */
    public final InterfaceC46184b.a m145825d1(int i14, InterfaceC4434l.b bVar) {
        C4176a.m19074e(this.f185545j);
        if (bVar != null) {
            return this.f185542g.m145838f(bVar) != null ? m145822a1(bVar) : m145823b1(AbstractC23998b0.f84258a, i14, bVar);
        }
        AbstractC23998b0 abstractC23998b0Mo20952U = this.f185545j.mo20952U();
        if (i14 >= abstractC23998b0Mo20952U.mo20394p()) {
            abstractC23998b0Mo20952U = AbstractC23998b0.f84258a;
        }
        return m145823b1(abstractC23998b0Mo20952U, i14, null);
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: e */
    public final void mo145637e(final String str) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1012, new C4202o.a() { // from class: m5.m1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145655A(aVarM145827f1, str);
            }
        });
    }

    /* renamed from: e1 */
    public final InterfaceC46184b.a m145826e1() {
        return m145822a1(this.f185542g.m145839g());
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: f */
    public final void mo145638f(final String str, final long j14, final long j15) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1008, new C4202o.a() { // from class: m5.m
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                C46256p1.m145763H0(aVarM145827f1, str, j15, j14, (InterfaceC46184b) obj);
            }
        });
    }

    /* renamed from: f1 */
    public final InterfaceC46184b.a m145827f1() {
        return m145822a1(this.f185542g.m145840h());
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: g */
    public final void mo145639g(final C4336e c4336e) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1007, new C4202o.a() { // from class: m5.f1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145718v0(aVarM145827f1, c4336e);
            }
        });
    }

    /* renamed from: g1 */
    public final InterfaceC46184b.a m145828g1(PlaybackException playbackException) {
        InterfaceC4434l.b bVar;
        return (!(playbackException instanceof ExoPlaybackException) || (bVar = ((ExoPlaybackException) playbackException).f23248q) == null) ? m145821Z0() : m145822a1(bVar);
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: h */
    public final void mo145640h(final C4336e c4336e) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1015, new C4202o.a() { // from class: m5.h0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145660F(aVarM145827f1, c4336e);
            }
        });
    }

    /* renamed from: h1 */
    public final void m145829h1() {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 1028, new C4202o.a() { // from class: m5.s0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145677Z(aVarM145821Z0);
            }
        });
        this.f185544i.m19327i();
    }

    @Override // p765y5.InterfaceC84843d.a
    /* renamed from: i */
    public final void mo145830i(final int i14, final long j14, final long j15) {
        final InterfaceC46184b.a aVarM145824c1 = m145824c1();
        m145831i1(aVarM145824c1, 1006, new C4202o.a() { // from class: m5.g1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).mo145686e(aVarM145824c1, i14, j14, j15);
            }
        });
    }

    /* renamed from: i1 */
    public final void m145831i1(InterfaceC46184b.a aVar, int i14, C4202o.a<InterfaceC46184b> aVar2) {
        this.f185543h.put(i14, aVar);
        this.f185544i.m19329k(i14, aVar2);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4435m
    /* renamed from: j */
    public final void mo20183j(int i14, InterfaceC4434l.b bVar, final C74793n c74793n, final C74794o c74794o) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1000, new C4202o.a() { // from class: m5.t0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145669Q(aVarM145825d1, c74793n, c74794o);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4435m
    /* renamed from: k */
    public final void mo20184k(int i14, InterfaceC4434l.b bVar, final C74793n c74793n, final C74794o c74794o) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1001, new C4202o.a() { // from class: m5.a1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145672T(aVarM145825d1, c74793n, c74794o);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: l */
    public final void mo145641l(final C4165a c4165a, final C4340f c4340f) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1009, new C4202o.a() { // from class: m5.f0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                C46256p1.m145793Y(aVarM145827f1, c4165a, c4340f, (InterfaceC46184b) obj);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: m */
    public final void mo145642m(final C4336e c4336e) {
        final InterfaceC46184b.a aVarM145826e1 = m145826e1();
        m145831i1(aVarM145826e1, 1013, new C4202o.a() { // from class: m5.z
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145667N(aVarM145826e1, c4336e);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: n */
    public final void mo145643n(final int i14, final long j14) {
        final InterfaceC46184b.a aVarM145826e1 = m145826e1();
        m145831i1(aVarM145826e1, 1018, new C4202o.a() { // from class: m5.q
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145688f0(aVarM145826e1, i14, j14);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: o */
    public final void mo145644o(final Exception exc) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1029, new C4202o.a() { // from class: m5.l0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145687e0(aVarM145827f1, exc);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onAvailableCommandsChanged(final InterfaceC24027x.b bVar) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 13, new C4202o.a() { // from class: m5.n1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145699m(aVarM145821Z0, bVar);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onCues(final List<C28880a> list) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 27, new C4202o.a() { // from class: m5.u
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145676Y(aVarM145821Z0, list);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onDeviceInfoChanged(final C24017n c24017n) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 29, new C4202o.a() { // from class: m5.b0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145673U(aVarM145821Z0, c24017n);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onDeviceVolumeChanged(final int i14, final boolean z14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 30, new C4202o.a() { // from class: m5.s
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145690h(aVarM145821Z0, i14, z14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onIsLoadingChanged(final boolean z14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 3, new C4202o.a() { // from class: m5.l1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                C46256p1.m145812r0(aVarM145821Z0, z14, (InterfaceC46184b) obj);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onIsPlayingChanged(final boolean z14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 7, new C4202o.a() { // from class: m5.l
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).mo65636k0(aVarM145821Z0, z14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onMediaItemTransition(final C24023t c24023t, final int i14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 1, new C4202o.a() { // from class: m5.d
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145692i(aVarM145821Z0, c24023t, i14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onMediaMetadataChanged(final C4171b c4171b) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 14, new C4202o.a() { // from class: m5.u0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145661G(aVarM145821Z0, c4171b);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onMetadata(final Metadata metadata) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 28, new C4202o.a() { // from class: m5.j
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145703o(aVarM145821Z0, metadata);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onPlayWhenReadyChanged(final boolean z14, final int i14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 5, new C4202o.a() { // from class: m5.t
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145664J(aVarM145821Z0, z14, i14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onPlaybackParametersChanged(final C24026w c24026w) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 12, new C4202o.a() { // from class: m5.c
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145705p(aVarM145821Z0, c24026w);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onPlaybackStateChanged(final int i14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 4, new C4202o.a() { // from class: m5.a0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).mo145682c(aVarM145821Z0, i14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onPlaybackSuppressionReasonChanged(final int i14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 6, new C4202o.a() { // from class: m5.o
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145706p0(aVarM145821Z0, i14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onPlayerError(final PlaybackException playbackException) {
        final InterfaceC46184b.a aVarM145828g1 = m145828g1(playbackException);
        m145831i1(aVarM145828g1, 10, new C4202o.a() { // from class: m5.x
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).mo65635W(aVarM145828g1, playbackException);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onPlayerErrorChanged(final PlaybackException playbackException) {
        final InterfaceC46184b.a aVarM145828g1 = m145828g1(playbackException);
        m145831i1(aVarM145828g1, 10, new C4202o.a() { // from class: m5.r
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145701n(aVarM145828g1, playbackException);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onPlayerStateChanged(final boolean z14, final int i14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, -1, new C4202o.a() { // from class: m5.i
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145721x(aVarM145821Z0, z14, i14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onPositionDiscontinuity(int i14) {
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onRepeatModeChanged(final int i14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 8, new C4202o.a() { // from class: m5.k0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145671S(aVarM145821Z0, i14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onShuffleModeEnabledChanged(final boolean z14) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 9, new C4202o.a() { // from class: m5.o0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145680b(aVarM145821Z0, z14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onSkipSilenceEnabledChanged(final boolean z14) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 23, new C4202o.a() { // from class: m5.v0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145675X(aVarM145827f1, z14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onSurfaceSizeChanged(final int i14, final int i15) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 24, new C4202o.a() { // from class: m5.p0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145681b0(aVarM145827f1, i14, i15);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onTimelineChanged(AbstractC23998b0 abstractC23998b0, final int i14) {
        this.f185542g.m145843l((InterfaceC24027x) C4176a.m19074e(this.f185545j));
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 0, new C4202o.a() { // from class: m5.o1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145662H(aVarM145821Z0, i14);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onTrackSelectionParametersChanged(final C24004e0 c24004e0) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 19, new C4202o.a() { // from class: m5.r0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145708q0(aVarM145821Z0, c24004e0);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onTracksChanged(final C24006f0 c24006f0) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 2, new C4202o.a() { // from class: m5.n
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145668O(aVarM145821Z0, c24006f0);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onVideoSizeChanged(final C24012i0 c24012i0) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 25, new C4202o.a() { // from class: m5.b1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                C46256p1.m145774O(aVarM145827f1, c24012i0, (InterfaceC46184b) obj);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onVolumeChanged(final float f14) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 22, new C4202o.a() { // from class: m5.e
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145666M(aVarM145827f1, f14);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: p */
    public final void mo145645p(final long j14, final int i14) {
        final InterfaceC46184b.a aVarM145826e1 = m145826e1();
        m145831i1(aVarM145826e1, 1021, new C4202o.a() { // from class: m5.w
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145716u0(aVarM145826e1, j14, i14);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: q */
    public final void mo145646q(final String str, final long j14, final long j15) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1016, new C4202o.a() { // from class: m5.m0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                C46256p1.m145776P(aVarM145827f1, str, j15, j14, (InterfaceC46184b) obj);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: r */
    public final void mo145647r(final long j14) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1010, new C4202o.a() { // from class: m5.k
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145697l(aVarM145827f1, j14);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    public void release() {
        ((InterfaceC4198l) C4176a.m19078i(this.f185546k)).mo19103i(new Runnable() { // from class: m5.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f185493d.m145829h1();
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: s */
    public final void mo145648s(final Exception exc) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1030, new C4202o.a() { // from class: m5.f
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145684d(aVarM145827f1, exc);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: t */
    public final void mo145649t(final Object obj, final long j14) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 26, new C4202o.a() { // from class: m5.c1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj2) {
                ((InterfaceC46184b) obj2).mo145713t(aVarM145827f1, obj, j14);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: u */
    public final void mo145650u(final C4165a c4165a, final C4340f c4340f) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1017, new C4202o.a() { // from class: m5.c0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                C46256p1.m145806l0(aVarM145827f1, c4165a, c4340f, (InterfaceC46184b) obj);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: v */
    public final void mo145651v(final C4336e c4336e) {
        final InterfaceC46184b.a aVarM145826e1 = m145826e1();
        m145831i1(aVarM145826e1, 1020, new C4202o.a() { // from class: m5.y
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).mo145663I(aVarM145826e1, c4336e);
            }
        });
    }

    @Override // p425m5.InterfaceC46179a
    /* renamed from: w */
    public final void mo145652w(final int i14, final long j14, final long j15) {
        final InterfaceC46184b.a aVarM145827f1 = m145827f1();
        m145831i1(aVarM145827f1, 1011, new C4202o.a() { // from class: m5.g
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145707q(aVarM145827f1, i14, j14, j15);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4435m
    /* renamed from: x */
    public final void mo20185x(int i14, InterfaceC4434l.b bVar, final C74793n c74793n, final C74794o c74794o, final IOException iOException, final boolean z14) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1003, new C4202o.a() { // from class: m5.w0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).mo145698l0(aVarM145825d1, c74793n, c74794o, iOException, z14);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
    /* renamed from: y */
    public final void mo20071y(int i14, InterfaceC4434l.b bVar) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1023, new C4202o.a() { // from class: m5.j1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145659E(aVarM145825d1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4435m
    /* renamed from: z */
    public final void mo20186z(int i14, InterfaceC4434l.b bVar, final C74794o c74794o) {
        final InterfaceC46184b.a aVarM145825d1 = m145825d1(i14, bVar);
        m145831i1(aVarM145825d1, 1005, new C4202o.a() { // from class: m5.d1
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145700m0(aVarM145825d1, c74794o);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public final void onPositionDiscontinuity(final InterfaceC24027x.e eVar, final InterfaceC24027x.e eVar2, final int i14) {
        if (i14 == 1) {
            this.f185547l = false;
        }
        this.f185542g.m145841j((InterfaceC24027x) C4176a.m19074e(this.f185545j));
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 11, new C4202o.a() { // from class: m5.g0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                C46256p1.m145778Q(aVarM145821Z0, i14, eVar, eVar2, (InterfaceC46184b) obj);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onCues(final C28881b c28881b) {
        final InterfaceC46184b.a aVarM145821Z0 = m145821Z0();
        m145831i1(aVarM145821Z0, 27, new C4202o.a() { // from class: m5.j0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC46184b) obj).m145694j(aVarM145821Z0, c28881b);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onRenderedFirstFrame() {
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onLoadingChanged(boolean z14) {
    }

    /* renamed from: T0 */
    public static /* synthetic */ void m145785T0(InterfaceC46184b interfaceC46184b, C24021r c24021r) {
    }

    @Override // p200e5.InterfaceC24027x.d
    public void onEvents(InterfaceC24027x interfaceC24027x, InterfaceC24027x.c cVar) {
    }
}
