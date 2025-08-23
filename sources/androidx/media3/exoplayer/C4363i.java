package androidx.media3.exoplayer;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.InterfaceC4182d;
import p200e5.C24026w;

/* compiled from: DefaultMediaClock.java */
/* renamed from: androidx.media3.exoplayer.i */
/* loaded from: classes.dex */
public final class C4363i implements InterfaceC4377l1 {

    /* renamed from: d */
    public final C4400n2 f24125d;

    /* renamed from: e */
    public final a f24126e;

    /* renamed from: f */
    public InterfaceC4366i2 f24127f;

    /* renamed from: g */
    public InterfaceC4377l1 f24128g;

    /* renamed from: h */
    public boolean f24129h = true;

    /* renamed from: i */
    public boolean f24130i;

    /* compiled from: DefaultMediaClock.java */
    /* renamed from: androidx.media3.exoplayer.i$a */
    public interface a {
        void onPlaybackParametersChanged(C24026w c24026w);
    }

    public C4363i(a aVar, InterfaceC4182d interfaceC4182d) {
        this.f24126e = aVar;
        this.f24125d = new C4400n2(interfaceC4182d);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: L */
    public long mo19786L() {
        return this.f24129h ? this.f24125d.mo19786L() : ((InterfaceC4377l1) C4176a.m19074e(this.f24128g)).mo19786L();
    }

    /* renamed from: a */
    public void m20541a(InterfaceC4366i2 interfaceC4366i2) {
        if (interfaceC4366i2 == this.f24127f) {
            this.f24128g = null;
            this.f24127f = null;
            this.f24129h = true;
        }
    }

    /* renamed from: b */
    public void m20542b(InterfaceC4366i2 interfaceC4366i2) throws ExoPlaybackException {
        InterfaceC4377l1 interfaceC4377l1;
        InterfaceC4377l1 interfaceC4377l1Mo19815x = interfaceC4366i2.mo19815x();
        if (interfaceC4377l1Mo19815x == null || interfaceC4377l1Mo19815x == (interfaceC4377l1 = this.f24128g)) {
            return;
        }
        if (interfaceC4377l1 != null) {
            throw ExoPlaybackException.m19547f(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f24128g = interfaceC4377l1Mo19815x;
        this.f24127f = interfaceC4366i2;
        interfaceC4377l1Mo19815x.mo19796d(this.f24125d.mo19799e());
    }

    /* renamed from: c */
    public void m20543c(long j14) {
        this.f24125d.m20819a(j14);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: d */
    public void mo19796d(C24026w c24026w) {
        InterfaceC4377l1 interfaceC4377l1 = this.f24128g;
        if (interfaceC4377l1 != null) {
            interfaceC4377l1.mo19796d(c24026w);
            c24026w = this.f24128g.mo19799e();
        }
        this.f24125d.mo19796d(c24026w);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: e */
    public C24026w mo19799e() {
        InterfaceC4377l1 interfaceC4377l1 = this.f24128g;
        return interfaceC4377l1 != null ? interfaceC4377l1.mo19799e() : this.f24125d.mo19799e();
    }

    /* renamed from: f */
    public final boolean m20544f(boolean z14) {
        InterfaceC4366i2 interfaceC4366i2 = this.f24127f;
        if (interfaceC4366i2 == null || interfaceC4366i2.mo786b()) {
            return true;
        }
        if (this.f24127f.isReady()) {
            return false;
        }
        return z14 || this.f24127f.mo19965j();
    }

    /* renamed from: g */
    public void m20545g() {
        this.f24130i = true;
        this.f24125d.m20820b();
    }

    /* renamed from: h */
    public void m20546h() {
        this.f24130i = false;
        this.f24125d.m20821c();
    }

    /* renamed from: i */
    public long m20547i(boolean z14) {
        m20548j(z14);
        return mo19786L();
    }

    /* renamed from: j */
    public final void m20548j(boolean z14) {
        if (m20544f(z14)) {
            this.f24129h = true;
            if (this.f24130i) {
                this.f24125d.m20820b();
                return;
            }
            return;
        }
        InterfaceC4377l1 interfaceC4377l1 = (InterfaceC4377l1) C4176a.m19074e(this.f24128g);
        long jMo19786L = interfaceC4377l1.mo19786L();
        if (this.f24129h) {
            if (jMo19786L < this.f24125d.mo19786L()) {
                this.f24125d.m20821c();
                return;
            } else {
                this.f24129h = false;
                if (this.f24130i) {
                    this.f24125d.m20820b();
                }
            }
        }
        this.f24125d.m20819a(jMo19786L);
        C24026w c24026wMo19799e = interfaceC4377l1.mo19799e();
        if (c24026wMo19799e.equals(this.f24125d.mo19799e())) {
            return;
        }
        this.f24125d.mo19796d(c24026wMo19799e);
        this.f24126e.onPlaybackParametersChanged(c24026wMo19799e);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: m */
    public boolean mo19808m() {
        return this.f24129h ? this.f24125d.mo19808m() : ((InterfaceC4377l1) C4176a.m19074e(this.f24128g)).mo19808m();
    }
}
