package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import p200e5.AbstractC23998b0;
import p336j5.InterfaceC36146o;
import p632u5.C74793n;
import p632u5.C74794o;

/* compiled from: CompositeMediaSource.java */
/* renamed from: androidx.media3.exoplayer.source.c */
/* loaded from: classes.dex */
public abstract class AbstractC4425c<T> extends AbstractC4423a {

    /* renamed from: h */
    public final HashMap<T, b<T>> f24521h = new HashMap<>();

    /* renamed from: i */
    public Handler f24522i;

    /* renamed from: j */
    public InterfaceC36146o f24523j;

    /* compiled from: CompositeMediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.c$a */
    public final class a implements InterfaceC4435m, InterfaceC4327b {

        /* renamed from: d */
        public final T f24524d;

        /* renamed from: e */
        public InterfaceC4435m.a f24525e;

        /* renamed from: f */
        public InterfaceC4327b.a f24526f;

        public a(T t14) {
            this.f24525e = AbstractC4425c.this.m21059u(null);
            this.f24526f = AbstractC4425c.this.m21057s(null);
            this.f24524d = t14;
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: A */
        public void mo20065A(int i14, InterfaceC4434l.b bVar) {
            if (m21091i(i14, bVar)) {
                this.f24526f.m20084m();
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: C */
        public void mo20180C(int i14, InterfaceC4434l.b bVar, C74793n c74793n, C74794o c74794o) {
            if (m21091i(i14, bVar)) {
                this.f24525e.m21167l(c74793n, m21090J(c74794o, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: D */
        public void mo20181D(int i14, InterfaceC4434l.b bVar, C74794o c74794o) {
            if (m21091i(i14, bVar)) {
                this.f24525e.m21164i(m21090J(c74794o, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: E */
        public void mo20066E(int i14, InterfaceC4434l.b bVar, int i15) {
            if (m21091i(i14, bVar)) {
                this.f24526f.m20082k(i15);
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: G */
        public void mo20068G(int i14, InterfaceC4434l.b bVar) {
            if (m21091i(i14, bVar)) {
                this.f24526f.m20080i();
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: H */
        public void mo20069H(int i14, InterfaceC4434l.b bVar, Exception exc) {
            if (m21091i(i14, bVar)) {
                this.f24526f.m20083l(exc);
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: I */
        public void mo20070I(int i14, InterfaceC4434l.b bVar) {
            if (m21091i(i14, bVar)) {
                this.f24526f.m20081j();
            }
        }

        /* renamed from: J */
        public final C74794o m21090J(C74794o c74794o, InterfaceC4434l.b bVar) {
            long jMo21087E = AbstractC4425c.this.mo21087E(this.f24524d, c74794o.f302394f, bVar);
            long jMo21087E2 = AbstractC4425c.this.mo21087E(this.f24524d, c74794o.f302395g, bVar);
            return (jMo21087E == c74794o.f302394f && jMo21087E2 == c74794o.f302395g) ? c74794o : new C74794o(c74794o.f302389a, c74794o.f302390b, c74794o.f302391c, c74794o.f302392d, c74794o.f302393e, jMo21087E, jMo21087E2);
        }

        /* renamed from: i */
        public final boolean m21091i(int i14, InterfaceC4434l.b bVar) {
            InterfaceC4434l.b bVarMo21041D;
            if (bVar != null) {
                bVarMo21041D = AbstractC4425c.this.mo21041D(this.f24524d, bVar);
                if (bVarMo21041D == null) {
                    return false;
                }
            } else {
                bVarMo21041D = null;
            }
            int iMo21088F = AbstractC4425c.this.mo21088F(this.f24524d, i14);
            InterfaceC4435m.a aVar = this.f24525e;
            if (aVar.f24602a != iMo21088F || !C4197k0.m19242c(aVar.f24603b, bVarMo21041D)) {
                this.f24525e = AbstractC4425c.this.m21058t(iMo21088F, bVarMo21041D);
            }
            InterfaceC4327b.a aVar2 = this.f24526f;
            if (aVar2.f23703a == iMo21088F && C4197k0.m19242c(aVar2.f23704b, bVarMo21041D)) {
                return true;
            }
            this.f24526f = AbstractC4425c.this.m21056r(iMo21088F, bVarMo21041D);
            return true;
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: j */
        public void mo20183j(int i14, InterfaceC4434l.b bVar, C74793n c74793n, C74794o c74794o) {
            if (m21091i(i14, bVar)) {
                this.f24525e.m21176u(c74793n, m21090J(c74794o, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: k */
        public void mo20184k(int i14, InterfaceC4434l.b bVar, C74793n c74793n, C74794o c74794o) {
            if (m21091i(i14, bVar)) {
                this.f24525e.m21170o(c74793n, m21090J(c74794o, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: x */
        public void mo20185x(int i14, InterfaceC4434l.b bVar, C74793n c74793n, C74794o c74794o, IOException iOException, boolean z14) {
            if (m21091i(i14, bVar)) {
                this.f24525e.m21173r(c74793n, m21090J(c74794o, bVar), iOException, z14);
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4327b
        /* renamed from: y */
        public void mo20071y(int i14, InterfaceC4434l.b bVar) {
            if (m21091i(i14, bVar)) {
                this.f24526f.m20079h();
            }
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4435m
        /* renamed from: z */
        public void mo20186z(int i14, InterfaceC4434l.b bVar, C74794o c74794o) {
            if (m21091i(i14, bVar)) {
                this.f24525e.m21179x(m21090J(c74794o, bVar));
            }
        }
    }

    /* compiled from: CompositeMediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.c$b */
    public static final class b<T> {

        /* renamed from: a */
        public final InterfaceC4434l f24528a;

        /* renamed from: b */
        public final InterfaceC4434l.c f24529b;

        /* renamed from: c */
        public final AbstractC4425c<T>.a f24530c;

        public b(InterfaceC4434l interfaceC4434l, InterfaceC4434l.c cVar, AbstractC4425c<T>.a aVar) {
            this.f24528a = interfaceC4434l;
            this.f24529b = cVar;
            this.f24530c = aVar;
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: B */
    public void mo20398B() {
        for (b<T> bVar : this.f24521h.values()) {
            bVar.f24528a.mo21050e(bVar.f24529b);
            bVar.f24528a.mo21052i(bVar.f24530c);
            bVar.f24528a.mo21053l(bVar.f24530c);
        }
        this.f24521h.clear();
    }

    /* renamed from: D */
    public abstract InterfaceC4434l.b mo21041D(T t14, InterfaceC4434l.b bVar);

    /* renamed from: G */
    public abstract void mo21042G(T t14, InterfaceC4434l interfaceC4434l, AbstractC23998b0 abstractC23998b0);

    /* renamed from: H */
    public final void m21089H(final T t14, InterfaceC4434l interfaceC4434l) {
        C4176a.m19070a(!this.f24521h.containsKey(t14));
        InterfaceC4434l.c cVar = new InterfaceC4434l.c() { // from class: u5.b
            @Override // androidx.media3.exoplayer.source.InterfaceC4434l.c
            /* renamed from: a */
            public final void mo20867a(InterfaceC4434l interfaceC4434l2, AbstractC23998b0 abstractC23998b0) {
                this.f302335a.mo21042G(t14, interfaceC4434l2, abstractC23998b0);
            }
        };
        a aVar = new a(t14);
        this.f24521h.put(t14, new b<>(interfaceC4434l, cVar, aVar));
        interfaceC4434l.mo21048a((Handler) C4176a.m19074e(this.f24522i), aVar);
        interfaceC4434l.mo21049c((Handler) C4176a.m19074e(this.f24522i), aVar);
        interfaceC4434l.mo21051h(cVar, this.f24523j, m21062x());
        if (m21063y()) {
            return;
        }
        interfaceC4434l.mo21055n(cVar);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: f */
    public void mo20406f() throws IOException {
        Iterator<b<T>> it = this.f24521h.values().iterator();
        while (it.hasNext()) {
            it.next().f24528a.mo20406f();
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: v */
    public void mo21060v() {
        for (b<T> bVar : this.f24521h.values()) {
            bVar.f24528a.mo21055n(bVar.f24529b);
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: w */
    public void mo21061w() {
        for (b<T> bVar : this.f24521h.values()) {
            bVar.f24528a.mo21054m(bVar.f24529b);
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: z */
    public void mo20410z(InterfaceC36146o interfaceC36146o) {
        this.f24523j = interfaceC36146o;
        this.f24522i = C4197k0.m19184A();
    }

    /* renamed from: F */
    public int mo21088F(T t14, int i14) {
        return i14;
    }

    /* renamed from: E */
    public long mo21087E(T t14, long j14, InterfaceC4434l.b bVar) {
        return j14;
    }
}
