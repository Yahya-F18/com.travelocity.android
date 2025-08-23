package qh0;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import bh0.C6540m;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import gg0.C29924b;
import ih0.InterfaceC34612f;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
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

/* compiled from: AndroidXFragmentLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001BBG\u0012 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010!\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0005H\u0017¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0005H\u0017¢\u0006\u0004\b%\u0010$J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010*R4\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00100R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00101R\"\u0010\u0014\u001a\u0002028\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b\u001c\u00105\"\u0004\b.\u00106R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006C"}, m122960d2 = {"Lqh0/b;", "Lqh0/c;", "Landroidx/fragment/app/FragmentActivity;", "Landroidx/fragment/app/FragmentManager$l;", "Lkotlin/Function1;", "Landroidx/fragment/app/Fragment;", "", "", "", "argumentsProvider", "Lxh0/i;", "componentPredicate", "Lbh0/m;", "rumFeature", "Lzg0/f;", "rumMonitor", "<init>", "(Lkotlin/jvm/functions/Function1;Lxh0/i;Lbh0/m;Lzg0/f;)V", "activity", "Lbf0/b;", "sdkCore", "", "h", "(Landroidx/fragment/app/FragmentActivity;Lbf0/b;)V", "l", "(Landroidx/fragment/app/FragmentActivity;)V", "Landroidx/fragment/app/FragmentManager;", "fm", PhoneLaunchActivity.TAG, "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "Landroid/os/Bundle;", "savedInstanceState", "onFragmentViewCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "onFragmentResumed", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "onFragmentStopped", "fragment", "i", "(Landroidx/fragment/app/Fragment;)Ljava/lang/Object;", "k", "(Landroidx/fragment/app/Fragment;)V", "Lkotlin/jvm/functions/Function1;", "getArgumentsProvider$dd_sdk_android_rum_release", "()Lkotlin/jvm/functions/Function1;", "j", "Lxh0/i;", "Lbh0/m;", "Lzg0/f;", "Ldf0/e;", "m", "Ldf0/e;", "()Ldf0/e;", "(Ldf0/e;)V", "Ljava/util/concurrent/ScheduledExecutorService;", "n", "Lkotlin/Lazy;", "d", "()Ljava/util/concurrent/ScheduledExecutorService;", "executor", "Lbf0/a;", "e", "()Lbf0/a;", "internalLogger", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qh0.b */
/* loaded from: classes17.dex */
public class C62355b extends FragmentManager.AbstractC3984l implements InterfaceC62356c<FragmentActivity> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function1<Fragment, Map<String, Object>> argumentsProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82979i<Fragment> componentPredicate;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C6540m rumFeature;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC87227f rumMonitor;

    /* renamed from: m, reason: from kotlin metadata */
    public InterfaceC21725e sdkCore;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy executor;

    /* compiled from: AndroidXFragmentLifecycleCallbacks.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ljava/util/concurrent/ScheduledExecutorService;", "g", "()Ljava/util/concurrent/ScheduledExecutorService;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: qh0.b$b */
    public static final class b extends Lambda implements Function0<ScheduledExecutorService> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final ScheduledExecutorService invoke() {
            return C62355b.this.m194383f().mo63814m("rum-fragmentx-lifecycle");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C62355b(@NotNull Function1<? super Fragment, ? extends Map<String, ? extends Object>> argumentsProvider, @NotNull InterfaceC82979i<Fragment> componentPredicate, @NotNull C6540m rumFeature, @NotNull InterfaceC87227f rumMonitor) {
        Intrinsics.checkNotNullParameter(argumentsProvider, "argumentsProvider");
        Intrinsics.checkNotNullParameter(componentPredicate, "componentPredicate");
        Intrinsics.checkNotNullParameter(rumFeature, "rumFeature");
        Intrinsics.checkNotNullParameter(rumMonitor, "rumMonitor");
        this.argumentsProvider = argumentsProvider;
        this.componentPredicate = componentPredicate;
        this.rumFeature = rumFeature;
        this.rumMonitor = rumMonitor;
        this.executor = LazyKt__LazyJVMKt.m122956b(new b());
    }

    /* renamed from: g */
    public static final void m194378g(C62355b this$0, Fragment f14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(f14, "$f");
        InterfaceC82979i<Fragment> interfaceC82979i = this$0.componentPredicate;
        InterfaceC6448a interfaceC6448aM194382e = this$0.m194382e();
        if (interfaceC82979i.accept(f14)) {
            try {
                InterfaceC87227f.a.m274036a(this$0.rumMonitor, this$0.m194385i(f14), null, 2, null);
            } catch (Exception e14) {
                InterfaceC6448a.b.m28026b(interfaceC6448aM194382e, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), C65436a.f262267d, e14, false, null, 48, null);
            }
        }
    }

    /* renamed from: d */
    public final ScheduledExecutorService m194381d() {
        return (ScheduledExecutorService) this.executor.getValue();
    }

    /* renamed from: e */
    public final InterfaceC6448a m194382e() {
        return this.sdkCore != null ? m194383f().getInternalLogger() : InterfaceC6448a.INSTANCE.m28024a();
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC21725e m194383f() {
        InterfaceC21725e interfaceC21725e = this.sdkCore;
        if (interfaceC21725e != null) {
            return interfaceC21725e;
        }
        Intrinsics.m123828w("sdkCore");
        return null;
    }

    @Override // qh0.InterfaceC62356c
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo194379a(@NotNull FragmentActivity activity, @NotNull InterfaceC6449b sdkCore) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        m194386j((InterfaceC21725e) sdkCore);
        activity.getSupportFragmentManager().m18183q1(this, true);
    }

    @NotNull
    /* renamed from: i */
    public Object m194385i(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment;
    }

    /* renamed from: j */
    public final void m194386j(@NotNull InterfaceC21725e interfaceC21725e) {
        Intrinsics.checkNotNullParameter(interfaceC21725e, "<set-?>");
        this.sdkCore = interfaceC21725e;
    }

    /* renamed from: k */
    public final void m194387k(Fragment f14) {
        Context context = f14.getContext();
        if (context == null || !(f14 instanceof DialogInterfaceOnCancelListenerC4017l) || this.sdkCore == null) {
            return;
        }
        InterfaceC34612f gesturesTracker = this.rumFeature.getActionTrackingStrategy().getGesturesTracker();
        Dialog dialog = ((DialogInterfaceOnCancelListenerC4017l) f14).getDialog();
        gesturesTracker.mo103106a(dialog != null ? dialog.getWindow() : null, context, m194383f());
    }

    @Override // qh0.InterfaceC62356c
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo194380b(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getSupportFragmentManager().m18123O1(this);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentResumed(@NotNull FragmentManager fm4, @NotNull Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        super.onFragmentResumed(fm4, f14);
        InterfaceC82979i<Fragment> interfaceC82979i = this.componentPredicate;
        InterfaceC6448a interfaceC6448aM194382e = m194382e();
        if (interfaceC82979i.accept(f14)) {
            try {
                Object objM194385i = m194385i(f14);
                String viewName = this.componentPredicate.getViewName(f14);
                if (viewName == null || StringsKt.m130339n0(viewName)) {
                    viewName = C65440e.m204709b(f14);
                }
                this.rumMonitor.mo171572w(objM194385i, viewName, (Map) this.argumentsProvider.invoke(f14));
            } catch (Exception e14) {
                InterfaceC6448a.b.m28026b(interfaceC6448aM194382e, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), C65436a.f262267d, e14, false, null, 48, null);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentStopped(@NotNull FragmentManager fm4, @NotNull final Fragment f14) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        super.onFragmentStopped(fm4, f14);
        C29924b.m89289b(m194381d(), "Delayed view stop", 200L, TimeUnit.MILLISECONDS, m194383f().getInternalLogger(), new Runnable() { // from class: qh0.a
            @Override // java.lang.Runnable
            public final void run() {
                C62355b.m194378g(this.f248497d, f14);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public void onFragmentViewCreated(@NotNull FragmentManager fm4, @NotNull Fragment f14, @NotNull View v14, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(fm4, "fm");
        Intrinsics.checkNotNullParameter(f14, "f");
        Intrinsics.checkNotNullParameter(v14, "v");
        super.onFragmentViewCreated(fm4, f14, v14, savedInstanceState);
        m194387k(f14);
    }
}
