package androidx.media3.exoplayer.source;

import android.os.Looper;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.drm.C4326a;
import androidx.media3.exoplayer.drm.InterfaceC4328c;
import androidx.media3.exoplayer.source.C4439q;
import androidx.media3.exoplayer.source.C4440r;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.source.InterfaceC4438p;
import androidx.media3.exoplayer.upstream.C4461a;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import com.expedia.bookings.utils.Constants;
import p037b6.C6081l;
import p037b6.InterfaceC6098v;
import p200e5.AbstractC23998b0;
import p200e5.C24023t;
import p336j5.InterfaceC36146o;
import p425m5.C46288v3;
import p440n5.InterfaceC53706q;
import p632u5.AbstractC74792m;
import p632u5.C74771a;
import p632u5.C74780e0;
import p765y5.InterfaceC84841b;

/* compiled from: ProgressiveMediaSource.java */
/* renamed from: androidx.media3.exoplayer.source.r */
/* loaded from: classes.dex */
public final class C4440r extends AbstractC4423a implements C4439q.c {

    /* renamed from: h */
    public final InterfaceC4223a.a f24683h;

    /* renamed from: i */
    public final InterfaceC4438p.a f24684i;

    /* renamed from: j */
    public final InterfaceC4328c f24685j;

    /* renamed from: k */
    public final InterfaceC4462b f24686k;

    /* renamed from: l */
    public final int f24687l;

    /* renamed from: m */
    public boolean f24688m;

    /* renamed from: n */
    public long f24689n;

    /* renamed from: o */
    public boolean f24690o;

    /* renamed from: p */
    public boolean f24691p;

    /* renamed from: q */
    public InterfaceC36146o f24692q;

    /* renamed from: r */
    public C24023t f24693r;

    /* compiled from: ProgressiveMediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.r$a */
    public class a extends AbstractC74792m {
        public a(AbstractC23998b0 abstractC23998b0) {
            super(abstractC23998b0);
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: g */
        public AbstractC23998b0.b mo19574g(int i14, AbstractC23998b0.b bVar, boolean z14) {
            super.mo19574g(i14, bVar, z14);
            bVar.f84274f = true;
            return bVar;
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: o */
        public AbstractC23998b0.c mo19578o(int i14, AbstractC23998b0.c cVar, long j14) {
            super.mo19578o(i14, cVar, j14);
            cVar.f84304l = true;
            return cVar;
        }
    }

    /* compiled from: ProgressiveMediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.r$b */
    public static final class b implements InterfaceC4436n {

        /* renamed from: c */
        public final InterfaceC4223a.a f24695c;

        /* renamed from: d */
        public InterfaceC4438p.a f24696d;

        /* renamed from: e */
        public InterfaceC53706q f24697e;

        /* renamed from: f */
        public InterfaceC4462b f24698f;

        /* renamed from: g */
        public int f24699g;

        public b(InterfaceC4223a.a aVar) {
            this(aVar, new C6081l());
        }

        /* renamed from: g */
        public static /* synthetic */ InterfaceC4438p m21270g(InterfaceC6098v interfaceC6098v, C46288v3 c46288v3) {
            return new C74771a(interfaceC6098v);
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C4440r mo20414d(C24023t c24023t) {
            C4176a.m19074e(c24023t.f84565b);
            return new C4440r(c24023t, this.f24695c, this.f24696d, this.f24697e.mo20063a(c24023t), this.f24698f, this.f24699g, null);
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public b mo20416f(InterfaceC53706q interfaceC53706q) {
            this.f24697e = (InterfaceC53706q) C4176a.m19075f(interfaceC53706q, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public b mo20413c(InterfaceC4462b interfaceC4462b) {
            this.f24698f = (InterfaceC4462b) C4176a.m19075f(interfaceC4462b, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(InterfaceC4223a.a aVar, final InterfaceC6098v interfaceC6098v) {
            this(aVar, new InterfaceC4438p.a() { // from class: u5.a0
                @Override // androidx.media3.exoplayer.source.InterfaceC4438p.a
                /* renamed from: a */
                public final InterfaceC4438p mo21211a(C46288v3 c46288v3) {
                    return C4440r.b.m21270g(interfaceC6098v, c46288v3);
                }
            });
        }

        public b(InterfaceC4223a.a aVar, InterfaceC4438p.a aVar2) {
            this(aVar, aVar2, new C4326a(), new C4461a(), Constants.DEFAULT_MAX_CACHE_SIZE);
        }

        public b(InterfaceC4223a.a aVar, InterfaceC4438p.a aVar2, InterfaceC53706q interfaceC53706q, InterfaceC4462b interfaceC4462b, int i14) {
            this.f24695c = aVar;
            this.f24696d = aVar2;
            this.f24697e = interfaceC53706q;
            this.f24698f = interfaceC4462b;
            this.f24699g = i14;
        }
    }

    public /* synthetic */ C4440r(C24023t c24023t, InterfaceC4223a.a aVar, InterfaceC4438p.a aVar2, InterfaceC4328c interfaceC4328c, InterfaceC4462b interfaceC4462b, int i14, a aVar3) {
        this(c24023t, aVar, aVar2, interfaceC4328c, interfaceC4462b, i14);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: B */
    public void mo20398B() {
        this.f24685j.release();
    }

    /* renamed from: C */
    public final C24023t.h m21268C() {
        return (C24023t.h) C4176a.m19074e(mo20404b().f84565b);
    }

    /* renamed from: D */
    public final void m21269D() {
        AbstractC23998b0 c74780e0 = new C74780e0(this.f24689n, this.f24690o, false, this.f24691p, null, mo20404b());
        if (this.f24688m) {
            c74780e0 = new a(c74780e0);
        }
        m21047A(c74780e0);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: b */
    public synchronized C24023t mo20404b() {
        return this.f24693r;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: d */
    public void mo20405d(InterfaceC4433k interfaceC4433k) {
        ((C4439q) interfaceC4433k).m21247c0();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: k */
    public synchronized void mo20408k(C24023t c24023t) {
        this.f24693r = c24023t;
    }

    @Override // androidx.media3.exoplayer.source.C4439q.c
    /* renamed from: o */
    public void mo21266o(long j14, boolean z14, boolean z15) {
        if (j14 == -9223372036854775807L) {
            j14 = this.f24689n;
        }
        if (!this.f24688m && this.f24689n == j14 && this.f24690o == z14 && this.f24691p == z15) {
            return;
        }
        this.f24689n = j14;
        this.f24690o = z14;
        this.f24691p = z15;
        this.f24688m = false;
        m21269D();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: q */
    public InterfaceC4433k mo20409q(InterfaceC4434l.b bVar, InterfaceC84841b interfaceC84841b, long j14) {
        InterfaceC4223a interfaceC4223aMo19446a = this.f24683h.mo19446a();
        InterfaceC36146o interfaceC36146o = this.f24692q;
        if (interfaceC36146o != null) {
            interfaceC4223aMo19446a.mo19452d(interfaceC36146o);
        }
        C24023t.h hVarM21268C = m21268C();
        return new C4439q(hVarM21268C.f84661a, interfaceC4223aMo19446a, this.f24684i.mo21211a(m21062x()), this.f24685j, m21057s(bVar), this.f24686k, m21059u(bVar), this, interfaceC84841b, hVarM21268C.f84665e, this.f24687l, C4197k0.m19219R0(hVarM21268C.f84669i));
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: z */
    public void mo20410z(InterfaceC36146o interfaceC36146o) {
        this.f24692q = interfaceC36146o;
        this.f24685j.mo20043d((Looper) C4176a.m19074e(Looper.myLooper()), m21062x());
        this.f24685j.mo20041b();
        m21269D();
    }

    public C4440r(C24023t c24023t, InterfaceC4223a.a aVar, InterfaceC4438p.a aVar2, InterfaceC4328c interfaceC4328c, InterfaceC4462b interfaceC4462b, int i14) {
        this.f24693r = c24023t;
        this.f24683h = aVar;
        this.f24684i = aVar2;
        this.f24685j = interfaceC4328c;
        this.f24686k = interfaceC4462b;
        this.f24687l = i14;
        this.f24688m = true;
        this.f24689n = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: f */
    public void mo20406f() {
    }
}
