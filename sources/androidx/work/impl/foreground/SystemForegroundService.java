package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.view.ServiceC4082c0;
import androidx.work.AbstractC4957v;
import androidx.work.impl.foreground.C4940a;

/* loaded from: classes12.dex */
public class SystemForegroundService extends ServiceC4082c0 implements C4940a.b {

    /* renamed from: i */
    public static final String f26991i = AbstractC4957v.m23600i("SystemFgService");

    /* renamed from: j */
    public static SystemForegroundService f26992j = null;

    /* renamed from: e */
    public Handler f26993e;

    /* renamed from: f */
    public boolean f26994f;

    /* renamed from: g */
    public C4940a f26995g;

    /* renamed from: h */
    public NotificationManager f26996h;

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$a */
    public class RunnableC4935a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ int f26997d;

        /* renamed from: e */
        public final /* synthetic */ Notification f26998e;

        /* renamed from: f */
        public final /* synthetic */ int f26999f;

        public RunnableC4935a(int i14, Notification notification, int i15) {
            this.f26997d = i14;
            this.f26998e = notification;
            this.f26999f = i15;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 31) {
                C4939e.m23551a(SystemForegroundService.this, this.f26997d, this.f26998e, this.f26999f);
            } else {
                C4938d.m23550a(SystemForegroundService.this, this.f26997d, this.f26998e, this.f26999f);
            }
        }
    }

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$b */
    public class RunnableC4936b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ int f27001d;

        /* renamed from: e */
        public final /* synthetic */ Notification f27002e;

        public RunnableC4936b(int i14, Notification notification) {
            this.f27001d = i14;
            this.f27002e = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f26996h.notify(this.f27001d, this.f27002e);
        }
    }

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$c */
    public class RunnableC4937c implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ int f27004d;

        public RunnableC4937c(int i14) {
            this.f27004d = i14;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f26996h.cancel(this.f27004d);
        }
    }

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$d */
    public static class C4938d {
        /* renamed from: a */
        public static void m23550a(Service service, int i14, Notification notification, int i15) {
            service.startForeground(i14, notification, i15);
        }
    }

    /* renamed from: androidx.work.impl.foreground.SystemForegroundService$e */
    public static class C4939e {
        /* renamed from: a */
        public static void m23551a(Service service, int i14, Notification notification, int i15) {
            try {
                service.startForeground(i14, notification, i15);
            } catch (ForegroundServiceStartNotAllowedException e14) {
                AbstractC4957v.m23598e().mo23609l(SystemForegroundService.f26991i, "Unable to start foreground service", e14);
            } catch (SecurityException e15) {
                AbstractC4957v.m23598e().mo23609l(SystemForegroundService.f26991i, "Unable to start foreground service", e15);
            }
        }
    }

    /* renamed from: f */
    private void m23546f() {
        this.f26993e = new Handler(Looper.getMainLooper());
        this.f26996h = (NotificationManager) getApplicationContext().getSystemService("notification");
        C4940a c4940a = new C4940a(getApplicationContext());
        this.f26995g = c4940a;
        c4940a.m23563n(this);
    }

    @Override // androidx.work.impl.foreground.C4940a.b
    /* renamed from: a */
    public void mo23547a(int i14, @NonNull Notification notification) {
        this.f26993e.post(new RunnableC4936b(i14, notification));
    }

    @Override // androidx.work.impl.foreground.C4940a.b
    /* renamed from: c */
    public void mo23548c(int i14, int i15, @NonNull Notification notification) {
        this.f26993e.post(new RunnableC4935a(i14, notification, i15));
    }

    @Override // androidx.work.impl.foreground.C4940a.b
    /* renamed from: d */
    public void mo23549d(int i14) {
        this.f26993e.post(new RunnableC4937c(i14));
    }

    @Override // androidx.view.ServiceC4082c0, android.app.Service
    public void onCreate() {
        super.onCreate();
        f26992j = this;
        m23546f();
    }

    @Override // androidx.view.ServiceC4082c0, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f26995g.m23561l();
    }

    @Override // androidx.view.ServiceC4082c0, android.app.Service
    public int onStartCommand(Intent intent, int i14, int i15) {
        super.onStartCommand(intent, i14, i15);
        if (this.f26994f) {
            AbstractC4957v.m23598e().mo23605f(f26991i, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f26995g.m23561l();
            m23546f();
            this.f26994f = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f26995g.m23562m(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.C4940a.b
    public void stop() {
        this.f26994f = true;
        AbstractC4957v.m23598e().mo23601a(f26991i, "All commands completed.");
        stopForeground(true);
        f26992j = null;
        stopSelf();
    }
}
