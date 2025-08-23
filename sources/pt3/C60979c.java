package pt3;

import java.util.concurrent.atomic.AtomicReference;
import rx3.InterfaceC66731b;
import tt3.C74134a;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80856x;

/* compiled from: AtomicThrowable.java */
/* renamed from: pt3.c */
/* loaded from: classes11.dex */
public final class C60979c extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    /* renamed from: a */
    public Throwable m190435a() {
        return C60986j.m190457e(this);
    }

    /* renamed from: b */
    public boolean m190436b(Throwable th4) {
        return C60986j.m190453a(this, th4);
    }

    /* renamed from: c */
    public boolean m190437c(Throwable th4) {
        if (m190436b(th4)) {
            return true;
        }
        C74134a.m233755t(th4);
        return false;
    }

    /* renamed from: d */
    public void m190438d() {
        Throwable thM190435a = m190435a();
        if (thM190435a == null || thM190435a == C60986j.f242643a) {
            return;
        }
        C74134a.m233755t(thM190435a);
    }

    /* renamed from: e */
    public void m190439e(InterfaceC66731b<?> interfaceC66731b) {
        Throwable thM190435a = m190435a();
        if (thM190435a == null) {
            interfaceC66731b.onComplete();
        } else if (thM190435a != C60986j.f242643a) {
            interfaceC66731b.onError(thM190435a);
        }
    }

    /* renamed from: f */
    public void m190440f(InterfaceC80835c interfaceC80835c) {
        Throwable thM190435a = m190435a();
        if (thM190435a == null) {
            interfaceC80835c.onComplete();
        } else if (thM190435a != C60986j.f242643a) {
            interfaceC80835c.onError(thM190435a);
        }
    }

    /* renamed from: g */
    public void m190441g(InterfaceC80856x<?> interfaceC80856x) {
        Throwable thM190435a = m190435a();
        if (thM190435a == null) {
            interfaceC80856x.onComplete();
        } else if (thM190435a != C60986j.f242643a) {
            interfaceC80856x.onError(thM190435a);
        }
    }
}
