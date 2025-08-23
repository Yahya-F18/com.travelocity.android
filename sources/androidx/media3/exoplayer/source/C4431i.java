package androidx.media3.exoplayer.source;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.io.IOException;
import p632u5.C74788i0;
import p632u5.InterfaceC74776c0;
import p728x5.InterfaceC81602y;
import p765y5.InterfaceC84841b;

/* compiled from: MaskingMediaPeriod.java */
/* renamed from: androidx.media3.exoplayer.source.i */
/* loaded from: classes.dex */
public final class C4431i implements InterfaceC4433k, InterfaceC4433k.a {

    /* renamed from: d */
    public final InterfaceC4434l.b f24575d;

    /* renamed from: e */
    public final long f24576e;

    /* renamed from: f */
    public final InterfaceC84841b f24577f;

    /* renamed from: g */
    public InterfaceC4434l f24578g;

    /* renamed from: h */
    public InterfaceC4433k f24579h;

    /* renamed from: i */
    public InterfaceC4433k.a f24580i;

    /* renamed from: j */
    public a f24581j;

    /* renamed from: k */
    public boolean f24582k;

    /* renamed from: l */
    public long f24583l = -9223372036854775807L;

    /* compiled from: MaskingMediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.i$a */
    public interface a {
        /* renamed from: a */
        void m21139a(InterfaceC4434l.b bVar);

        /* renamed from: b */
        void m21140b(InterfaceC4434l.b bVar, IOException iOException);
    }

    public C4431i(InterfaceC4434l.b bVar, InterfaceC84841b interfaceC84841b, long j14) {
        this.f24575d = bVar;
        this.f24577f = interfaceC84841b;
        this.f24576e = j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        return ((InterfaceC4433k) C4197k0.m19260i(this.f24579h)).mo21065b();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    public void mo21066c(long j14) {
        ((InterfaceC4433k) C4197k0.m19260i(this.f24579h)).mo21066c(j14);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        InterfaceC4433k interfaceC4433k = this.f24579h;
        return interfaceC4433k != null && interfaceC4433k.mo21067d(c4373k1);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        return ((InterfaceC4433k) C4197k0.m19260i(this.f24579h)).mo21068e();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k.a
    /* renamed from: f */
    public void mo20289f(InterfaceC4433k interfaceC4433k) {
        ((InterfaceC4433k.a) C4197k0.m19260i(this.f24580i)).mo20289f(this);
        a aVar = this.f24581j;
        if (aVar != null) {
            aVar.m21139a(this.f24575d);
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: g */
    public long mo21069g(long j14, C4382m2 c4382m2) {
        return ((InterfaceC4433k) C4197k0.m19260i(this.f24579h)).mo21069g(j14, c4382m2);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: h */
    public long mo21070h(long j14) {
        return ((InterfaceC4433k) C4197k0.m19260i(this.f24579h)).mo21070h(j14);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: i */
    public long mo21071i() {
        return ((InterfaceC4433k) C4197k0.m19260i(this.f24579h)).mo21071i();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        InterfaceC4433k interfaceC4433k = this.f24579h;
        return interfaceC4433k != null && interfaceC4433k.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: l */
    public C74788i0 mo21072l() {
        return ((InterfaceC4433k) C4197k0.m19260i(this.f24579h)).mo21072l();
    }

    /* renamed from: m */
    public void m21131m(InterfaceC4434l.b bVar) {
        long jM21134s = m21134s(this.f24576e);
        InterfaceC4433k interfaceC4433kMo20409q = ((InterfaceC4434l) C4176a.m19074e(this.f24578g)).mo20409q(bVar, this.f24577f, jM21134s);
        this.f24579h = interfaceC4433kMo20409q;
        if (this.f24580i != null) {
            interfaceC4433kMo20409q.mo21078r(this, jM21134s);
        }
    }

    /* renamed from: n */
    public long m21132n() {
        return this.f24583l;
    }

    /* renamed from: o */
    public long m21133o() {
        return this.f24576e;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: p */
    public long mo21076p(InterfaceC81602y[] interfaceC81602yArr, boolean[] zArr, InterfaceC74776c0[] interfaceC74776c0Arr, boolean[] zArr2, long j14) {
        long j15 = this.f24583l;
        if (j15 != -9223372036854775807L && j14 == this.f24576e) {
            j14 = j15;
        }
        this.f24583l = -9223372036854775807L;
        return ((InterfaceC4433k) C4197k0.m19260i(this.f24579h)).mo21076p(interfaceC81602yArr, zArr, interfaceC74776c0Arr, zArr2, j14);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: q */
    public void mo21077q() throws IOException {
        try {
            InterfaceC4433k interfaceC4433k = this.f24579h;
            if (interfaceC4433k != null) {
                interfaceC4433k.mo21077q();
                return;
            }
            InterfaceC4434l interfaceC4434l = this.f24578g;
            if (interfaceC4434l != null) {
                interfaceC4434l.mo20406f();
            }
        } catch (IOException e14) {
            a aVar = this.f24581j;
            if (aVar == null) {
                throw e14;
            }
            if (this.f24582k) {
                return;
            }
            this.f24582k = true;
            aVar.m21140b(this.f24575d, e14);
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: r */
    public void mo21078r(InterfaceC4433k.a aVar, long j14) {
        this.f24580i = aVar;
        InterfaceC4433k interfaceC4433k = this.f24579h;
        if (interfaceC4433k != null) {
            interfaceC4433k.mo21078r(this, m21134s(this.f24576e));
        }
    }

    /* renamed from: s */
    public final long m21134s(long j14) {
        long j15 = this.f24583l;
        return j15 != -9223372036854775807L ? j15 : j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: t */
    public void mo21080t(long j14, boolean z14) {
        ((InterfaceC4433k) C4197k0.m19260i(this.f24579h)).mo21080t(j14, z14);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u.a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo20298j(InterfaceC4433k interfaceC4433k) {
        ((InterfaceC4433k.a) C4197k0.m19260i(this.f24580i)).mo20298j(this);
    }

    /* renamed from: v */
    public void m21136v(long j14) {
        this.f24583l = j14;
    }

    /* renamed from: w */
    public void m21137w() {
        if (this.f24579h != null) {
            ((InterfaceC4434l) C4176a.m19074e(this.f24578g)).mo20405d(this.f24579h);
        }
    }

    /* renamed from: x */
    public void m21138x(InterfaceC4434l interfaceC4434l) {
        C4176a.m19076g(this.f24578g == null);
        this.f24578g = interfaceC4434l;
    }
}
