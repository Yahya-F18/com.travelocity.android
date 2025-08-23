package p308i3;

import android.os.CancellationSignal;

/* compiled from: CancellationSignal.java */
@Deprecated
/* renamed from: i3.d */
/* loaded from: classes.dex */
public final class C33546d {

    /* renamed from: a */
    public boolean f126720a;

    /* renamed from: b */
    public a f126721b;

    /* renamed from: c */
    public Object f126722c;

    /* renamed from: d */
    public boolean f126723d;

    /* compiled from: CancellationSignal.java */
    /* renamed from: i3.d$a */
    public interface a {
        void onCancel();
    }

    /* renamed from: a */
    public void m99649a() {
        synchronized (this) {
            try {
                if (this.f126720a) {
                    return;
                }
                this.f126720a = true;
                this.f126723d = true;
                a aVar = this.f126721b;
                Object obj = this.f126722c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th4) {
                        synchronized (this) {
                            this.f126723d = false;
                            notifyAll();
                            throw th4;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f126723d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public void m99650b(a aVar) {
        synchronized (this) {
            try {
                m99651c();
                if (this.f126721b == aVar) {
                    return;
                }
                this.f126721b = aVar;
                if (this.f126720a && aVar != null) {
                    aVar.onCancel();
                }
            } finally {
            }
        }
    }

    /* renamed from: c */
    public final void m99651c() throws InterruptedException {
        while (this.f126723d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
