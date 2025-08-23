package qh0;

import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import bh0.C6540m;
import cg0.InterfaceC8154c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import gg0.C29924b;
import ih0.InterfaceC34612f;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import rh0.C65436a;
import rh0.C65440e;
import xh0.InterfaceC82979i;
import zg0.InterfaceC87227f;

/* compiled from: OreoFragmentLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0018BQ\u0012 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010!\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0005H\u0017¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0005H\u0017¢\u0006\u0004\b%\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010)R.\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010*R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0016\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u00103R\u001b\u00107\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u00105\u001a\u0004\b0\u00106R\u0014\u0010:\u001a\u0002088BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u00109¨\u0006<"}, m122960d2 = {"Lqh0/i;", "Lqh0/c;", "Landroid/app/Activity;", "Landroid/app/FragmentManager$FragmentLifecycleCallbacks;", "Lkotlin/Function1;", "Landroid/app/Fragment;", "", "", "", "argumentsProvider", "Lxh0/i;", "componentPredicate", "Lbh0/m;", "rumFeature", "Lzg0/f;", "rumMonitor", "Lcg0/c;", "buildSdkVersionProvider", "<init>", "(Lkotlin/jvm/functions/Function1;Lxh0/i;Lbh0/m;Lzg0/f;Lcg0/c;)V", "activity", "Lbf0/b;", "sdkCore", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Activity;Lbf0/b;)V", "b", "(Landroid/app/Activity;)V", "Landroid/app/FragmentManager;", "fm", PhoneLaunchActivity.TAG, "Landroid/os/Bundle;", "savedInstanceState", "onFragmentActivityCreated", "(Landroid/app/FragmentManager;Landroid/app/Fragment;Landroid/os/Bundle;)V", "onFragmentResumed", "(Landroid/app/FragmentManager;Landroid/app/Fragment;)V", "onFragmentStopped", "fragment", "", "g", "(Landroid/app/Fragment;)Z", "Lkotlin/jvm/functions/Function1;", "Lxh0/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbh0/m;", "d", "Lzg0/f;", "e", "Lcg0/c;", "Ldf0/e;", "Ldf0/e;", "Ljava/util/concurrent/ScheduledExecutorService;", "Lkotlin/Lazy;", "()Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Lbf0/a;", "()Lbf0/a;", "internalLogger", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qh0.i */
/* loaded from: classes17.dex */
public final class FragmentManagerFragmentLifecycleCallbacksC62362i extends FragmentManager.FragmentLifecycleCallbacks implements InterfaceC62356c<Activity> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Fragment, Map<String, Object>> argumentsProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82979i<Fragment> componentPredicate;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C6540m rumFeature;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC87227f rumMonitor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8154c buildSdkVersionProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC21725e sdkCore;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy executor;

    /* compiled from: OreoFragmentLifecycleCallbacks.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "g", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: qh0.i$b */
    public static final class b extends Lambda implements Function0<ScheduledExecutorService> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            InterfaceC21725e interfaceC21725e = FragmentManagerFragmentLifecycleCallbacksC62362i.this.sdkCore;
            if (interfaceC21725e == null) {
                Intrinsics.m123828w("sdkCore");
                interfaceC21725e = null;
            }
            return interfaceC21725e.mo63814m("rum-fragment-lifecycle");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentManagerFragmentLifecycleCallbacksC62362i(@NotNull Function1<? super Fragment, ? extends Map<String, ? extends Object>> argumentsProvider, @NotNull InterfaceC82979i<Fragment> componentPredicate, @NotNull C6540m rumFeature, @NotNull InterfaceC87227f rumMonitor, @NotNull InterfaceC8154c buildSdkVersionProvider) {
        Intrinsics.checkNotNullParameter(argumentsProvider, "argumentsProvider");
        Intrinsics.checkNotNullParameter(componentPredicate, "componentPredicate");
        Intrinsics.checkNotNullParameter(rumFeature, "rumFeature");
        Intrinsics.checkNotNullParameter(rumMonitor, "rumMonitor");
        Intrinsics.checkNotNullParameter(buildSdkVersionProvider, "buildSdkVersionProvider");
        this.argumentsProvider = argumentsProvider;
        this.componentPredicate = componentPredicate;
        this.rumFeature = rumFeature;
        this.rumMonitor = rumMonitor;
        this.buildSdkVersionProvider = buildSdkVersionProvider;
        this.executor = LazyKt__LazyJVMKt.m122956b(new b());
    }

    /* renamed from: e */
    private final ScheduledExecutorService m194397e() {
        return (ScheduledExecutorService) this.executor.getValue();
    }

    /* renamed from: f */
    private final InterfaceC6448a m194398f() {
        InterfaceC21725e interfaceC21725e = this.sdkCore;
        if (interfaceC21725e == null) {
            return InterfaceC6448a.INSTANCE.m28024a();
        }
        if (interfaceC21725e == null) {
            Intrinsics.m123828w("sdkCore");
            interfaceC21725e = null;
        }
        return interfaceC21725e.getInternalLogger();
    }

    /* renamed from: h */
    public static final void m194399h(FragmentManagerFragmentLifecycleCallbacksC62362i this$0, Fragment f14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(f14, "$f");
        InterfaceC82979i<Fragment> interfaceC82979i = this$0.componentPredicate;
        InterfaceC6448a interfaceC6448aM194398f = this$0.m194398f();
        if (interfaceC82979i.accept(f14)) {
            try {
                InterfaceC87227f.a.m274036a(this$0.rumMonitor, f14, null, 2, null);
            } catch (Exception e14) {
                InterfaceC6448a.b.m28026b(interfaceC6448aM194398f, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), C65436a.f262267d, e14, false, null, 48, null);
            }
        }
    }

    @Override // qh0.InterfaceC62356c
    /* renamed from: a */
    public void mo194379a(@NotNull Activity activity, @NotNull InterfaceC6449b sdkCore) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        this.sdkCore = (InterfaceC21725e) sdkCore;
        if (this.buildSdkVersionProvider.getVersion() >= 26) {
            activity.getFragmentManager().registerFragmentLifecycleCallbacks(this, true);
        }
    }

    @Override // qh0.InterfaceC62356c
    /* renamed from: b */
    public void mo194380b(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.buildSdkVersionProvider.getVersion() >= 26) {
            activity.getFragmentManager().unregisterFragmentLifecycleCallbacks(this);
        }
    }

    /* renamed from: g */
    public final boolean m194400g(Fragment fragment) {
        return Intrinsics.m123810e(fragment.getClass().getName(), "androidx.lifecycle.ReportFragment");
    }

    @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
    @Deprecated
    public void onFragmentActivityCreated(@NotNull FragmentManager fm4, @NotNull Fragment f14, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        super.onFragmentActivityCreated(fm4, f14, savedInstanceState);
        if (m194400g(f14)) {
            return;
        }
        Context context = f14.getContext();
        if (!(f14 instanceof DialogFragment) || context == null || this.sdkCore == null) {
            return;
        }
        Dialog dialog = ((DialogFragment) f14).getDialog();
        InterfaceC21725e interfaceC21725e = null;
        Window window = dialog != null ? dialog.getWindow() : null;
        InterfaceC34612f gesturesTracker = this.rumFeature.getActionTrackingStrategy().getGesturesTracker();
        InterfaceC21725e interfaceC21725e2 = this.sdkCore;
        if (interfaceC21725e2 == null) {
            Intrinsics.m123828w("sdkCore");
        } else {
            interfaceC21725e = interfaceC21725e2;
        }
        gesturesTracker.mo103106a(window, context, interfaceC21725e);
    }

    @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
    @Deprecated
    public void onFragmentResumed(@NotNull FragmentManager fm4, @NotNull Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        super.onFragmentResumed(fm4, f14);
        if (m194400g(f14)) {
            return;
        }
        InterfaceC82979i<Fragment> interfaceC82979i = this.componentPredicate;
        InterfaceC6448a interfaceC6448aM194398f = m194398f();
        if (interfaceC82979i.accept(f14)) {
            try {
                String viewName = this.componentPredicate.getViewName(f14);
                if (viewName == null || StringsKt.m130339n0(viewName)) {
                    viewName = C65440e.m204709b(f14);
                }
                this.rumMonitor.mo171572w(f14, viewName, (Map) this.argumentsProvider.invoke(f14));
            } catch (Exception e14) {
                InterfaceC6448a.b.m28026b(interfaceC6448aM194398f, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), C65436a.f262267d, e14, false, null, 48, null);
            }
        }
    }

    @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
    @Deprecated
    public void onFragmentStopped(@NotNull FragmentManager fm4, @NotNull final Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        super.onFragmentStopped(fm4, f14);
        if (m194400g(f14)) {
            return;
        }
        ScheduledExecutorService scheduledExecutorServiceM194397e = m194397e();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        InterfaceC21725e interfaceC21725e = this.sdkCore;
        if (interfaceC21725e == null) {
            Intrinsics.m123828w("sdkCore");
            interfaceC21725e = null;
        }
        C29924b.m89289b(scheduledExecutorServiceM194397e, "Delayed view stop", 200L, timeUnit, interfaceC21725e.getInternalLogger(), new Runnable() { // from class: qh0.h
            @Override // java.lang.Runnable
            public final void run() {
                FragmentManagerFragmentLifecycleCallbacksC62362i.m194399h(this.f248507d, f14);
            }
        });
    }
}
