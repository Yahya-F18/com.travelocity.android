package androidx.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.view.AbstractC4126q;
import androidx.view.FragmentC4127q0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProcessLifecycleOwner.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002*+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006,"}, m122960d2 = {"Landroidx/lifecycle/n0;", "Landroidx/lifecycle/x;", "<init>", "()V", "", "e", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "i", "j", "Landroid/content/Context;", "context", "g", "(Landroid/content/Context;)V", "", "I", "startedCounter", "resumedCounter", "", "Z", "pauseSent", "stopSent", "Landroid/os/Handler;", "h", "Landroid/os/Handler;", "handler", "Landroidx/lifecycle/z;", "Landroidx/lifecycle/z;", "registry", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "delayedPauseRunnable", "Landroidx/lifecycle/q0$a;", "k", "Landroidx/lifecycle/q0$a;", "initializationListener", "Landroidx/lifecycle/q;", "getLifecycle", "()Landroidx/lifecycle/q;", "lifecycle", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "lifecycle-process_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.n0 */
/* loaded from: classes.dex */
public final class C4120n0 implements InterfaceC4149x {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: m */
    @NotNull
    public static final C4120n0 f22567m = new C4120n0();

    /* renamed from: d, reason: from kotlin metadata */
    public int startedCounter;

    /* renamed from: e, reason: from kotlin metadata */
    public int resumedCounter;

    /* renamed from: h, reason: from kotlin metadata */
    public Handler handler;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean pauseSent = true;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean stopSent = true;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C4153z registry = new C4153z(this);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Runnable delayedPauseRunnable = new Runnable() { // from class: androidx.lifecycle.m0
        @Override // java.lang.Runnable
        public final void run() {
            C4120n0.m18725h(this.f22565d);
        }
    };

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final FragmentC4127q0.a initializationListener = new d();

    /* compiled from: ProcessLifecycleOwner.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/lifecycle/n0$a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/app/Application$ActivityLifecycleCallbacks;", "callback", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Activity;Landroid/app/Application$ActivityLifecycleCallbacks;)V", "lifecycle-process_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.n0$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f22576a = new a();

        @JvmStatic
        /* renamed from: a */
        public static final void m18734a(@NotNull Activity activity, @NotNull Application.ActivityLifecycleCallbacks callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    /* compiled from: ProcessLifecycleOwner.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/lifecycle/n0$b;", "", "<init>", "()V", "Landroidx/lifecycle/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/lifecycle/x;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", "Landroidx/lifecycle/n0;", "newInstance", "Landroidx/lifecycle/n0;", "lifecycle-process_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.n0$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final InterfaceC4149x m18735a() {
            return C4120n0.f22567m;
        }

        @JvmStatic
        /* renamed from: b */
        public final void m18736b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C4120n0.f22567m.m18731g(context);
        }

        public Companion() {
        }
    }

    /* compiled from: ProcessLifecycleOwner.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m122960d2 = {"androidx/lifecycle/n0$c", "Landroidx/lifecycle/j;", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityPreCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityCreated", "onActivityPaused", "(Landroid/app/Activity;)V", "onActivityStopped", "lifecycle-process_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.n0$c */
    public static final class c extends C4102j {

        /* compiled from: ProcessLifecycleOwner.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"androidx/lifecycle/n0$c$a", "Landroidx/lifecycle/j;", "Landroid/app/Activity;", "activity", "", "onActivityPostStarted", "(Landroid/app/Activity;)V", "onActivityPostResumed", "lifecycle-process_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.lifecycle.n0$c$a */
        public static final class a extends C4102j {
            final /* synthetic */ C4120n0 this$0;

            public a(C4120n0 c4120n0) {
                this.this$0 = c4120n0;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.m18728d();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.m18729e();
            }
        }

        public c() {
        }

        @Override // androidx.view.C4102j, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // androidx.view.C4102j, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C4120n0.this.m18727c();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@NotNull Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            a.m18734a(activity, new a(C4120n0.this));
        }

        @Override // androidx.view.C4102j, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C4120n0.this.m18730f();
        }
    }

    /* renamed from: h */
    public static final void m18725h(C4120n0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m18732i();
        this$0.m18733j();
    }

    @JvmStatic
    @NotNull
    /* renamed from: k */
    public static final InterfaceC4149x m18726k() {
        return INSTANCE.m18735a();
    }

    /* renamed from: c */
    public final void m18727c() {
        int i14 = this.resumedCounter - 1;
        this.resumedCounter = i14;
        if (i14 == 0) {
            Handler handler = this.handler;
            Intrinsics.m123812g(handler);
            handler.postDelayed(this.delayedPauseRunnable, 700L);
        }
    }

    /* renamed from: d */
    public final void m18728d() {
        int i14 = this.resumedCounter + 1;
        this.resumedCounter = i14;
        if (i14 == 1) {
            if (this.pauseSent) {
                this.registry.m18803i(AbstractC4126q.a.ON_RESUME);
                this.pauseSent = false;
            } else {
                Handler handler = this.handler;
                Intrinsics.m123812g(handler);
                handler.removeCallbacks(this.delayedPauseRunnable);
            }
        }
    }

    /* renamed from: e */
    public final void m18729e() {
        int i14 = this.startedCounter + 1;
        this.startedCounter = i14;
        if (i14 == 1 && this.stopSent) {
            this.registry.m18803i(AbstractC4126q.a.ON_START);
            this.stopSent = false;
        }
    }

    /* renamed from: f */
    public final void m18730f() {
        this.startedCounter--;
        m18733j();
    }

    /* renamed from: g */
    public final void m18731g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.handler = new Handler();
        this.registry.m18803i(AbstractC4126q.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m123813h(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    @Override // androidx.view.InterfaceC4149x
    @NotNull
    public AbstractC4126q getLifecycle() {
        return this.registry;
    }

    /* renamed from: i */
    public final void m18732i() {
        if (this.resumedCounter == 0) {
            this.pauseSent = true;
            this.registry.m18803i(AbstractC4126q.a.ON_PAUSE);
        }
    }

    /* renamed from: j */
    public final void m18733j() {
        if (this.startedCounter == 0 && this.pauseSent) {
            this.registry.m18803i(AbstractC4126q.a.ON_STOP);
            this.stopSent = true;
        }
    }

    /* compiled from: ProcessLifecycleOwner.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, m122960d2 = {"androidx/lifecycle/n0$d", "Landroidx/lifecycle/q0$a;", "", "onCreate", "()V", "onStart", "onResume", "lifecycle-process_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.n0$d */
    public static final class d implements FragmentC4127q0.a {
        public d() {
        }

        @Override // androidx.view.FragmentC4127q0.a
        public void onResume() {
            C4120n0.this.m18728d();
        }

        @Override // androidx.view.FragmentC4127q0.a
        public void onStart() {
            C4120n0.this.m18729e();
        }

        @Override // androidx.view.FragmentC4127q0.a
        public void onCreate() {
        }
    }
}
