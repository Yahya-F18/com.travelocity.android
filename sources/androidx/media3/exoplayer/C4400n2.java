package androidx.media3.exoplayer;

import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.InterfaceC4182d;
import p200e5.C24026w;

/* compiled from: StandaloneMediaClock.java */
/* renamed from: androidx.media3.exoplayer.n2 */
/* loaded from: classes.dex */
public final class C4400n2 implements InterfaceC4377l1 {

    /* renamed from: d */
    public final InterfaceC4182d f24337d;

    /* renamed from: e */
    public boolean f24338e;

    /* renamed from: f */
    public long f24339f;

    /* renamed from: g */
    public long f24340g;

    /* renamed from: h */
    public C24026w f24341h = C24026w.f84712d;

    public C4400n2(InterfaceC4182d interfaceC4182d) {
        this.f24337d = interfaceC4182d;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: L */
    public long mo19786L() {
        long j14 = this.f24339f;
        if (!this.f24338e) {
            return j14;
        }
        long jElapsedRealtime = this.f24337d.elapsedRealtime() - this.f24340g;
        C24026w c24026w = this.f24341h;
        return j14 + (c24026w.f84716a == 1.0f ? C4197k0.m19219R0(jElapsedRealtime) : c24026w.m70769a(jElapsedRealtime));
    }

    /* renamed from: a */
    public void m20819a(long j14) {
        this.f24339f = j14;
        if (this.f24338e) {
            this.f24340g = this.f24337d.elapsedRealtime();
        }
    }

    /* renamed from: b */
    public void m20820b() {
        if (this.f24338e) {
            return;
        }
        this.f24340g = this.f24337d.elapsedRealtime();
        this.f24338e = true;
    }

    /* renamed from: c */
    public void m20821c() {
        if (this.f24338e) {
            m20819a(mo19786L());
            this.f24338e = false;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: d */
    public void mo19796d(C24026w c24026w) {
        if (this.f24338e) {
            m20819a(mo19786L());
        }
        this.f24341h = c24026w;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: e */
    public C24026w mo19799e() {
        return this.f24341h;
    }
}
