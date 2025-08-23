package com.google.firebase.perf.metrics;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4126q;
import androidx.view.C4120n0;
import androidx.view.InterfaceC4110l0;
import androidx.view.InterfaceC4147w;
import ap3.C5067k;
import bp3.C6838a;
import bp3.EnumC6840c;
import bp3.ViewTreeObserverOnDrawListenerC6842e;
import bp3.ViewTreeObserverOnPreDrawListenerC6845h;
import com.google.firebase.AbstractC19333m;
import com.google.firebase.FirebaseApp;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Timer;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import cp3.C20440m;
import cp3.EnumC20431d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import ro3.C65782a;
import uo3.C76121a;

/* loaded from: classes10.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, InterfaceC4147w {

    /* renamed from: B */
    @NonNull
    public static final Timer f64058B = new C6838a().m29472a();

    /* renamed from: C */
    public static final long f64059C = TimeUnit.MINUTES.toMicros(1);

    /* renamed from: D */
    public static volatile AppStartTrace f64060D;

    /* renamed from: E */
    public static ExecutorService f64061E;

    /* renamed from: e */
    public final C5067k f64064e;

    /* renamed from: f */
    public final C6838a f64065f;

    /* renamed from: g */
    public final C65782a f64066g;

    /* renamed from: h */
    public final C20440m.b f64067h;

    /* renamed from: i */
    public Context f64068i;

    /* renamed from: j */
    public WeakReference<Activity> f64069j;

    /* renamed from: k */
    public WeakReference<Activity> f64070k;

    /* renamed from: m */
    public final Timer f64072m;

    /* renamed from: n */
    public final Timer f64073n;

    /* renamed from: w */
    public PerfSession f64082w;

    /* renamed from: d */
    public boolean f64063d = false;

    /* renamed from: l */
    public boolean f64071l = false;

    /* renamed from: o */
    public Timer f64074o = null;

    /* renamed from: p */
    public Timer f64075p = null;

    /* renamed from: q */
    public Timer f64076q = null;

    /* renamed from: r */
    public Timer f64077r = null;

    /* renamed from: s */
    public Timer f64078s = null;

    /* renamed from: t */
    public Timer f64079t = null;

    /* renamed from: u */
    public Timer f64080u = null;

    /* renamed from: v */
    public Timer f64081v = null;

    /* renamed from: x */
    public boolean f64083x = false;

    /* renamed from: y */
    public int f64084y = 0;

    /* renamed from: z */
    public final ViewTreeObserverOnDrawListenerC19399b f64085z = new ViewTreeObserverOnDrawListenerC19399b();

    /* renamed from: A */
    public boolean f64062A = false;

    /* renamed from: com.google.firebase.perf.metrics.AppStartTrace$b */
    public final class ViewTreeObserverOnDrawListenerC19399b implements ViewTreeObserver.OnDrawListener {
        public ViewTreeObserverOnDrawListenerC19399b() {
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            AppStartTrace.m53648h(AppStartTrace.this);
        }
    }

    /* renamed from: com.google.firebase.perf.metrics.AppStartTrace$c */
    public static class RunnableC19400c implements Runnable {

        /* renamed from: d */
        public final AppStartTrace f64087d;

        public RunnableC19400c(AppStartTrace appStartTrace) {
            this.f64087d = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f64087d.f64074o == null) {
                this.f64087d.f64083x = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppStartTrace(@NonNull C5067k c5067k, @NonNull C6838a c6838a, @NonNull C65782a c65782a, @NonNull ExecutorService executorService) {
        this.f64064e = c5067k;
        this.f64065f = c6838a;
        this.f64066g = c65782a;
        f64061E = executorService;
        this.f64067h = C20440m.m59611L().m59652r("_experiment_app_start_ttid");
        this.f64072m = Timer.m53715f(Process.getStartElapsedRealtime());
        AbstractC19333m abstractC19333m = (AbstractC19333m) FirebaseApp.m53247m().m53255j(AbstractC19333m.class);
        this.f64073n = abstractC19333m != null ? Timer.m53715f(abstractC19333m.mo53282b()) : null;
    }

    /* renamed from: h */
    public static /* synthetic */ int m53648h(AppStartTrace appStartTrace) {
        int i14 = appStartTrace.f64084y;
        appStartTrace.f64084y = i14 + 1;
        return i14;
    }

    /* renamed from: j */
    public static AppStartTrace m53649j() {
        return f64060D != null ? f64060D : m53650k(C5067k.m23968k(), new C6838a());
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* renamed from: k */
    public static AppStartTrace m53650k(C5067k c5067k, C6838a c6838a) {
        if (f64060D == null) {
            synchronized (AppStartTrace.class) {
                try {
                    if (f64060D == null) {
                        f64060D = new AppStartTrace(c5067k, c6838a, C65782a.m206465g(), new ThreadPoolExecutor(0, 1, 10 + f64059C, TimeUnit.SECONDS, new LinkedBlockingQueue()));
                    }
                } finally {
                }
            }
        }
        return f64060D;
    }

    /* renamed from: n */
    public static boolean m53651n(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        String str = packageName + ":";
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(str))) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    /* renamed from: i */
    public final Timer m53652i() {
        Timer timer = this.f64073n;
        return timer != null ? timer : f64058B;
    }

    @NonNull
    /* renamed from: l */
    public final Timer m53653l() {
        Timer timer = this.f64072m;
        return timer != null ? timer : m53652i();
    }

    /* renamed from: o */
    public final void m53654o() {
        C20440m.b bVarM59651q = C20440m.m59611L().m59652r(EnumC6840c.APP_START_TRACE_NAME.toString()).m59650p(m53652i().m53720e()).m59651q(m53652i().m53719d(this.f64076q));
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(C20440m.m59611L().m59652r(EnumC6840c.ON_CREATE_TRACE_NAME.toString()).m59650p(m53652i().m53720e()).m59651q(m53652i().m53719d(this.f64074o)).build());
        if (this.f64075p != null) {
            C20440m.b bVarM59611L = C20440m.m59611L();
            bVarM59611L.m59652r(EnumC6840c.ON_START_TRACE_NAME.toString()).m59650p(this.f64074o.m53720e()).m59651q(this.f64074o.m53719d(this.f64075p));
            arrayList.add(bVarM59611L.build());
            C20440m.b bVarM59611L2 = C20440m.m59611L();
            bVarM59611L2.m59652r(EnumC6840c.ON_RESUME_TRACE_NAME.toString()).m59650p(this.f64075p.m53720e()).m59651q(this.f64075p.m53719d(this.f64076q));
            arrayList.add(bVarM59611L2.build());
        }
        bVarM59651q.m59643i(arrayList).m59644j(this.f64082w.m53700a());
        this.f64064e.m23988x((C20440m) bVarM59651q.build(), EnumC20431d.FOREGROUND_BACKGROUND);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            if (!this.f64083x && this.f64074o == null) {
                this.f64062A = this.f64062A || m53651n(this.f64068i);
                this.f64069j = new WeakReference<>(activity);
                this.f64074o = this.f64065f.m29472a();
                if (m53653l().m53719d(this.f64074o) > f64059C) {
                    this.f64071l = true;
                }
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        View viewFindViewById;
        if (this.f64083x || this.f64071l || !this.f64066g.m206488h() || (viewFindViewById = activity.findViewById(R.id.content)) == null) {
            return;
        }
        viewFindViewById.getViewTreeObserver().removeOnDrawListener(this.f64085z);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        View viewFindViewById;
        try {
            if (!this.f64083x && !this.f64071l) {
                boolean zM206488h = this.f64066g.m206488h();
                if (zM206488h && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
                    viewFindViewById.getViewTreeObserver().addOnDrawListener(this.f64085z);
                    ViewTreeObserverOnDrawListenerC6842e.m29476b(viewFindViewById, new Runnable() { // from class: vo3.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f320128d.m53656q();
                        }
                    });
                    ViewTreeObserverOnPreDrawListenerC6845h.m29487a(viewFindViewById, new Runnable() { // from class: vo3.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f320129d.m53657r();
                        }
                    }, new Runnable() { // from class: vo3.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f320130d.m53658s();
                        }
                    });
                }
                if (this.f64076q != null) {
                    return;
                }
                this.f64070k = new WeakReference<>(activity);
                this.f64076q = this.f64065f.m29472a();
                this.f64082w = SessionManager.getInstance().perfSession();
                C76121a.m238306e().m238307a("onResume(): " + activity.getClass().getName() + ": " + m53652i().m53719d(this.f64076q) + " microseconds");
                f64061E.execute(new Runnable() { // from class: vo3.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f320131d.m53654o();
                    }
                });
                if (!zM206488h) {
                    m53660u();
                }
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.f64083x && this.f64075p == null && !this.f64071l) {
            this.f64075p = this.f64065f.m29472a();
        }
    }

    @Keep
    @InterfaceC4110l0(AbstractC4126q.a.ON_STOP)
    public void onAppEnteredBackground() {
        if (this.f64083x || this.f64071l || this.f64078s != null) {
            return;
        }
        this.f64078s = this.f64065f.m29472a();
        this.f64067h.m59645k(C20440m.m59611L().m59652r("_experiment_firstBackgrounding").m59650p(m53653l().m53720e()).m59651q(m53653l().m53719d(this.f64078s)).build());
    }

    @Keep
    @InterfaceC4110l0(AbstractC4126q.a.ON_START)
    public void onAppEnteredForeground() {
        if (this.f64083x || this.f64071l || this.f64077r != null) {
            return;
        }
        this.f64077r = this.f64065f.m29472a();
        this.f64067h.m59645k(C20440m.m59611L().m59652r("_experiment_firstForegrounding").m59650p(m53653l().m53720e()).m59651q(m53653l().m53719d(this.f64077r)).build());
    }

    /* renamed from: p */
    public final void m53655p(final C20440m.b bVar) {
        if (this.f64079t == null || this.f64080u == null || this.f64081v == null) {
            return;
        }
        f64061E.execute(new Runnable() { // from class: vo3.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f320132d.f64064e.m23988x(bVar.build(), EnumC20431d.FOREGROUND_BACKGROUND);
            }
        });
        m53660u();
    }

    /* renamed from: q */
    public final void m53656q() {
        if (this.f64081v != null) {
            return;
        }
        this.f64081v = this.f64065f.m29472a();
        this.f64067h.m59645k(C20440m.m59611L().m59652r("_experiment_onDrawFoQ").m59650p(m53653l().m53720e()).m59651q(m53653l().m53719d(this.f64081v)).build());
        if (this.f64072m != null) {
            this.f64067h.m59645k(C20440m.m59611L().m59652r("_experiment_procStart_to_classLoad").m59650p(m53653l().m53720e()).m59651q(m53653l().m53719d(m53652i())).build());
        }
        this.f64067h.m59649o("systemDeterminedForeground", this.f64062A ? InterfaceC20301b.a.f69438p : "false");
        this.f64067h.m59648n("onDrawCount", this.f64084y);
        this.f64067h.m59644j(this.f64082w.m53700a());
        m53655p(this.f64067h);
    }

    /* renamed from: r */
    public final void m53657r() {
        if (this.f64079t != null) {
            return;
        }
        this.f64079t = this.f64065f.m29472a();
        this.f64067h.m59650p(m53653l().m53720e()).m59651q(m53653l().m53719d(this.f64079t));
        m53655p(this.f64067h);
    }

    /* renamed from: s */
    public final void m53658s() {
        if (this.f64080u != null) {
            return;
        }
        this.f64080u = this.f64065f.m29472a();
        this.f64067h.m59645k(C20440m.m59611L().m59652r("_experiment_preDrawFoQ").m59650p(m53653l().m53720e()).m59651q(m53653l().m53719d(this.f64080u)).build());
        m53655p(this.f64067h);
    }

    /* renamed from: t */
    public synchronized void m53659t(@NonNull Context context) {
        try {
            if (this.f64063d) {
                return;
            }
            C4120n0.m18726k().getLifecycle().mo18743a(this);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
                this.f64062A = this.f64062A || m53651n(applicationContext);
                this.f64063d = true;
                this.f64068i = applicationContext;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: u */
    public synchronized void m53660u() {
        if (this.f64063d) {
            C4120n0.m18726k().getLifecycle().mo18746d(this);
            ((Application) this.f64068i).unregisterActivityLifecycleCallbacks(this);
            this.f64063d = false;
        }
    }

    @Keep
    public static void setLauncherActivityOnCreateTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnResumeTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnStartTime(String str) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
