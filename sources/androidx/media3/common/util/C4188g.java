package androidx.media3.common.util;

/* compiled from: ConditionVariable.java */
/* renamed from: androidx.media3.common.util.g */
/* loaded from: classes.dex */
public class C4188g {

    /* renamed from: a */
    public final InterfaceC4182d f22994a;

    /* renamed from: b */
    public boolean f22995b;

    public C4188g() {
        this(InterfaceC4182d.f22979a);
    }

    /* renamed from: a */
    public synchronized void m19148a() throws InterruptedException {
        while (!this.f22995b) {
            wait();
        }
    }

    /* renamed from: b */
    public synchronized void m19149b() {
        boolean z14 = false;
        while (!this.f22995b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z14 = true;
            }
        }
        if (z14) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: c */
    public synchronized boolean m19150c() {
        boolean z14;
        z14 = this.f22995b;
        this.f22995b = false;
        return z14;
    }

    /* renamed from: d */
    public synchronized boolean m19151d() {
        return this.f22995b;
    }

    /* renamed from: e */
    public synchronized boolean m19152e() {
        if (this.f22995b) {
            return false;
        }
        this.f22995b = true;
        notifyAll();
        return true;
    }

    public C4188g(InterfaceC4182d interfaceC4182d) {
        this.f22994a = interfaceC4182d;
    }
}
