package qo3;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import ap3.C5067k;
import bp3.C6838a;
import bp3.C6844g;
import bp3.C6847j;
import bp3.EnumC6839b;
import bp3.EnumC6840c;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Timer;
import cp3.C20440m;
import cp3.EnumC20431d;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import ro3.C65782a;
import uo3.C76121a;
import vo3.C78150f;

/* compiled from: AppStateMonitor.java */
/* renamed from: qo3.a */
/* loaded from: classes10.dex */
public class C62835a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: u */
    public static final C76121a f250655u = C76121a.m238306e();

    /* renamed from: v */
    public static volatile C62835a f250656v;

    /* renamed from: d */
    public final WeakHashMap<Activity, Boolean> f250657d;

    /* renamed from: e */
    public final WeakHashMap<Activity, C62838d> f250658e;

    /* renamed from: f */
    public final WeakHashMap<Activity, C62837c> f250659f;

    /* renamed from: g */
    public final WeakHashMap<Activity, Trace> f250660g;

    /* renamed from: h */
    public final Map<String, Long> f250661h;

    /* renamed from: i */
    public final Set<WeakReference<b>> f250662i;

    /* renamed from: j */
    public Set<a> f250663j;

    /* renamed from: k */
    public final AtomicInteger f250664k;

    /* renamed from: l */
    public final C5067k f250665l;

    /* renamed from: m */
    public final C65782a f250666m;

    /* renamed from: n */
    public final C6838a f250667n;

    /* renamed from: o */
    public final boolean f250668o;

    /* renamed from: p */
    public Timer f250669p;

    /* renamed from: q */
    public Timer f250670q;

    /* renamed from: r */
    public EnumC20431d f250671r;

    /* renamed from: s */
    public boolean f250672s;

    /* renamed from: t */
    public boolean f250673t;

    /* compiled from: AppStateMonitor.java */
    /* renamed from: qo3.a$a */
    public interface a {
        /* renamed from: a */
        void mo189717a();
    }

    /* compiled from: AppStateMonitor.java */
    /* renamed from: qo3.a$b */
    public interface b {
        void onUpdateAppState(EnumC20431d enumC20431d);
    }

    public C62835a(C5067k c5067k, C6838a c6838a) {
        this(c5067k, c6838a, C65782a.m206465g(), m195691g());
    }

    /* renamed from: b */
    public static C62835a m195689b() {
        if (f250656v == null) {
            synchronized (C62835a.class) {
                try {
                    if (f250656v == null) {
                        f250656v = new C62835a(C5067k.m23968k(), new C6838a());
                    }
                } finally {
                }
            }
        }
        return f250656v;
    }

    /* renamed from: c */
    public static String m195690c(Activity activity) {
        return "_st_" + activity.getClass().getSimpleName();
    }

    /* renamed from: g */
    public static boolean m195691g() {
        return C62838d.m195707a();
    }

    /* renamed from: a */
    public EnumC20431d m195692a() {
        return this.f250671r;
    }

    /* renamed from: d */
    public void m195693d(@NonNull String str, long j14) {
        synchronized (this.f250661h) {
            try {
                Long l14 = this.f250661h.get(str);
                if (l14 == null) {
                    this.f250661h.put(str, Long.valueOf(j14));
                } else {
                    this.f250661h.put(str, Long.valueOf(l14.longValue() + j14));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public void m195694e(int i14) {
        this.f250664k.addAndGet(i14);
    }

    /* renamed from: f */
    public boolean m195695f() {
        return this.f250673t;
    }

    /* renamed from: h */
    public boolean m195696h() {
        return this.f250668o;
    }

    /* renamed from: i */
    public synchronized void m195697i(Context context) {
        if (this.f250672s) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.f250672s = true;
        }
    }

    /* renamed from: j */
    public void m195698j(a aVar) {
        synchronized (this.f250663j) {
            this.f250663j.add(aVar);
        }
    }

    /* renamed from: k */
    public void m195699k(WeakReference<b> weakReference) {
        synchronized (this.f250662i) {
            this.f250662i.add(weakReference);
        }
    }

    /* renamed from: l */
    public final void m195700l() {
        synchronized (this.f250663j) {
            try {
                for (a aVar : this.f250663j) {
                    if (aVar != null) {
                        aVar.mo189717a();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: m */
    public final void m195701m(Activity activity) {
        Trace trace = this.f250660g.get(activity);
        if (trace == null) {
            return;
        }
        this.f250660g.remove(activity);
        C6844g<C78150f.a> c6844gM195711e = this.f250658e.get(activity).m195711e();
        if (!c6844gM195711e.m29486d()) {
            f250655u.m238316k("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        } else {
            C6847j.m29489a(trace, c6844gM195711e.m29485c());
            trace.stop();
        }
    }

    /* renamed from: n */
    public final void m195702n(String str, Timer timer, Timer timer2) {
        if (this.f250666m.m206476K()) {
            C20440m.b bVarM59644j = C20440m.m59611L().m59652r(str).m59650p(timer.m53720e()).m59651q(timer.m53719d(timer2)).m59644j(SessionManager.getInstance().perfSession().m53700a());
            int andSet = this.f250664k.getAndSet(0);
            synchronized (this.f250661h) {
                try {
                    bVarM59644j.m59646l(this.f250661h);
                    if (andSet != 0) {
                        bVarM59644j.m59648n(EnumC6839b.TRACE_STARTED_NOT_STOPPED.toString(), andSet);
                    }
                    this.f250661h.clear();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            this.f250665l.m23988x(bVarM59644j.build(), EnumC20431d.FOREGROUND_BACKGROUND);
        }
    }

    /* renamed from: o */
    public final void m195703o(Activity activity) {
        if (m195696h() && this.f250666m.m206476K()) {
            C62838d c62838d = new C62838d(activity);
            this.f250658e.put(activity, c62838d);
            if (activity instanceof FragmentActivity) {
                C62837c c62837c = new C62837c(this.f250667n, this.f250665l, this, c62838d);
                this.f250659f.put(activity, c62837c);
                ((FragmentActivity) activity).getSupportFragmentManager().m18183q1(c62837c, true);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        m195703o(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f250658e.remove(activity);
        if (this.f250659f.containsKey(activity)) {
            ((FragmentActivity) activity).getSupportFragmentManager().m18123O1(this.f250659f.remove(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.f250657d.isEmpty()) {
                this.f250669p = this.f250667n.m29472a();
                this.f250657d.put(activity, Boolean.TRUE);
                if (this.f250673t) {
                    m195705q(EnumC20431d.FOREGROUND);
                    m195700l();
                    this.f250673t = false;
                } else {
                    m195702n(EnumC6840c.BACKGROUND_TRACE_NAME.toString(), this.f250670q, this.f250669p);
                    m195705q(EnumC20431d.FOREGROUND);
                }
            } else {
                this.f250657d.put(activity, Boolean.TRUE);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        try {
            if (m195696h() && this.f250666m.m206476K()) {
                if (!this.f250658e.containsKey(activity)) {
                    m195703o(activity);
                }
                this.f250658e.get(activity).m195709c();
                Trace trace = new Trace(m195690c(activity), this.f250665l, this.f250667n, this);
                trace.start();
                this.f250660g.put(activity, trace);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        try {
            if (m195696h()) {
                m195701m(activity);
            }
            if (this.f250657d.containsKey(activity)) {
                this.f250657d.remove(activity);
                if (this.f250657d.isEmpty()) {
                    this.f250670q = this.f250667n.m29472a();
                    m195702n(EnumC6840c.FOREGROUND_TRACE_NAME.toString(), this.f250669p, this.f250670q);
                    m195705q(EnumC20431d.BACKGROUND);
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: p */
    public void m195704p(WeakReference<b> weakReference) {
        synchronized (this.f250662i) {
            this.f250662i.remove(weakReference);
        }
    }

    /* renamed from: q */
    public final void m195705q(EnumC20431d enumC20431d) {
        this.f250671r = enumC20431d;
        synchronized (this.f250662i) {
            try {
                Iterator<WeakReference<b>> it = this.f250662i.iterator();
                while (it.hasNext()) {
                    b bVar = it.next().get();
                    if (bVar != null) {
                        bVar.onUpdateAppState(this.f250671r);
                    } else {
                        it.remove();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public C62835a(C5067k c5067k, C6838a c6838a, C65782a c65782a, boolean z14) {
        this.f250657d = new WeakHashMap<>();
        this.f250658e = new WeakHashMap<>();
        this.f250659f = new WeakHashMap<>();
        this.f250660g = new WeakHashMap<>();
        this.f250661h = new HashMap();
        this.f250662i = new HashSet();
        this.f250663j = new HashSet();
        this.f250664k = new AtomicInteger(0);
        this.f250671r = EnumC20431d.BACKGROUND;
        this.f250672s = false;
        this.f250673t = true;
        this.f250665l = c5067k;
        this.f250667n = c6838a;
        this.f250666m = c65782a;
        this.f250668o = z14;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
