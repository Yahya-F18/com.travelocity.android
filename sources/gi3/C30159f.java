package gi3;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import bi3.C6609e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.EnumC18603e0;
import ei3.C24869k;
import io.ably.lib.transport.Defaults;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ki3.C40538e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57549a0;
import oi3.C57569k0;
import oi3.C57570l;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import yh3.C85472o;
import zh3.C87381b;

/* compiled from: ActivityLifecycleTracker.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0003R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\"\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u001cR\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010<R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010?R\u0014\u0010C\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, m122960d2 = {"Lgi3/f;", "", "<init>", "()V", "Landroid/app/Application;", "application", "", "appId", "", "x", "(Landroid/app/Application;Ljava/lang/String;)V", "", "o", "()Z", "Ljava/util/UUID;", "m", "()Ljava/util/UUID;", "Landroid/app/Activity;", "activity", "p", "(Landroid/app/Activity;)V", Defaults.ABLY_VERSION_PARAM, "l", "()Landroid/app/Activity;", "s", "r", "k", "b", "Ljava/lang/String;", "TAG", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/concurrent/ScheduledExecutorService;", "singleThreadExecutor", "Ljava/util/concurrent/ScheduledFuture;", "d", "Ljava/util/concurrent/ScheduledFuture;", "currentFuture", "e", "Ljava/lang/Object;", "currentFutureLock", "Ljava/util/concurrent/atomic/AtomicInteger;", PhoneLaunchActivity.TAG, "Ljava/util/concurrent/atomic/AtomicInteger;", "foregroundActivityCount", "Lgi3/m;", "g", "Lgi3/m;", "currentSession", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "tracking", "i", "", "j", "J", "currentActivityAppearTime", "", "I", "activityReferences", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "currActivity", "n", "()I", "sessionTimeoutInSeconds", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: gi3.f */
/* loaded from: classes7.dex */
public final class C30159f {

    /* renamed from: a */
    @NotNull
    public static final C30159f f112658a = new C30159f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG;

    /* renamed from: c, reason: from kotlin metadata */
    public static final ScheduledExecutorService singleThreadExecutor;

    /* renamed from: d, reason: from kotlin metadata */
    public static volatile ScheduledFuture<?> currentFuture;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Object currentFutureLock;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger foregroundActivityCount;

    /* renamed from: g, reason: from kotlin metadata */
    public static volatile C30166m currentSession;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean tracking;

    /* renamed from: i, reason: from kotlin metadata */
    public static String appId;

    /* renamed from: j, reason: from kotlin metadata */
    public static long currentActivityAppearTime;

    /* renamed from: k, reason: from kotlin metadata */
    public static int activityReferences;

    /* renamed from: l, reason: from kotlin metadata */
    public static WeakReference<Activity> currActivity;

    /* compiled from: ActivityLifecycleTracker.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, m122960d2 = {"gi3/f$a", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: gi3.f$a */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, C30159f.TAG, "onActivityCreated");
            C30160g.m90009a();
            C30159f.m89997p(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, C30159f.TAG, "onActivityDestroyed");
            C30159f.f112658a.m90007r(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, C30159f.TAG, "onActivityPaused");
            C30160g.m90009a();
            C30159f.f112658a.m90008s(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, C30159f.TAG, "onActivityResumed");
            C30160g.m90009a();
            C30159f.m90001v(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
            C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, C30159f.TAG, "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C30159f.activityReferences++;
            C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, C30159f.TAG, "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C57549a0.INSTANCE.m179790b(EnumC18603e0.APP_EVENTS, C30159f.TAG, "onActivityStopped");
            C85472o.INSTANCE.m268579h();
            C30159f.activityReferences--;
        }
    }

    static {
        String canonicalName = C30159f.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        TAG = canonicalName;
        singleThreadExecutor = Executors.newSingleThreadScheduledExecutor();
        currentFutureLock = new Object();
        foregroundActivityCount = new AtomicInteger(0);
        tracking = new AtomicBoolean(false);
    }

    @JvmStatic
    /* renamed from: l */
    public static final Activity m89994l() {
        WeakReference<Activity> weakReference = currActivity;
        if (weakReference == null || weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @JvmStatic
    /* renamed from: m */
    public static final UUID m89995m() {
        C30166m c30166m;
        if (currentSession == null || (c30166m = currentSession) == null) {
            return null;
        }
        return c30166m.getSessionId();
    }

    @JvmStatic
    /* renamed from: o */
    public static final boolean m89996o() {
        return activityReferences == 0;
    }

    @JvmStatic
    /* renamed from: p */
    public static final void m89997p(Activity activity) {
        singleThreadExecutor.execute(new Runnable() { // from class: gi3.d
            @Override // java.lang.Runnable
            public final void run() {
                C30159f.m89998q();
            }
        });
    }

    /* renamed from: q */
    public static final void m89998q() {
        if (currentSession == null) {
            currentSession = C30166m.INSTANCE.m90049b();
        }
    }

    /* renamed from: t */
    public static final void m89999t(final long j14, final String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "$activityName");
        if (currentSession == null) {
            currentSession = new C30166m(Long.valueOf(j14), null, null, 4, null);
        }
        C30166m c30166m = currentSession;
        if (c30166m != null) {
            c30166m.m90045k(Long.valueOf(j14));
        }
        if (foregroundActivityCount.get() <= 0) {
            Runnable runnable = new Runnable() { // from class: gi3.e
                @Override // java.lang.Runnable
                public final void run() {
                    C30159f.m90000u(j14, activityName);
                }
            };
            synchronized (currentFutureLock) {
                currentFuture = singleThreadExecutor.schedule(runnable, f112658a.m90006n(), TimeUnit.SECONDS);
                Unit unit = Unit.f159932a;
            }
        }
        long j15 = currentActivityAppearTime;
        C30162i.m90020e(activityName, j15 > 0 ? (j14 - j15) / 1000 : 0L);
        C30166m c30166m2 = currentSession;
        if (c30166m2 == null) {
            return;
        }
        c30166m2.m90047m();
    }

    /* renamed from: u */
    public static final void m90000u(long j14, String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "$activityName");
        if (currentSession == null) {
            currentSession = new C30166m(Long.valueOf(j14), null, null, 4, null);
        }
        if (foregroundActivityCount.get() <= 0) {
            C30167n c30167n = C30167n.f112700a;
            C30167n.m90052e(activityName, currentSession, appId);
            C30166m.INSTANCE.m90048a();
            currentSession = null;
        }
        synchronized (currentFutureLock) {
            currentFuture = null;
            Unit unit = Unit.f159932a;
        }
    }

    @JvmStatic
    /* renamed from: v */
    public static final void m90001v(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        currActivity = new WeakReference<>(activity);
        foregroundActivityCount.incrementAndGet();
        f112658a.m90005k();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        currentActivityAppearTime = jCurrentTimeMillis;
        final String strM179951t = C57569k0.m179951t(activity);
        C6609e.m28709l(activity);
        C87381b.m274450d(activity);
        C40538e.m121771h(activity);
        C24869k.m73803b();
        final Context applicationContext = activity.getApplicationContext();
        singleThreadExecutor.execute(new Runnable() { // from class: gi3.b
            @Override // java.lang.Runnable
            public final void run() {
                C30159f.m90002w(jCurrentTimeMillis, strM179951t, applicationContext);
            }
        });
    }

    /* renamed from: w */
    public static final void m90002w(long j14, String activityName, Context appContext) {
        C30166m c30166m;
        Intrinsics.checkNotNullParameter(activityName, "$activityName");
        C30166m c30166m2 = currentSession;
        Long lM90039e = c30166m2 == null ? null : c30166m2.getSessionLastEventTime();
        if (currentSession == null) {
            currentSession = new C30166m(Long.valueOf(j14), null, null, 4, null);
            C30167n c30167n = C30167n.f112700a;
            String str = appId;
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            C30167n.m90051c(activityName, null, str, appContext);
        } else if (lM90039e != null) {
            long jLongValue = j14 - lM90039e.longValue();
            if (jLongValue > f112658a.m90006n() * 1000) {
                C30167n c30167n2 = C30167n.f112700a;
                C30167n.m90052e(activityName, currentSession, appId);
                String str2 = appId;
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                C30167n.m90051c(activityName, null, str2, appContext);
                currentSession = new C30166m(Long.valueOf(j14), null, null, 4, null);
            } else if (jLongValue > 1000 && (c30166m = currentSession) != null) {
                c30166m.m90042h();
            }
        }
        C30166m c30166m3 = currentSession;
        if (c30166m3 != null) {
            c30166m3.m90045k(Long.valueOf(j14));
        }
        C30166m c30166m4 = currentSession;
        if (c30166m4 == null) {
            return;
        }
        c30166m4.m90047m();
    }

    @JvmStatic
    /* renamed from: x */
    public static final void m90003x(@NotNull Application application, String appId2) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (tracking.compareAndSet(false, true)) {
            C57570l c57570l = C57570l.f228827a;
            C57570l.m179979a(C57570l.b.CodelessEvents, new C57570l.a() { // from class: gi3.a
                @Override // oi3.C57570l.a
                /* renamed from: a */
                public final void mo49002a(boolean z14) {
                    C30159f.m90004y(z14);
                }
            });
            appId = appId2;
            application.registerActivityLifecycleCallbacks(new a());
        }
    }

    /* renamed from: y */
    public static final void m90004y(boolean z14) {
        if (z14) {
            C6609e.m28704f();
        } else {
            C6609e.m28703e();
        }
    }

    /* renamed from: k */
    public final void m90005k() {
        ScheduledFuture<?> scheduledFuture;
        synchronized (currentFutureLock) {
            try {
                if (currentFuture != null && (scheduledFuture = currentFuture) != null) {
                    scheduledFuture.cancel(false);
                }
                currentFuture = null;
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: n */
    public final int m90006n() {
        C57583t c57583t = C57583t.f228915a;
        C57578p c57578pM180037f = C57583t.m180037f(C18749v.m49443m());
        return c57578pM180037f == null ? C30163j.m90027a() : c57578pM180037f.getSessionTimeoutInSeconds();
    }

    /* renamed from: r */
    public final void m90007r(Activity activity) {
        C6609e.m28707j(activity);
    }

    /* renamed from: s */
    public final void m90008s(Activity activity) {
        AtomicInteger atomicInteger = foregroundActivityCount;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
            Log.w(TAG, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
        }
        m90005k();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strM179951t = C57569k0.m179951t(activity);
        C6609e.m28708k(activity);
        singleThreadExecutor.execute(new Runnable() { // from class: gi3.c
            @Override // java.lang.Runnable
            public final void run() {
                C30159f.m89999t(jCurrentTimeMillis, strM179951t);
            }
        });
    }
}
