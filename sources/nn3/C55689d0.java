package nn3;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
import kn3.C40948g;
import kn3.InterfaceC40942a;
import vn3.InterfaceC78121j;

/* compiled from: CrashlyticsUncaughtExceptionHandler.java */
/* renamed from: nn3.d0 */
/* loaded from: classes10.dex */
public class C55689d0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: d */
    public final a f220737d;

    /* renamed from: e */
    public final InterfaceC78121j f220738e;

    /* renamed from: f */
    public final Thread.UncaughtExceptionHandler f220739f;

    /* renamed from: g */
    public final InterfaceC40942a f220740g;

    /* renamed from: h */
    public final AtomicBoolean f220741h = new AtomicBoolean(false);

    /* compiled from: CrashlyticsUncaughtExceptionHandler.java */
    /* renamed from: nn3.d0$a */
    public interface a {
        /* renamed from: a */
        void mo173692a(InterfaceC78121j interfaceC78121j, Thread thread, Throwable th4);
    }

    public C55689d0(a aVar, InterfaceC78121j interfaceC78121j, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, InterfaceC40942a interfaceC40942a) {
        this.f220737d = aVar;
        this.f220738e = interfaceC78121j;
        this.f220739f = uncaughtExceptionHandler;
        this.f220740g = interfaceC40942a;
    }

    /* renamed from: a */
    public boolean m173690a() {
        return this.f220741h.get();
    }

    /* renamed from: b */
    public final boolean m173691b(Thread thread, Throwable th4) {
        if (thread == null) {
            C40948g.m122788f().m122792d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th4 == null) {
            C40948g.m122788f().m122792d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f220740g.mo122768b()) {
            return true;
        }
        C40948g.m122788f().m122790b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th4) {
        this.f220741h.set(true);
        try {
            try {
                if (m173691b(thread, th4)) {
                    this.f220737d.mo173692a(this.f220738e, thread, th4);
                } else {
                    C40948g.m122788f().m122790b("Uncaught exception will not be recorded by Crashlytics.");
                }
            } catch (Exception e14) {
                C40948g.m122788f().m122793e("An error occurred in the uncaught exception handler", e14);
                if (this.f220739f != null) {
                }
            }
            if (this.f220739f != null) {
                C40948g.m122788f().m122790b("Completed exception processing. Invoking default exception handler.");
                this.f220739f.uncaughtException(thread, th4);
            } else {
                C40948g.m122788f().m122790b("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f220741h.set(false);
        } catch (Throwable th5) {
            if (this.f220739f != null) {
                C40948g.m122788f().m122790b("Completed exception processing. Invoking default exception handler.");
                this.f220739f.uncaughtException(thread, th4);
            } else {
                C40948g.m122788f().m122790b("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f220741h.set(false);
            throw th5;
        }
    }
}
