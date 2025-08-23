package androidx.media3.exoplayer.source;

import android.content.Context;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.C4224b;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.source.C4426d;
import androidx.media3.exoplayer.source.C4429g;
import androidx.media3.exoplayer.source.C4440r;
import androidx.media3.exoplayer.source.C4445w;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import mm3.InterfaceC52616x;
import nm3.AbstractC55507l0;
import p037b6.C6076i0;
import p037b6.C6081l;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p200e5.C24023t;
import p440n5.InterfaceC53706q;
import p664v6.C77299h;
import p664v6.C77305n;
import p664v6.InterfaceC77309r;
import p765y5.C84844e;

/* compiled from: DefaultMediaSourceFactory.java */
/* renamed from: androidx.media3.exoplayer.source.d */
/* loaded from: classes.dex */
public final class C4426d implements InterfaceC4436n {

    /* renamed from: c */
    public final a f24531c;

    /* renamed from: d */
    public InterfaceC4223a.a f24532d;

    /* renamed from: e */
    public InterfaceC77309r.a f24533e;

    /* renamed from: f */
    public InterfaceC4434l.a f24534f;

    /* renamed from: g */
    public InterfaceC4427e f24535g;

    /* renamed from: h */
    public InterfaceC4462b f24536h;

    /* renamed from: i */
    public long f24537i;

    /* renamed from: j */
    public long f24538j;

    /* renamed from: k */
    public long f24539k;

    /* renamed from: l */
    public float f24540l;

    /* renamed from: m */
    public float f24541m;

    /* renamed from: n */
    public boolean f24542n;

    /* compiled from: DefaultMediaSourceFactory.java */
    /* renamed from: androidx.media3.exoplayer.source.d$a */
    public static final class a {

        /* renamed from: a */
        public final InterfaceC6098v f24543a;

        /* renamed from: b */
        public final Map<Integer, InterfaceC52616x<InterfaceC4434l.a>> f24544b = new HashMap();

        /* renamed from: c */
        public final Set<Integer> f24545c = new HashSet();

        /* renamed from: d */
        public final Map<Integer, InterfaceC4434l.a> f24546d = new HashMap();

        /* renamed from: e */
        public InterfaceC4223a.a f24547e;

        /* renamed from: f */
        public boolean f24548f;

        /* renamed from: g */
        public InterfaceC77309r.a f24549g;

        /* renamed from: h */
        public C84844e.a f24550h;

        /* renamed from: i */
        public InterfaceC53706q f24551i;

        /* renamed from: j */
        public InterfaceC4462b f24552j;

        public a(InterfaceC6098v interfaceC6098v, InterfaceC77309r.a aVar) {
            this.f24543a = interfaceC6098v;
            this.f24549g = aVar;
        }

        /* renamed from: d */
        public static /* synthetic */ InterfaceC4434l.a m21107d(a aVar, InterfaceC4223a.a aVar2) {
            aVar.getClass();
            return new C4440r.b(aVar2, aVar.f24543a);
        }

        /* renamed from: f */
        public InterfaceC4434l.a m21109f(int i14) {
            InterfaceC4434l.a aVar = this.f24546d.get(Integer.valueOf(i14));
            if (aVar != null) {
                return aVar;
            }
            InterfaceC52616x<InterfaceC4434l.a> interfaceC52616xM21110g = m21110g(i14);
            if (interfaceC52616xM21110g == null) {
                return null;
            }
            InterfaceC4434l.a aVar2 = interfaceC52616xM21110g.get();
            C84844e.a aVar3 = this.f24550h;
            if (aVar3 != null) {
                aVar2.mo20415e(aVar3);
            }
            InterfaceC53706q interfaceC53706q = this.f24551i;
            if (interfaceC53706q != null) {
                aVar2.mo20416f(interfaceC53706q);
            }
            InterfaceC4462b interfaceC4462b = this.f24552j;
            if (interfaceC4462b != null) {
                aVar2.mo20413c(interfaceC4462b);
            }
            aVar2.mo20411a(this.f24549g);
            aVar2.mo20412b(this.f24548f);
            this.f24546d.put(Integer.valueOf(i14), aVar2);
            return aVar2;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final mm3.InterfaceC52616x<androidx.media3.exoplayer.source.InterfaceC4434l.a> m21110g(int r6) {
            /*
                r5 = this;
                java.util.Map<java.lang.Integer, mm3.x<androidx.media3.exoplayer.source.l$a>> r0 = r5.f24544b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
                boolean r0 = r0.containsKey(r1)
                if (r0 == 0) goto L19
                java.util.Map<java.lang.Integer, mm3.x<androidx.media3.exoplayer.source.l$a>> r5 = r5.f24544b
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                java.lang.Object r5 = r5.get(r6)
                mm3.x r5 = (mm3.InterfaceC52616x) r5
                return r5
            L19:
                androidx.media3.datasource.a$a r0 = r5.f24547e
                java.lang.Object r0 = androidx.media3.common.util.C4176a.m19074e(r0)
                androidx.media3.datasource.a$a r0 = (androidx.media3.datasource.InterfaceC4223a.a) r0
                java.lang.Class<androidx.media3.exoplayer.source.l$a> r1 = androidx.media3.exoplayer.source.InterfaceC4434l.a.class
                r2 = 0
                if (r6 == 0) goto L69
                r3 = 1
                if (r6 == r3) goto L59
                r3 = 2
                if (r6 == r3) goto L4a
                r3 = 3
                if (r6 == r3) goto L3a
                r1 = 4
                if (r6 == r1) goto L33
                goto L79
            L33:
                u5.k r1 = new u5.k     // Catch: java.lang.ClassNotFoundException -> L79
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L79
            L38:
                r2 = r1
                goto L79
            L3a:
                java.lang.String r0 = "androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory"
                java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.ClassNotFoundException -> L79
                java.lang.Class r0 = r0.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L79
                u5.j r1 = new u5.j     // Catch: java.lang.ClassNotFoundException -> L79
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L79
                goto L38
            L4a:
                java.lang.Class<androidx.media3.exoplayer.hls.HlsMediaSource$Factory> r3 = androidx.media3.exoplayer.hls.HlsMediaSource.Factory.class
                int r4 = androidx.media3.exoplayer.hls.HlsMediaSource.Factory.f23952p     // Catch: java.lang.ClassNotFoundException -> L79
                java.lang.Class r1 = r3.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L79
                u5.i r3 = new u5.i     // Catch: java.lang.ClassNotFoundException -> L79
                r3.<init>()     // Catch: java.lang.ClassNotFoundException -> L79
            L57:
                r2 = r3
                goto L79
            L59:
                java.lang.String r3 = "androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory"
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L79
                java.lang.Class r1 = r3.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L79
                u5.h r3 = new u5.h     // Catch: java.lang.ClassNotFoundException -> L79
                r3.<init>()     // Catch: java.lang.ClassNotFoundException -> L79
                goto L57
            L69:
                java.lang.String r3 = "androidx.media3.exoplayer.dash.DashMediaSource$Factory"
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L79
                java.lang.Class r1 = r3.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L79
                u5.g r3 = new u5.g     // Catch: java.lang.ClassNotFoundException -> L79
                r3.<init>()     // Catch: java.lang.ClassNotFoundException -> L79
                goto L57
            L79:
                java.util.Map<java.lang.Integer, mm3.x<androidx.media3.exoplayer.source.l$a>> r0 = r5.f24544b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
                r0.put(r1, r2)
                if (r2 == 0) goto L8d
                java.util.Set<java.lang.Integer> r5 = r5.f24545c
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                r5.add(r6)
            L8d:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.C4426d.a.m21110g(int):mm3.x");
        }

        /* renamed from: h */
        public void m21111h(C84844e.a aVar) {
            this.f24550h = aVar;
            Iterator<InterfaceC4434l.a> it = this.f24546d.values().iterator();
            while (it.hasNext()) {
                it.next().mo20415e(aVar);
            }
        }

        /* renamed from: i */
        public void m21112i(InterfaceC4223a.a aVar) {
            if (aVar != this.f24547e) {
                this.f24547e = aVar;
                this.f24544b.clear();
                this.f24546d.clear();
            }
        }

        /* renamed from: j */
        public void m21113j(InterfaceC53706q interfaceC53706q) {
            this.f24551i = interfaceC53706q;
            Iterator<InterfaceC4434l.a> it = this.f24546d.values().iterator();
            while (it.hasNext()) {
                it.next().mo20416f(interfaceC53706q);
            }
        }

        /* renamed from: k */
        public void m21114k(int i14) {
            InterfaceC6098v interfaceC6098v = this.f24543a;
            if (interfaceC6098v instanceof C6081l) {
                ((C6081l) interfaceC6098v).m27005l(i14);
            }
        }

        /* renamed from: l */
        public void m21115l(InterfaceC4462b interfaceC4462b) {
            this.f24552j = interfaceC4462b;
            Iterator<InterfaceC4434l.a> it = this.f24546d.values().iterator();
            while (it.hasNext()) {
                it.next().mo20413c(interfaceC4462b);
            }
        }

        /* renamed from: m */
        public void m21116m(boolean z14) {
            this.f24548f = z14;
            this.f24543a.mo27000b(z14);
            Iterator<InterfaceC4434l.a> it = this.f24546d.values().iterator();
            while (it.hasNext()) {
                it.next().mo20412b(z14);
            }
        }

        /* renamed from: n */
        public void m21117n(InterfaceC77309r.a aVar) {
            this.f24549g = aVar;
            this.f24543a.mo26999a(aVar);
            Iterator<InterfaceC4434l.a> it = this.f24546d.values().iterator();
            while (it.hasNext()) {
                it.next().mo20411a(aVar);
            }
        }
    }

    public C4426d(Context context, InterfaceC6098v interfaceC6098v) {
        this(new C4224b.a(context), interfaceC6098v);
    }

    /* renamed from: g */
    public static /* synthetic */ InterfaceC6091q[] m21092g(C4426d c4426d, C4165a c4165a) {
        return new InterfaceC6091q[]{c4426d.f24533e.mo242584a(c4165a) ? new C77305n(c4426d.f24533e.mo242586c(c4165a), c4165a) : new b(c4165a)};
    }

    /* renamed from: k */
    public static InterfaceC4434l m21095k(C24023t c24023t, InterfaceC4434l interfaceC4434l) {
        C24023t.d dVar = c24023t.f84569f;
        if (dVar.f84595b == 0 && dVar.f84597d == Long.MIN_VALUE && !dVar.f84599f) {
            return interfaceC4434l;
        }
        C24023t.d dVar2 = c24023t.f84569f;
        return new ClippingMediaSource(interfaceC4434l, dVar2.f84595b, dVar2.f84597d, !dVar2.f84600g, dVar2.f84598e, dVar2.f84599f);
    }

    /* renamed from: m */
    public static InterfaceC4434l.a m21096m(Class<? extends InterfaceC4434l.a> cls) {
        try {
            return cls.getConstructor(null).newInstance(null);
        } catch (Exception e14) {
            throw new IllegalStateException(e14);
        }
    }

    /* renamed from: n */
    public static InterfaceC4434l.a m21097n(Class<? extends InterfaceC4434l.a> cls, InterfaceC4223a.a aVar) {
        try {
            return cls.getConstructor(InterfaceC4223a.a.class).newInstance(aVar);
        } catch (Exception e14) {
            throw new IllegalStateException(e14);
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
    /* renamed from: d */
    public InterfaceC4434l mo20414d(C24023t c24023t) {
        C4176a.m19074e(c24023t.f84565b);
        String scheme = c24023t.f84565b.f84661a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((InterfaceC4434l.a) C4176a.m19074e(this.f24534f)).mo20414d(c24023t);
        }
        if (Objects.equals(c24023t.f84565b.f84662b, "application/x-image-uri")) {
            return new C4429g.b(C4197k0.m19219R0(c24023t.f84565b.f84669i), (InterfaceC4427e) C4176a.m19074e(this.f24535g)).mo20414d(c24023t);
        }
        C24023t.h hVar = c24023t.f84565b;
        int iM19189C0 = C4197k0.m19189C0(hVar.f84661a, hVar.f84662b);
        if (c24023t.f84565b.f84669i != -9223372036854775807L) {
            this.f24531c.m21114k(1);
        }
        InterfaceC4434l.a aVarM21109f = this.f24531c.m21109f(iM19189C0);
        C4176a.m19079j(aVarM21109f, "No suitable media source factory found for content type: " + iM19189C0);
        C24023t.g.a aVarM70717a = c24023t.f84567d.m70717a();
        if (c24023t.f84567d.f84642a == -9223372036854775807L) {
            aVarM70717a.m70728k(this.f24537i);
        }
        if (c24023t.f84567d.f84645d == -3.4028235E38f) {
            aVarM70717a.m70727j(this.f24540l);
        }
        if (c24023t.f84567d.f84646e == -3.4028235E38f) {
            aVarM70717a.m70725h(this.f24541m);
        }
        if (c24023t.f84567d.f84643b == -9223372036854775807L) {
            aVarM70717a.m70726i(this.f24538j);
        }
        if (c24023t.f84567d.f84644c == -9223372036854775807L) {
            aVarM70717a.m70724g(this.f24539k);
        }
        C24023t.g gVarM70723f = aVarM70717a.m70723f();
        if (!gVarM70723f.equals(c24023t.f84567d)) {
            c24023t = c24023t.m70688a().m70691c(gVarM70723f).m70689a();
        }
        InterfaceC4434l interfaceC4434lMo20414d = aVarM21109f.mo20414d(c24023t);
        AbstractC55507l0<C24023t.k> abstractC55507l0 = ((C24023t.h) C4197k0.m19260i(c24023t.f84565b)).f84666f;
        if (!abstractC55507l0.isEmpty()) {
            InterfaceC4434l[] interfaceC4434lArr = new InterfaceC4434l[abstractC55507l0.size() + 1];
            interfaceC4434lArr[0] = interfaceC4434lMo20414d;
            for (int i14 = 0; i14 < abstractC55507l0.size(); i14++) {
                if (this.f24542n) {
                    final C4165a c4165aM18904H = new C4165a.b().m18931i0(abstractC55507l0.get(i14).f84690b).m18922Z(abstractC55507l0.get(i14).f84691c).m18933k0(abstractC55507l0.get(i14).f84692d).m18929g0(abstractC55507l0.get(i14).f84693e).m18921Y(abstractC55507l0.get(i14).f84694f).m18919W(abstractC55507l0.get(i14).f84695g).m18904H();
                    C4440r.b bVar = new C4440r.b(this.f24532d, new InterfaceC6098v() { // from class: u5.f
                        @Override // p037b6.InterfaceC6098v
                        /* renamed from: d */
                        public final InterfaceC6091q[] mo27002d() {
                            return C4426d.m21092g(this.f302359b, c4165aM18904H);
                        }
                    });
                    InterfaceC4462b interfaceC4462b = this.f24536h;
                    if (interfaceC4462b != null) {
                        bVar.mo20413c(interfaceC4462b);
                    }
                    interfaceC4434lArr[i14 + 1] = bVar.mo20414d(C24023t.m70687b(abstractC55507l0.get(i14).f84689a.toString()));
                } else {
                    C4445w.b bVar2 = new C4445w.b(this.f24532d);
                    InterfaceC4462b interfaceC4462b2 = this.f24536h;
                    if (interfaceC4462b2 != null) {
                        bVar2.m21359b(interfaceC4462b2);
                    }
                    interfaceC4434lArr[i14 + 1] = bVar2.m21358a(abstractC55507l0.get(i14), -9223372036854775807L);
                }
            }
            interfaceC4434lMo20414d = new MergingMediaSource(interfaceC4434lArr);
        }
        return m21099l(c24023t, m21095k(c24023t, interfaceC4434lMo20414d));
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public C4426d mo20412b(boolean z14) {
        this.f24542n = z14;
        this.f24531c.m21116m(z14);
        return this;
    }

    /* renamed from: l */
    public final InterfaceC4434l m21099l(C24023t c24023t, InterfaceC4434l interfaceC4434l) {
        C4176a.m19074e(c24023t.f84565b);
        c24023t.f84565b.getClass();
        return interfaceC4434l;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C4426d mo20415e(C84844e.a aVar) {
        this.f24531c.m21111h((C84844e.a) C4176a.m19074e(aVar));
        return this;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C4426d mo20416f(InterfaceC53706q interfaceC53706q) {
        this.f24531c.m21113j((InterfaceC53706q) C4176a.m19075f(interfaceC53706q, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C4426d mo20413c(InterfaceC4462b interfaceC4462b) {
        this.f24536h = (InterfaceC4462b) C4176a.m19075f(interfaceC4462b, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f24531c.m21115l(interfaceC4462b);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C4426d mo20411a(InterfaceC77309r.a aVar) {
        this.f24533e = (InterfaceC77309r.a) C4176a.m19074e(aVar);
        this.f24531c.m21117n(aVar);
        return this;
    }

    public C4426d(InterfaceC4223a.a aVar) {
        this(aVar, new C6081l());
    }

    public C4426d(InterfaceC4223a.a aVar, InterfaceC6098v interfaceC6098v) {
        this.f24532d = aVar;
        C77299h c77299h = new C77299h();
        this.f24533e = c77299h;
        a aVar2 = new a(interfaceC6098v, c77299h);
        this.f24531c = aVar2;
        aVar2.m21112i(aVar);
        this.f24537i = -9223372036854775807L;
        this.f24538j = -9223372036854775807L;
        this.f24539k = -9223372036854775807L;
        this.f24540l = -3.4028235E38f;
        this.f24541m = -3.4028235E38f;
    }

    /* compiled from: DefaultMediaSourceFactory.java */
    /* renamed from: androidx.media3.exoplayer.source.d$b */
    public static final class b implements InterfaceC6091q {

        /* renamed from: a */
        public final C4165a f24553a;

        public b(C4165a c4165a) {
            this.f24553a = c4165a;
        }

        @Override // p037b6.InterfaceC6091q
        /* renamed from: b */
        public void mo21119b(InterfaceC6095s interfaceC6095s) {
            InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(0, 3);
            interfaceC6095s.mo21244a(new InterfaceC6078j0.b(-9223372036854775807L));
            interfaceC6095s.mo21254k();
            interfaceC6086n0Mo21255m.mo21330f(this.f24553a.m18866a().m18931i0("text/x-unknown").m18908L(this.f24553a.f22776l).m18904H());
        }

        @Override // p037b6.InterfaceC6091q
        /* renamed from: e */
        public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
            return interfaceC6093r.mo26880b(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // p037b6.InterfaceC6091q
        /* renamed from: g */
        public boolean mo21121g(InterfaceC6093r interfaceC6093r) {
            return true;
        }

        @Override // p037b6.InterfaceC6091q
        public void release() {
        }

        @Override // p037b6.InterfaceC6091q
        /* renamed from: a */
        public void mo21118a(long j14, long j15) {
        }
    }
}
