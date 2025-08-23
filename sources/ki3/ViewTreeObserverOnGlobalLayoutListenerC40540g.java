package ki3;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import ci3.C8254d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gi3.C30160g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import ki3.ViewOnClickListenerC40543j;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: ViewObserver.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lki3/g;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "onGlobalLayout", "()V", "g", "h", "e", "Ljava/lang/ref/WeakReference;", "d", "Ljava/lang/ref/WeakReference;", "activityWeakReference", "Landroid/os/Handler;", "Landroid/os/Handler;", "uiThreadHandler", "Ljava/util/concurrent/atomic/AtomicBoolean;", PhoneLaunchActivity.TAG, "Ljava/util/concurrent/atomic/AtomicBoolean;", "isTracking", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ki3.g */
/* loaded from: classes7.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC40540g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    @NotNull
    public static final Map<Integer, ViewTreeObserverOnGlobalLayoutListenerC40540g> f157812h = new HashMap();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<Activity> activityWeakReference;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Handler uiThreadHandler;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isTracking;

    /* compiled from: ViewObserver.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lki3/g$a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Activity;)V", "b", "", "MAX_TEXT_LENGTH", "I", "", "Lki3/g;", "observers", "Ljava/util/Map;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ki3.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m121782a(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapM121775b = ViewTreeObserverOnGlobalLayoutListenerC40540g.m121775b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object viewTreeObserverOnGlobalLayoutListenerC40540g = mapM121775b.get(numValueOf);
            if (viewTreeObserverOnGlobalLayoutListenerC40540g == null) {
                viewTreeObserverOnGlobalLayoutListenerC40540g = new ViewTreeObserverOnGlobalLayoutListenerC40540g(activity, null);
                mapM121775b.put(numValueOf, viewTreeObserverOnGlobalLayoutListenerC40540g);
            }
            ViewTreeObserverOnGlobalLayoutListenerC40540g.m121776c((ViewTreeObserverOnGlobalLayoutListenerC40540g) viewTreeObserverOnGlobalLayoutListenerC40540g);
        }

        @JvmStatic
        /* renamed from: b */
        public final void m121783b(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ViewTreeObserverOnGlobalLayoutListenerC40540g viewTreeObserverOnGlobalLayoutListenerC40540g = (ViewTreeObserverOnGlobalLayoutListenerC40540g) ViewTreeObserverOnGlobalLayoutListenerC40540g.m121775b().remove(Integer.valueOf(activity.hashCode()));
            if (viewTreeObserverOnGlobalLayoutListenerC40540g == null) {
                return;
            }
            ViewTreeObserverOnGlobalLayoutListenerC40540g.m121777d(viewTreeObserverOnGlobalLayoutListenerC40540g);
        }

        public Companion() {
        }
    }

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC40540g(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    /* renamed from: b */
    public static final /* synthetic */ Map m121775b() {
        if (C72602a.m228783d(ViewTreeObserverOnGlobalLayoutListenerC40540g.class)) {
            return null;
        }
        try {
            return f157812h;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, ViewTreeObserverOnGlobalLayoutListenerC40540g.class);
            return null;
        }
    }

    /* renamed from: c */
    public static final /* synthetic */ void m121776c(ViewTreeObserverOnGlobalLayoutListenerC40540g viewTreeObserverOnGlobalLayoutListenerC40540g) {
        if (C72602a.m228783d(ViewTreeObserverOnGlobalLayoutListenerC40540g.class)) {
            return;
        }
        try {
            viewTreeObserverOnGlobalLayoutListenerC40540g.m121780g();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, ViewTreeObserverOnGlobalLayoutListenerC40540g.class);
        }
    }

    /* renamed from: d */
    public static final /* synthetic */ void m121777d(ViewTreeObserverOnGlobalLayoutListenerC40540g viewTreeObserverOnGlobalLayoutListenerC40540g) {
        if (C72602a.m228783d(ViewTreeObserverOnGlobalLayoutListenerC40540g.class)) {
            return;
        }
        try {
            viewTreeObserverOnGlobalLayoutListenerC40540g.m121781h();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, ViewTreeObserverOnGlobalLayoutListenerC40540g.class);
        }
    }

    /* renamed from: f */
    public static final void m121778f(ViewTreeObserverOnGlobalLayoutListenerC40540g this$0) {
        if (C72602a.m228783d(ViewTreeObserverOnGlobalLayoutListenerC40540g.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            try {
                C30160g c30160g = C30160g.f112670a;
                View viewM90013e = C30160g.m90013e(this$0.activityWeakReference.get());
                Activity activity = this$0.activityWeakReference.get();
                if (viewM90013e != null && activity != null) {
                    for (View view : C40536c.m121761a(viewM90013e)) {
                        if (!C8254d.m33738g(view)) {
                            String strM121763d = C40536c.m121763d(view);
                            if (strM121763d.length() > 0 && strM121763d.length() <= 300) {
                                ViewOnClickListenerC40543j.Companion companion = ViewOnClickListenerC40543j.INSTANCE;
                                String localClassName = activity.getLocalClassName();
                                Intrinsics.checkNotNullExpressionValue(localClassName, "activity.localClassName");
                                companion.m121793d(view, viewM90013e, localClassName);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, ViewTreeObserverOnGlobalLayoutListenerC40540g.class);
        }
    }

    /* renamed from: e */
    public final void m121779e() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Runnable runnable = new Runnable() { // from class: ki3.f
                @Override // java.lang.Runnable
                public final void run() {
                    ViewTreeObserverOnGlobalLayoutListenerC40540g.m121778f(this.f157810d);
                }
            };
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.uiThreadHandler.post(runnable);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: g */
    public final void m121780g() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (this.isTracking.getAndSet(true)) {
                return;
            }
            C30160g c30160g = C30160g.f112670a;
            View viewM90013e = C30160g.m90013e(this.activityWeakReference.get());
            if (viewM90013e == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = viewM90013e.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                m121779e();
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: h */
    public final void m121781h() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (this.isTracking.getAndSet(false)) {
                C30160g c30160g = C30160g.f112670a;
                View viewM90013e = C30160g.m90013e(this.activityWeakReference.get());
                if (viewM90013e == null) {
                    return;
                }
                ViewTreeObserver viewTreeObserver = viewM90013e.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            m121779e();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC40540g(Activity activity) {
        this.activityWeakReference = new WeakReference<>(activity);
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        this.isTracking = new AtomicBoolean(false);
    }
}
