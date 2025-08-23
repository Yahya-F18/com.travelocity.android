package androidx.media3.exoplayer;

import android.os.Looper;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.InterfaceC4182d;
import java.util.concurrent.TimeoutException;
import p200e5.AbstractC23998b0;

/* compiled from: PlayerMessage.java */
/* renamed from: androidx.media3.exoplayer.g2 */
/* loaded from: classes.dex */
public final class C4347g2 {

    /* renamed from: a */
    public final b f23891a;

    /* renamed from: b */
    public final a f23892b;

    /* renamed from: c */
    public final InterfaceC4182d f23893c;

    /* renamed from: d */
    public final AbstractC23998b0 f23894d;

    /* renamed from: e */
    public int f23895e;

    /* renamed from: f */
    public Object f23896f;

    /* renamed from: g */
    public Looper f23897g;

    /* renamed from: h */
    public int f23898h;

    /* renamed from: i */
    public long f23899i = -9223372036854775807L;

    /* renamed from: j */
    public boolean f23900j = true;

    /* renamed from: k */
    public boolean f23901k;

    /* renamed from: l */
    public boolean f23902l;

    /* renamed from: m */
    public boolean f23903m;

    /* renamed from: n */
    public boolean f23904n;

    /* compiled from: PlayerMessage.java */
    /* renamed from: androidx.media3.exoplayer.g2$a */
    public interface a {
        /* renamed from: e */
        void mo20286e(C4347g2 c4347g2);
    }

    /* compiled from: PlayerMessage.java */
    /* renamed from: androidx.media3.exoplayer.g2$b */
    public interface b {
        /* renamed from: n */
        void mo790n(int i14, Object obj) throws ExoPlaybackException;
    }

    public C4347g2(a aVar, b bVar, AbstractC23998b0 abstractC23998b0, int i14, InterfaceC4182d interfaceC4182d, Looper looper) {
        this.f23892b = aVar;
        this.f23891a = bVar;
        this.f23894d = abstractC23998b0;
        this.f23897g = looper;
        this.f23893c = interfaceC4182d;
        this.f23898h = i14;
    }

    /* renamed from: a */
    public synchronized boolean m20356a(long j14) throws InterruptedException, TimeoutException {
        boolean z14;
        try {
            C4176a.m19076g(this.f23901k);
            C4176a.m19076g(this.f23897g.getThread() != Thread.currentThread());
            long jElapsedRealtime = this.f23893c.elapsedRealtime() + j14;
            while (true) {
                z14 = this.f23903m;
                if (z14 || j14 <= 0) {
                    break;
                }
                this.f23893c.mo19088a();
                wait(j14);
                j14 = jElapsedRealtime - this.f23893c.elapsedRealtime();
            }
            if (!z14) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f23902l;
    }

    /* renamed from: b */
    public boolean m20357b() {
        return this.f23900j;
    }

    /* renamed from: c */
    public Looper m20358c() {
        return this.f23897g;
    }

    /* renamed from: d */
    public int m20359d() {
        return this.f23898h;
    }

    /* renamed from: e */
    public Object m20360e() {
        return this.f23896f;
    }

    /* renamed from: f */
    public long m20361f() {
        return this.f23899i;
    }

    /* renamed from: g */
    public b m20362g() {
        return this.f23891a;
    }

    /* renamed from: h */
    public AbstractC23998b0 m20363h() {
        return this.f23894d;
    }

    /* renamed from: i */
    public int m20364i() {
        return this.f23895e;
    }

    /* renamed from: j */
    public synchronized boolean m20365j() {
        return this.f23904n;
    }

    /* renamed from: k */
    public synchronized void m20366k(boolean z14) {
        this.f23902l = z14 | this.f23902l;
        this.f23903m = true;
        notifyAll();
    }

    /* renamed from: l */
    public C4347g2 m20367l() {
        C4176a.m19076g(!this.f23901k);
        if (this.f23899i == -9223372036854775807L) {
            C4176a.m19070a(this.f23900j);
        }
        this.f23901k = true;
        this.f23892b.mo20286e(this);
        return this;
    }

    /* renamed from: m */
    public C4347g2 m20368m(boolean z14) {
        C4176a.m19076g(!this.f23901k);
        this.f23900j = z14;
        return this;
    }

    /* renamed from: n */
    public C4347g2 m20369n(Object obj) {
        C4176a.m19076g(!this.f23901k);
        this.f23896f = obj;
        return this;
    }

    /* renamed from: o */
    public C4347g2 m20370o(long j14) {
        C4176a.m19076g(!this.f23901k);
        this.f23899i = j14;
        return this;
    }

    /* renamed from: p */
    public C4347g2 m20371p(int i14) {
        C4176a.m19076g(!this.f23901k);
        this.f23895e = i14;
        return this;
    }
}
