package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.InterfaceC4198l;
import androidx.media3.exoplayer.C4339e2;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.source.C4431i;
import androidx.media3.exoplayer.source.C4432j;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p200e5.AbstractC23998b0;
import p200e5.C24023t;
import p336j5.InterfaceC36146o;
import p425m5.C46288v3;
import p425m5.InterfaceC46179a;
import p632u5.C74793n;
import p632u5.C74794o;
import p632u5.InterfaceC74778d0;
import p765y5.InterfaceC84841b;

/* compiled from: MediaSourceList.java */
/* renamed from: androidx.media3.exoplayer.e2 */
/* loaded from: classes.dex */
public final class C4339e2 {

    /* renamed from: a */
    public final C46288v3 f23740a;

    /* renamed from: e */
    public final d f23744e;

    /* renamed from: h */
    public final InterfaceC46179a f23747h;

    /* renamed from: i */
    public final InterfaceC4198l f23748i;

    /* renamed from: k */
    public boolean f23750k;

    /* renamed from: l */
    public InterfaceC36146o f23751l;

    /* renamed from: j */
    public InterfaceC74778d0 f23749j = new InterfaceC74778d0.a(0);

    /* renamed from: c */
    public final IdentityHashMap<InterfaceC4433k, c> f23742c = new IdentityHashMap<>();

    /* renamed from: d */
    public final Map<Object, c> f23743d = new HashMap();

    /* renamed from: b */
    public final List<c> f23741b = new ArrayList();

    /* renamed from: f */
    public final HashMap<c, b> f23745f = new HashMap<>();

    /* renamed from: g */
    public final Set<c> f23746g = new HashSet();

    /* compiled from: MediaSourceList.java */
    /* renamed from: androidx.media3.exoplayer.e2$a */
    public final class a implements InterfaceC4435m, InterfaceC4327b {

        /* renamed from: d */
        public final c f23752d;

        public a(c cVar) {
            this.f23752d = cVar;
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: A */
        public void mo20065A(int i14, InterfaceC4434l.b bVar) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.z1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f25034d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20065A(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: C */
        public void mo20180C(int i14, InterfaceC4434l.b bVar, final C74793n c74793n, final C74794o c74794o) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.v1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f24837d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20180C(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second, c74793n, c74794o);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: D */
        public void mo20181D(int i14, InterfaceC4434l.b bVar, final C74794o c74794o) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.y1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f25028d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20181D(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second, c74794o);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: E */
        public void mo20066E(int i14, InterfaceC4434l.b bVar, final int i15) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.b2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f23575d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20066E(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second, i15);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: G */
        public void mo20068G(int i14, InterfaceC4434l.b bVar) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.d2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f23615d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20068G(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: H */
        public void mo20069H(int i14, InterfaceC4434l.b bVar, final Exception exc) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.w1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f25016d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20069H(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: I */
        public void mo20070I(int i14, InterfaceC4434l.b bVar) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.t1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f24792d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20070I(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second);
                    }
                });
            }
        }

        /* renamed from: W */
        public final Pair<Integer, InterfaceC4434l.b> m20182W(int i14, InterfaceC4434l.b bVar) {
            InterfaceC4434l.b bVar2 = null;
            if (bVar != null) {
                InterfaceC4434l.b bVarM20143n = C4339e2.m20143n(this.f23752d, bVar);
                if (bVarM20143n == null) {
                    return null;
                }
                bVar2 = bVarM20143n;
            }
            return Pair.create(Integer.valueOf(C4339e2.m20146s(this.f23752d, i14)), bVar2);
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: j */
        public void mo20183j(int i14, InterfaceC4434l.b bVar, final C74793n c74793n, final C74794o c74794o) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.x1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f25022d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20183j(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second, c74793n, c74794o);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: k */
        public void mo20184k(int i14, InterfaceC4434l.b bVar, final C74793n c74793n, final C74794o c74794o) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.a2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f23264d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20184k(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second, c74793n, c74794o);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: x */
        public void mo20185x(int i14, InterfaceC4434l.b bVar, final C74793n c74793n, final C74794o c74794o, final IOException iOException, final boolean z14) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.c2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f23590d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20185x(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second, c74793n, c74794o, iOException, z14);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: y */
        public void mo20071y(int i14, InterfaceC4434l.b bVar) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.u1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f24796d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20071y(((Integer) pair.first).intValue(), (InterfaceC4434l.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: z */
        public void mo20186z(int i14, InterfaceC4434l.b bVar, final C74794o c74794o) {
            final Pair<Integer, InterfaceC4434l.b> pairM20182W = m20182W(i14, bVar);
            if (pairM20182W != null) {
                C4339e2.this.f23748i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.s1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4339e2.a aVar = this.f24468d;
                        Pair pair = pairM20182W;
                        C4339e2.this.f23747h.mo20186z(((Integer) pair.first).intValue(), (InterfaceC4434l.b) C4176a.m19074e((InterfaceC4434l.b) pair.second), c74794o);
                    }
                });
            }
        }
    }

    /* compiled from: MediaSourceList.java */
    /* renamed from: androidx.media3.exoplayer.e2$b */
    public static final class b {

        /* renamed from: a */
        public final InterfaceC4434l f23754a;

        /* renamed from: b */
        public final InterfaceC4434l.c f23755b;

        /* renamed from: c */
        public final a f23756c;

        public b(InterfaceC4434l interfaceC4434l, InterfaceC4434l.c cVar, a aVar) {
            this.f23754a = interfaceC4434l;
            this.f23755b = cVar;
            this.f23756c = aVar;
        }
    }

    /* compiled from: MediaSourceList.java */
    /* renamed from: androidx.media3.exoplayer.e2$c */
    public static final class c implements InterfaceC4412q1 {

        /* renamed from: a */
        public final C4432j f23757a;

        /* renamed from: d */
        public int f23760d;

        /* renamed from: e */
        public boolean f23761e;

        /* renamed from: c */
        public final List<InterfaceC4434l.b> f23759c = new ArrayList();

        /* renamed from: b */
        public final Object f23758b = new Object();

        public c(InterfaceC4434l interfaceC4434l, boolean z14) {
            this.f23757a = new C4432j(interfaceC4434l, z14);
        }

        @Override // androidx.media3.exoplayer.InterfaceC4412q1
        /* renamed from: a */
        public Object mo20187a() {
            return this.f23758b;
        }

        @Override // androidx.media3.exoplayer.InterfaceC4412q1
        /* renamed from: b */
        public AbstractC23998b0 mo20188b() {
            return this.f23757a.m21146V();
        }

        /* renamed from: c */
        public void m20189c(int i14) {
            this.f23760d = i14;
            this.f23761e = false;
            this.f23759c.clear();
        }
    }

    /* compiled from: MediaSourceList.java */
    /* renamed from: androidx.media3.exoplayer.e2$d */
    public interface d {
        /* renamed from: d */
        void mo20190d();
    }

    public C4339e2(d dVar, InterfaceC46179a interfaceC46179a, InterfaceC4198l interfaceC4198l, C46288v3 c46288v3) {
        this.f23740a = c46288v3;
        this.f23744e = dVar;
        this.f23747h = interfaceC46179a;
        this.f23748i = interfaceC4198l;
    }

    /* renamed from: m */
    public static Object m20142m(Object obj) {
        return AbstractC4237a.m19563v(obj);
    }

    /* renamed from: n */
    public static InterfaceC4434l.b m20143n(c cVar, InterfaceC4434l.b bVar) {
        for (int i14 = 0; i14 < cVar.f23759c.size(); i14++) {
            if (cVar.f23759c.get(i14).f24600d == bVar.f24600d) {
                return bVar.m21154a(m20145p(cVar, bVar.f24597a));
            }
        }
        return null;
    }

    /* renamed from: o */
    public static Object m20144o(Object obj) {
        return AbstractC4237a.m19564w(obj);
    }

    /* renamed from: p */
    public static Object m20145p(c cVar, Object obj) {
        return AbstractC4237a.m19565y(cVar.f23758b, obj);
    }

    /* renamed from: s */
    public static int m20146s(c cVar, int i14) {
        return i14 + cVar.f23760d;
    }

    /* renamed from: A */
    public AbstractC23998b0 m20147A(int i14, int i15, InterfaceC74778d0 interfaceC74778d0) {
        C4176a.m19070a(i14 >= 0 && i14 <= i15 && i15 <= m20160r());
        this.f23749j = interfaceC74778d0;
        m20148B(i14, i15);
        return m20155i();
    }

    /* renamed from: B */
    public final void m20148B(int i14, int i15) {
        for (int i16 = i15 - 1; i16 >= i14; i16--) {
            c cVarRemove = this.f23741b.remove(i16);
            this.f23743d.remove(cVarRemove.f23758b);
            m20153g(i16, -cVarRemove.f23757a.m21146V().mo20394p());
            cVarRemove.f23761e = true;
            if (this.f23750k) {
                m20162u(cVarRemove);
            }
        }
    }

    /* renamed from: C */
    public AbstractC23998b0 m20149C(List<c> list, InterfaceC74778d0 interfaceC74778d0) {
        m20148B(0, this.f23741b.size());
        return m20152f(this.f23741b.size(), list, interfaceC74778d0);
    }

    /* renamed from: D */
    public AbstractC23998b0 m20150D(InterfaceC74778d0 interfaceC74778d0) {
        int iM20160r = m20160r();
        if (interfaceC74778d0.getLength() != iM20160r) {
            interfaceC74778d0 = interfaceC74778d0.mo235063d().mo235066g(0, iM20160r);
        }
        this.f23749j = interfaceC74778d0;
        return m20155i();
    }

    /* renamed from: E */
    public AbstractC23998b0 m20151E(int i14, int i15, List<C24023t> list) {
        C4176a.m19070a(i14 >= 0 && i14 <= i15 && i15 <= m20160r());
        C4176a.m19070a(list.size() == i15 - i14);
        for (int i16 = i14; i16 < i15; i16++) {
            this.f23741b.get(i16).f23757a.mo20408k(list.get(i16 - i14));
        }
        return m20155i();
    }

    /* renamed from: f */
    public AbstractC23998b0 m20152f(int i14, List<c> list, InterfaceC74778d0 interfaceC74778d0) {
        if (!list.isEmpty()) {
            this.f23749j = interfaceC74778d0;
            for (int i15 = i14; i15 < list.size() + i14; i15++) {
                c cVar = list.get(i15 - i14);
                if (i15 > 0) {
                    c cVar2 = this.f23741b.get(i15 - 1);
                    cVar.m20189c(cVar2.f23760d + cVar2.f23757a.m21146V().mo20394p());
                } else {
                    cVar.m20189c(0);
                }
                m20153g(i15, cVar.f23757a.m21146V().mo20394p());
                this.f23741b.add(i15, cVar);
                this.f23743d.put(cVar.f23758b, cVar);
                if (this.f23750k) {
                    m20165x(cVar);
                    if (this.f23742c.isEmpty()) {
                        this.f23746g.add(cVar);
                    } else {
                        m20156j(cVar);
                    }
                }
            }
        }
        return m20155i();
    }

    /* renamed from: g */
    public final void m20153g(int i14, int i15) {
        while (i14 < this.f23741b.size()) {
            this.f23741b.get(i14).f23760d += i15;
            i14++;
        }
    }

    /* renamed from: h */
    public InterfaceC4433k m20154h(InterfaceC4434l.b bVar, InterfaceC84841b interfaceC84841b, long j14) {
        Object objM20144o = m20144o(bVar.f24597a);
        InterfaceC4434l.b bVarM21154a = bVar.m21154a(m20142m(bVar.f24597a));
        c cVar = (c) C4176a.m19074e(this.f23743d.get(objM20144o));
        m20158l(cVar);
        cVar.f23759c.add(bVarM21154a);
        C4431i c4431iM21143S = cVar.f23757a.mo20409q(bVarM21154a, interfaceC84841b, j14);
        this.f23742c.put(c4431iM21143S, cVar);
        m20157k();
        return c4431iM21143S;
    }

    /* renamed from: i */
    public AbstractC23998b0 m20155i() {
        if (this.f23741b.isEmpty()) {
            return AbstractC23998b0.f84258a;
        }
        int iMo20394p = 0;
        for (int i14 = 0; i14 < this.f23741b.size(); i14++) {
            c cVar = this.f23741b.get(i14);
            cVar.f23760d = iMo20394p;
            iMo20394p += cVar.f23757a.m21146V().mo20394p();
        }
        return new C4351h2(this.f23741b, this.f23749j);
    }

    /* renamed from: j */
    public final void m20156j(c cVar) {
        b bVar = this.f23745f.get(cVar);
        if (bVar != null) {
            bVar.f23754a.mo21055n(bVar.f23755b);
        }
    }

    /* renamed from: k */
    public final void m20157k() {
        Iterator<c> it = this.f23746g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f23759c.isEmpty()) {
                m20156j(next);
                it.remove();
            }
        }
    }

    /* renamed from: l */
    public final void m20158l(c cVar) {
        this.f23746g.add(cVar);
        b bVar = this.f23745f.get(cVar);
        if (bVar != null) {
            bVar.f23754a.mo21054m(bVar.f23755b);
        }
    }

    /* renamed from: q */
    public InterfaceC74778d0 m20159q() {
        return this.f23749j;
    }

    /* renamed from: r */
    public int m20160r() {
        return this.f23741b.size();
    }

    /* renamed from: t */
    public boolean m20161t() {
        return this.f23750k;
    }

    /* renamed from: u */
    public final void m20162u(c cVar) {
        if (cVar.f23761e && cVar.f23759c.isEmpty()) {
            b bVar = (b) C4176a.m19074e(this.f23745f.remove(cVar));
            bVar.f23754a.mo21050e(bVar.f23755b);
            bVar.f23754a.mo21052i(bVar.f23756c);
            bVar.f23754a.mo21053l(bVar.f23756c);
            this.f23746g.remove(cVar);
        }
    }

    /* renamed from: v */
    public AbstractC23998b0 m20163v(int i14, int i15, int i16, InterfaceC74778d0 interfaceC74778d0) {
        C4176a.m19070a(i14 >= 0 && i14 <= i15 && i15 <= m20160r() && i16 >= 0);
        this.f23749j = interfaceC74778d0;
        if (i14 == i15 || i14 == i16) {
            return m20155i();
        }
        int iMin = Math.min(i14, i16);
        int iMax = Math.max(((i15 - i14) + i16) - 1, i15 - 1);
        int iMo20394p = this.f23741b.get(iMin).f23760d;
        C4197k0.m19217Q0(this.f23741b, i14, i15, i16);
        while (iMin <= iMax) {
            c cVar = this.f23741b.get(iMin);
            cVar.f23760d = iMo20394p;
            iMo20394p += cVar.f23757a.m21146V().mo20394p();
            iMin++;
        }
        return m20155i();
    }

    /* renamed from: w */
    public void m20164w(InterfaceC36146o interfaceC36146o) {
        C4176a.m19076g(!this.f23750k);
        this.f23751l = interfaceC36146o;
        for (int i14 = 0; i14 < this.f23741b.size(); i14++) {
            c cVar = this.f23741b.get(i14);
            m20165x(cVar);
            this.f23746g.add(cVar);
        }
        this.f23750k = true;
    }

    /* renamed from: x */
    public final void m20165x(c cVar) {
        C4432j c4432j = cVar.f23757a;
        InterfaceC4434l.c cVar2 = new InterfaceC4434l.c() { // from class: androidx.media3.exoplayer.r1
            @Override // androidx.media3.exoplayer.source.InterfaceC4434l.c
            /* renamed from: a */
            public final void mo20867a(InterfaceC4434l interfaceC4434l, AbstractC23998b0 abstractC23998b0) {
                this.f24382a.f23744e.mo20190d();
            }
        };
        a aVar = new a(cVar);
        this.f23745f.put(cVar, new b(c4432j, cVar2, aVar));
        c4432j.mo21048a(C4197k0.m19188C(), aVar);
        c4432j.mo21049c(C4197k0.m19188C(), aVar);
        c4432j.mo21051h(cVar2, this.f23751l, this.f23740a);
    }

    /* renamed from: y */
    public void m20166y() {
        for (b bVar : this.f23745f.values()) {
            try {
                bVar.f23754a.mo21050e(bVar.f23755b);
            } catch (RuntimeException e14) {
                C4203p.m19338d("MediaSourceList", "Failed to release child source.", e14);
            }
            bVar.f23754a.mo21052i(bVar.f23756c);
            bVar.f23754a.mo21053l(bVar.f23756c);
        }
        this.f23745f.clear();
        this.f23746g.clear();
        this.f23750k = false;
    }

    /* renamed from: z */
    public void m20167z(InterfaceC4433k interfaceC4433k) {
        c cVar = (c) C4176a.m19074e(this.f23742c.remove(interfaceC4433k));
        cVar.f23757a.mo20405d(interfaceC4433k);
        cVar.f23759c.remove(((C4431i) interfaceC4433k).f24575d);
        if (!this.f23742c.isEmpty()) {
            m20157k();
        }
        m20162u(cVar);
    }
}
