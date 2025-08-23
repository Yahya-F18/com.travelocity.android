package androidx.media3.exoplayer.source;

import androidx.media3.common.util.C4176a;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import p200e5.C24023t;
import p336j5.InterfaceC36146o;
import p440n5.InterfaceC53706q;
import p632u5.C74780e0;
import p765y5.InterfaceC84841b;

/* compiled from: ExternallyLoadedMediaSource.java */
/* renamed from: androidx.media3.exoplayer.source.g */
/* loaded from: classes.dex */
public final class C4429g extends AbstractC4423a {

    /* renamed from: h */
    public final InterfaceC4427e f24565h;

    /* renamed from: i */
    public final long f24566i;

    /* renamed from: j */
    public C24023t f24567j;

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: b */
    public synchronized C24023t mo20404b() {
        return this.f24567j;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: d */
    public void mo20405d(InterfaceC4433k interfaceC4433k) {
        ((C4428f) interfaceC4433k).m21127m();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: k */
    public synchronized void mo20408k(C24023t c24023t) {
        this.f24567j = c24023t;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: q */
    public InterfaceC4433k mo20409q(InterfaceC4434l.b bVar, InterfaceC84841b interfaceC84841b, long j14) {
        C24023t c24023tMo20404b = mo20404b();
        C4176a.m19074e(c24023tMo20404b.f84565b);
        C4176a.m19075f(c24023tMo20404b.f84565b.f84662b, "Externally loaded mediaItems require a MIME type.");
        C24023t.h hVar = c24023tMo20404b.f84565b;
        return new C4428f(hVar.f84661a, hVar.f84662b, this.f24565h);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: z */
    public void mo20410z(InterfaceC36146o interfaceC36146o) {
        m21047A(new C74780e0(this.f24566i, true, false, false, null, mo20404b()));
    }

    public C4429g(C24023t c24023t, long j14, InterfaceC4427e interfaceC4427e) {
        this.f24567j = c24023t;
        this.f24566i = j14;
        this.f24565h = interfaceC4427e;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: B */
    public void mo20398B() {
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: f */
    public void mo20406f() {
    }

    /* compiled from: ExternallyLoadedMediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.g$b */
    public static final class b implements InterfaceC4434l.a {

        /* renamed from: c */
        public final long f24568c;

        /* renamed from: d */
        public final InterfaceC4427e f24569d;

        public b(long j14, InterfaceC4427e interfaceC4427e) {
            this.f24568c = j14;
            this.f24569d = interfaceC4427e;
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C4429g mo20414d(C24023t c24023t) {
            return new C4429g(c24023t, this.f24568c, this.f24569d);
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: c */
        public InterfaceC4434l.a mo20413c(InterfaceC4462b interfaceC4462b) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4434l.a
        /* renamed from: f */
        public InterfaceC4434l.a mo20416f(InterfaceC53706q interfaceC53706q) {
            return this;
        }
    }
}
