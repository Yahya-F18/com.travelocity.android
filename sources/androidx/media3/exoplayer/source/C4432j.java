package androidx.media3.exoplayer.source;

import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import p200e5.AbstractC23998b0;
import p200e5.C23999c;
import p200e5.C24023t;
import p632u5.AbstractC74792m;
import p632u5.C74784g0;
import p765y5.InterfaceC84841b;

/* compiled from: MaskingMediaSource.java */
/* renamed from: androidx.media3.exoplayer.source.j */
/* loaded from: classes.dex */
public final class C4432j extends AbstractC4447y {

    /* renamed from: m */
    public final boolean f24584m;

    /* renamed from: n */
    public final AbstractC23998b0.c f24585n;

    /* renamed from: o */
    public final AbstractC23998b0.b f24586o;

    /* renamed from: p */
    public a f24587p;

    /* renamed from: q */
    public C4431i f24588q;

    /* renamed from: r */
    public boolean f24589r;

    /* renamed from: s */
    public boolean f24590s;

    /* renamed from: t */
    public boolean f24591t;

    /* compiled from: MaskingMediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.j$a */
    public static final class a extends AbstractC74792m {

        /* renamed from: i */
        public static final Object f24592i = new Object();

        /* renamed from: g */
        public final Object f24593g;

        /* renamed from: h */
        public final Object f24594h;

        public a(AbstractC23998b0 abstractC23998b0, Object obj, Object obj2) {
            super(abstractC23998b0);
            this.f24593g = obj;
            this.f24594h = obj2;
        }

        /* renamed from: u */
        public static a m21149u(C24023t c24023t) {
            return new a(new b(c24023t), AbstractC23998b0.c.f84284r, f24592i);
        }

        /* renamed from: v */
        public static a m21150v(AbstractC23998b0 abstractC23998b0, Object obj, Object obj2) {
            return new a(abstractC23998b0, obj, obj2);
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: b */
        public int mo19571b(Object obj) {
            Object obj2;
            AbstractC23998b0 abstractC23998b0 = this.f302380f;
            if (f24592i.equals(obj) && (obj2 = this.f24594h) != null) {
                obj = obj2;
            }
            return abstractC23998b0.mo19571b(obj);
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: g */
        public AbstractC23998b0.b mo19574g(int i14, AbstractC23998b0.b bVar, boolean z14) {
            this.f302380f.mo19574g(i14, bVar, z14);
            if (C4197k0.m19242c(bVar.f84270b, this.f24594h) && z14) {
                bVar.f84270b = f24592i;
            }
            return bVar;
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: m */
        public Object mo19577m(int i14) {
            Object objMo19577m = this.f302380f.mo19577m(i14);
            return C4197k0.m19242c(objMo19577m, this.f24594h) ? f24592i : objMo19577m;
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: o */
        public AbstractC23998b0.c mo19578o(int i14, AbstractC23998b0.c cVar, long j14) {
            this.f302380f.mo19578o(i14, cVar, j14);
            if (C4197k0.m19242c(cVar.f84293a, this.f24593g)) {
                cVar.f84293a = AbstractC23998b0.c.f84284r;
            }
            return cVar;
        }

        /* renamed from: t */
        public a m21151t(AbstractC23998b0 abstractC23998b0) {
            return new a(abstractC23998b0, this.f24593g, this.f24594h);
        }
    }

    /* compiled from: MaskingMediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.j$b */
    public static final class b extends AbstractC23998b0 {

        /* renamed from: f */
        public final C24023t f24595f;

        public b(C24023t c24023t) {
            this.f24595f = c24023t;
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: b */
        public int mo19571b(Object obj) {
            return obj == a.f24592i ? 0 : -1;
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: g */
        public AbstractC23998b0.b mo19574g(int i14, AbstractC23998b0.b bVar, boolean z14) {
            bVar.m70522t(z14 ? 0 : null, z14 ? a.f24592i : null, 0, -9223372036854775807L, 0L, C23999c.f84310g, true);
            return bVar;
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: i */
        public int mo20393i() {
            return 1;
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: m */
        public Object mo19577m(int i14) {
            return a.f24592i;
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: o */
        public AbstractC23998b0.c mo19578o(int i14, AbstractC23998b0.c cVar, long j14) {
            cVar.m70529g(AbstractC23998b0.c.f84284r, this.f24595f, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f84304l = true;
            return cVar;
        }

        @Override // p200e5.AbstractC23998b0
        /* renamed from: p */
        public int mo20394p() {
            return 1;
        }
    }

    public C4432j(InterfaceC4434l interfaceC4434l, boolean z14) {
        super(interfaceC4434l);
        this.f24584m = z14 && interfaceC4434l.mo21153p();
        this.f24585n = new AbstractC23998b0.c();
        this.f24586o = new AbstractC23998b0.b();
        AbstractC23998b0 abstractC23998b0Mo21152g = interfaceC4434l.mo21152g();
        if (abstractC23998b0Mo21152g == null) {
            this.f24587p = a.m21149u(interfaceC4434l.mo20404b());
        } else {
            this.f24587p = a.m21150v(abstractC23998b0Mo21152g, null, null);
            this.f24591t = true;
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c, androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: B */
    public void mo20398B() {
        this.f24590s = false;
        this.f24589r = false;
        super.mo20398B();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4447y
    /* renamed from: I */
    public InterfaceC4434l.b mo21141I(InterfaceC4434l.b bVar) {
        return bVar.m21154a(m21144T(bVar.f24597a));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media3.exoplayer.source.AbstractC4447y
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo21038O(p200e5.AbstractC23998b0 r15) {
        /*
            r14 = this;
            boolean r0 = r14.f24590s
            if (r0 == 0) goto L19
            androidx.media3.exoplayer.source.j$a r0 = r14.f24587p
            androidx.media3.exoplayer.source.j$a r15 = r0.m21151t(r15)
            r14.f24587p = r15
            androidx.media3.exoplayer.source.i r15 = r14.f24588q
            if (r15 == 0) goto Lae
            long r0 = r15.m21132n()
            r14.m21147W(r0)
            goto Lae
        L19:
            boolean r0 = r15.m70501q()
            if (r0 == 0) goto L36
            boolean r0 = r14.f24591t
            if (r0 == 0) goto L2a
            androidx.media3.exoplayer.source.j$a r0 = r14.f24587p
            androidx.media3.exoplayer.source.j$a r15 = r0.m21151t(r15)
            goto L32
        L2a:
            java.lang.Object r0 = p200e5.AbstractC23998b0.c.f84284r
            java.lang.Object r1 = androidx.media3.exoplayer.source.C4432j.a.f24592i
            androidx.media3.exoplayer.source.j$a r15 = androidx.media3.exoplayer.source.C4432j.a.m21150v(r15, r0, r1)
        L32:
            r14.f24587p = r15
            goto Lae
        L36:
            e5.b0$c r0 = r14.f24585n
            r1 = 0
            r15.m70500n(r1, r0)
            e5.b0$c r0 = r14.f24585n
            long r2 = r0.m70525c()
            e5.b0$c r0 = r14.f24585n
            java.lang.Object r0 = r0.f84293a
            androidx.media3.exoplayer.source.i r4 = r14.f24588q
            if (r4 == 0) goto L74
            long r4 = r4.m21133o()
            androidx.media3.exoplayer.source.j$a r6 = r14.f24587p
            androidx.media3.exoplayer.source.i r7 = r14.f24588q
            androidx.media3.exoplayer.source.l$b r7 = r7.f24575d
            java.lang.Object r7 = r7.f24597a
            e5.b0$b r8 = r14.f24586o
            r6.mo19575h(r7, r8)
            e5.b0$b r6 = r14.f24586o
            long r6 = r6.m70516n()
            long r6 = r6 + r4
            androidx.media3.exoplayer.source.j$a r4 = r14.f24587p
            e5.b0$c r5 = r14.f24585n
            e5.b0$c r1 = r4.m70500n(r1, r5)
            long r4 = r1.m70525c()
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L74
            r12 = r6
            goto L75
        L74:
            r12 = r2
        L75:
            e5.b0$c r9 = r14.f24585n
            e5.b0$b r10 = r14.f24586o
            r11 = 0
            r8 = r15
            android.util.Pair r15 = r8.m70498j(r9, r10, r11, r12)
            java.lang.Object r1 = r15.first
            java.lang.Object r15 = r15.second
            java.lang.Long r15 = (java.lang.Long) r15
            long r2 = r15.longValue()
            boolean r15 = r14.f24591t
            if (r15 == 0) goto L94
            androidx.media3.exoplayer.source.j$a r15 = r14.f24587p
            androidx.media3.exoplayer.source.j$a r15 = r15.m21151t(r8)
            goto L98
        L94:
            androidx.media3.exoplayer.source.j$a r15 = androidx.media3.exoplayer.source.C4432j.a.m21150v(r8, r0, r1)
        L98:
            r14.f24587p = r15
            androidx.media3.exoplayer.source.i r15 = r14.f24588q
            if (r15 == 0) goto Lae
            r14.m21147W(r2)
            androidx.media3.exoplayer.source.l$b r15 = r15.f24575d
            java.lang.Object r0 = r15.f24597a
            java.lang.Object r0 = r14.m21145U(r0)
            androidx.media3.exoplayer.source.l$b r15 = r15.m21154a(r0)
            goto Laf
        Lae:
            r15 = 0
        Laf:
            r0 = 1
            r14.f24591t = r0
            r14.f24590s = r0
            androidx.media3.exoplayer.source.j$a r0 = r14.f24587p
            r14.m21047A(r0)
            if (r15 == 0) goto Lc6
            androidx.media3.exoplayer.source.i r14 = r14.f24588q
            java.lang.Object r14 = androidx.media3.common.util.C4176a.m19074e(r14)
            androidx.media3.exoplayer.source.i r14 = (androidx.media3.exoplayer.source.C4431i) r14
            r14.m21131m(r15)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.C4432j.mo21038O(e5.b0):void");
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4447y
    /* renamed from: R */
    public void mo21142R() {
        if (this.f24584m) {
            return;
        }
        this.f24589r = true;
        m21369Q();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public C4431i mo20409q(InterfaceC4434l.b bVar, InterfaceC84841b interfaceC84841b, long j14) {
        C4431i c4431i = new C4431i(bVar, interfaceC84841b, j14);
        c4431i.m21138x(this.f24790k);
        if (this.f24590s) {
            c4431i.m21131m(bVar.m21154a(m21145U(bVar.f24597a)));
            return c4431i;
        }
        this.f24588q = c4431i;
        if (!this.f24589r) {
            this.f24589r = true;
            m21369Q();
        }
        return c4431i;
    }

    /* renamed from: T */
    public final Object m21144T(Object obj) {
        return (this.f24587p.f24594h == null || !this.f24587p.f24594h.equals(obj)) ? obj : a.f24592i;
    }

    /* renamed from: U */
    public final Object m21145U(Object obj) {
        return (this.f24587p.f24594h == null || !obj.equals(a.f24592i)) ? obj : this.f24587p.f24594h;
    }

    /* renamed from: V */
    public AbstractC23998b0 m21146V() {
        return this.f24587p;
    }

    /* renamed from: W */
    public final void m21147W(long j14) {
        C4431i c4431i = this.f24588q;
        int iMo19571b = this.f24587p.mo19571b(c4431i.f24575d.f24597a);
        if (iMo19571b == -1) {
            return;
        }
        long j15 = this.f24587p.m70497f(iMo19571b, this.f24586o).f84272d;
        if (j15 != -9223372036854775807L && j14 >= j15) {
            j14 = Math.max(0L, j15 - 1);
        }
        c4431i.m21136v(j14);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: d */
    public void mo20405d(InterfaceC4433k interfaceC4433k) {
        ((C4431i) interfaceC4433k).m21137w();
        if (interfaceC4433k == this.f24588q) {
            this.f24588q = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4447y, androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: k */
    public void mo20408k(C24023t c24023t) {
        if (this.f24591t) {
            this.f24587p = this.f24587p.m21151t(new C74784g0(this.f24587p.f302380f, c24023t));
        } else {
            this.f24587p = a.m21149u(c24023t);
        }
        this.f24790k.mo20408k(c24023t);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c, androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: f */
    public void mo20406f() {
    }
}
