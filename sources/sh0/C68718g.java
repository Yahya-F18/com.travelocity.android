package sh0;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import androidx.metrics.performance.C4595c;
import bf0.InterfaceC6448a;
import cg0.InterfaceC8154c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import dh0.FrameMetricsData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;
import p281h7.FrameData;

/* compiled from: FrameStatesAggregator.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0002UVB1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0019\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b+\u0010&J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b,\u0010&J#\u00102\u001a\u00020-*\u00020-2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0003¢\u0006\u0004\b2\u00103R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R&\u0010C\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020?0>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u0010@\u001a\u0004\bA\u0010BR2\u0010G\u001a\u001a\u0012\u0004\u0012\u00020!\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0E0D0>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010@\u001a\u0004\bF\u0010BR$\u0010O\u001a\u0004\u0018\u00010H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001c\u0010R\u001a\b\u0018\u00010PR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010QR\u0014\u0010T\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010S¨\u0006W"}, m122960d2 = {"Lsh0/g;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/metrics/performance/c$b;", "", "Lsh0/e;", "frameStateListeners", "Lbf0/a;", "internalLogger", "Lsh0/h;", "jankStatsProvider", "Lcg0/c;", "buildSdkVersionProvider", "<init>", "(Ljava/util/List;Lbf0/a;Lsh0/h;Lcg0/c;)V", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "Lh7/a;", "volatileFrameData", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh7/a;)V", "Landroid/view/Window;", "window", "k", "(Landroid/view/Window;Landroid/app/Activity;)V", "l", "(Landroid/view/Window;)V", "", "isKnownWindow", "m", "(ZLandroid/view/Window;Landroid/app/Activity;)V", "i", "n", "Ldh0/a;", "Landroid/view/FrameMetrics;", "frameMetrics", "", "dropCountSinceLastInvocation", "o", "(Ldh0/a;Landroid/view/FrameMetrics;I)Ldh0/a;", "d", "Ljava/util/List;", "h", "()Ljava/util/List;", "e", "Lbf0/a;", PhoneLaunchActivity.TAG, "Lsh0/h;", "g", "Lcg0/c;", "Ljava/util/WeakHashMap;", "Landroidx/metrics/performance/c;", "Ljava/util/WeakHashMap;", "getActiveWindowsListener$dd_sdk_android_rum_release", "()Ljava/util/WeakHashMap;", "activeWindowsListener", "", "Ljava/lang/ref/WeakReference;", "getActiveActivities$dd_sdk_android_rum_release", "activeActivities", "Landroid/view/Display;", "j", "Landroid/view/Display;", "getDisplay$dd_sdk_android_rum_release", "()Landroid/view/Display;", "setDisplay$dd_sdk_android_rum_release", "(Landroid/view/Display;)V", LayoutGridElement.JSON_PROPERTY_DISPLAY, "Lsh0/g$b;", "Lsh0/g$b;", "frameMetricsListener", "Ldh0/a;", "frameMetricsData", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sh0.g */
/* loaded from: classes17.dex */
public final class C68718g implements Application.ActivityLifecycleCallbacks, C4595c.b {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC68716e> frameStateListeners;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68719h jankStatsProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC8154c buildSdkVersionProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final WeakHashMap<Window, C4595c> activeWindowsListener;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final WeakHashMap<Window, List<WeakReference<Activity>>> activeActivities;

    /* renamed from: j, reason: from kotlin metadata */
    public Display display;

    /* renamed from: k, reason: from kotlin metadata */
    public b frameMetricsListener;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final FrameMetricsData frameMetricsData;

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0087\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lsh0/g$b;", "Landroid/view/Window$OnFrameMetricsAvailableListener;", "<init>", "(Lsh0/g;)V", "Landroid/view/Window;", "window", "Landroid/view/FrameMetrics;", "frameMetrics", "", "dropCountSinceLastInvocation", "", "onFrameMetricsAvailable", "(Landroid/view/Window;Landroid/view/FrameMetrics;I)V", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$b */
    public final class b implements Window.OnFrameMetricsAvailableListener {
        public b() {
        }

        @Override // android.view.Window.OnFrameMetricsAvailableListener
        public void onFrameMetricsAvailable(@NotNull Window window, @NotNull FrameMetrics frameMetrics, int dropCountSinceLastInvocation) {
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(frameMetrics, "frameMetrics");
            int size = C68718g.this.m214801h().size();
            for (int i14 = 0; i14 < size; i14++) {
                InterfaceC68716e interfaceC68716e = C68718g.this.m214801h().get(i14);
                C68718g c68718g = C68718g.this;
                interfaceC68716e.mo214796e(c68718g.m214807o(c68718g.frameMetricsData, frameMetrics, dropCountSinceLastInvocation));
            }
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f275416d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Activity stopped but window was not tracked";
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: sh0.g$d */
    public static final class d extends Lambda implements Function1<WeakReference<Activity>, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Activity f275417d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Activity activity) {
            super(1);
            this.f275417d = activity;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull WeakReference<Activity> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(it.get() == null || Intrinsics.m123810e(it.get(), this.f275417d));
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Window f275418d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Window window) {
            super(0);
            this.f275418d = window;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Disabling jankStats for window " + this.f275418d;
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final f f275419d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Trying to disable JankStats instance which was already disabled before, this shouldn't happen.";
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final g f275420d = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Failed to disable JankStats tracking";
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final h f275421d = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Failed to disable JankStats tracking";
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final i f275422d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to attach JankStatsListener to window, decorView is null";
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$j */
    public static final class j extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final j f275423d = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to attach JankStatsListener to window, decorView is not hardware accelerated";
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$k */
    public static final class k extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final k f275424d = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to attach JankStatsListener to window";
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$l */
    public static final class l extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Window f275425d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Window window) {
            super(0);
            this.f275425d = window;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Resuming jankStats for window " + this.f275425d;
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$m */
    public static final class m extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Window f275426d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Window window) {
            super(0);
            this.f275426d = window;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Starting jankStats for window " + this.f275426d;
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$n */
    public static final class n extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final n f275427d = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to create JankStats";
        }
    }

    /* compiled from: FrameStatesAggregator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.g$o */
    public static final class o extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final o f275428d = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to detach JankStatsListener to window, most probably because it wasn't attached";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C68718g(@NotNull List<? extends InterfaceC68716e> frameStateListeners, @NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC68719h jankStatsProvider, @NotNull InterfaceC8154c buildSdkVersionProvider) {
        Intrinsics.checkNotNullParameter(frameStateListeners, "frameStateListeners");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(jankStatsProvider, "jankStatsProvider");
        Intrinsics.checkNotNullParameter(buildSdkVersionProvider, "buildSdkVersionProvider");
        this.frameStateListeners = frameStateListeners;
        this.internalLogger = internalLogger;
        this.jankStatsProvider = jankStatsProvider;
        this.buildSdkVersionProvider = buildSdkVersionProvider;
        this.activeWindowsListener = new WeakHashMap<>();
        this.activeActivities = new WeakHashMap<>();
        this.frameMetricsData = new FrameMetricsData(0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, false, 0L, 0L, 0L, 0L, MapConstants.DEFAULT_COORDINATE, Settings.DEFAULT_INITIAL_WINDOW_SIZE, null);
    }

    /* renamed from: j */
    public static final void m214800j(View view, C68718g this$0, Window window, Handler handler) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(window, "$window");
        Intrinsics.checkNotNullParameter(handler, "$handler");
        if (!view.isHardwareAccelerated()) {
            InterfaceC6448a.b.m28025a(this$0.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, j.f275423d, null, false, null, 56, null);
            return;
        }
        b bVar = this$0.frameMetricsListener;
        if (bVar != null) {
            try {
                window.addOnFrameMetricsAvailableListener(bVar, handler);
            } catch (IllegalStateException e14) {
                InterfaceC6448a.b.m28025a(this$0.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, k.f275424d, e14, false, null, 48, null);
            }
        }
    }

    @Override // androidx.metrics.performance.C4595c.b
    /* renamed from: c */
    public void mo21988c(@NotNull FrameData volatileFrameData) {
        Intrinsics.checkNotNullParameter(volatileFrameData, "volatileFrameData");
        int size = this.frameStateListeners.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.frameStateListeners.get(i14).mo21988c(volatileFrameData);
        }
    }

    @NotNull
    /* renamed from: h */
    public final List<InterfaceC68716e> m214801h() {
        return this.frameStateListeners;
    }

    /* renamed from: i */
    public final void m214802i(final Window window) {
        if (this.frameMetricsListener == null) {
            this.frameMetricsListener = new b();
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        final View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, i.f275422d, null, false, null, 56, null);
        } else {
            viewPeekDecorView.post(new Runnable() { // from class: sh0.f
                @Override // java.lang.Runnable
                public final void run() {
                    C68718g.m214800j(viewPeekDecorView, this, window, handler);
                }
            });
        }
    }

    /* renamed from: k */
    public final void m214803k(Window window, Activity activity) {
        Object next;
        List<WeakReference<Activity>> arrayList = this.activeActivities.get(window);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<T> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((WeakReference) next).get(), activity)) {
                    break;
                }
            }
        }
        if (next != null) {
            return;
        }
        arrayList.add(new WeakReference<>(activity));
        this.activeActivities.put(window, arrayList);
    }

    /* renamed from: l */
    public final void m214804l(Window window) {
        C4595c c4595c = this.activeWindowsListener.get(window);
        if (c4595c != null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.DEBUG, InterfaceC6448a.d.MAINTAINER, new l(window), null, false, null, 56, null);
            c4595c.m21986d(true);
            return;
        }
        InterfaceC6448a interfaceC6448a = this.internalLogger;
        InterfaceC6448a.c cVar = InterfaceC6448a.c.DEBUG;
        InterfaceC6448a.d dVar = InterfaceC6448a.d.MAINTAINER;
        InterfaceC6448a.b.m28025a(interfaceC6448a, cVar, dVar, new m(window), null, false, null, 56, null);
        C4595c c4595cMo214809a = this.jankStatsProvider.mo214809a(window, this, this.internalLogger);
        if (c4595cMo214809a == null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, dVar, n.f275427d, null, false, null, 56, null);
        } else {
            this.activeWindowsListener.put(window, c4595cMo214809a);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: m */
    public final void m214805m(boolean isKnownWindow, Window window, Activity activity) {
        if (this.buildSdkVersionProvider.getVersion() >= 31 && !isKnownWindow) {
            m214802i(window);
        } else if (this.display == null && this.buildSdkVersionProvider.getVersion() == 30) {
            Object systemService = activity.getSystemService(LayoutGridElement.JSON_PROPERTY_DISPLAY);
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            this.display = ((DisplayManager) systemService).getDisplay(0);
        }
    }

    /* renamed from: n */
    public final void m214806n(Window window) {
        try {
            window.removeOnFrameMetricsAvailableListener(this.frameMetricsListener);
        } catch (IllegalArgumentException e14) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, o.f275428d, e14, false, null, 48, null);
        }
    }

    /* renamed from: o */
    public final FrameMetricsData m214807o(FrameMetricsData frameMetricsData, FrameMetrics frameMetrics, int i14) {
        frameMetricsData.m64049f(this.display != null ? r0.getRefreshRate() : 60.0d);
        if (this.buildSdkVersionProvider.getVersion() >= 24) {
            frameMetricsData.m64051h(i14);
            frameMetricsData.m64060q(frameMetrics.getMetric(0));
            frameMetricsData.m64054k(frameMetrics.getMetric(1));
            frameMetricsData.m64046c(frameMetrics.getMetric(2));
            frameMetricsData.m64056m(frameMetrics.getMetric(3));
            frameMetricsData.m64050g(frameMetrics.getMetric(4));
            frameMetricsData.m64058o(frameMetrics.getMetric(5));
            frameMetricsData.m64047d(frameMetrics.getMetric(6));
            frameMetricsData.m64057n(frameMetrics.getMetric(7));
            frameMetricsData.m64059p(frameMetrics.getMetric(8));
            frameMetricsData.m64052i(frameMetrics.getMetric(9) == 1);
        }
        if (this.buildSdkVersionProvider.getVersion() >= 26) {
            frameMetricsData.m64055l(frameMetrics.getMetric(10));
            frameMetricsData.m64061r(frameMetrics.getMetric(11));
        }
        if (this.buildSdkVersionProvider.getVersion() >= 31) {
            frameMetricsData.m64053j(frameMetrics.getMetric(12));
            frameMetricsData.m64048e(frameMetrics.getMetric(13));
        }
        return frameMetricsData;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @SuppressLint({"NewApi"})
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        List<WeakReference<Activity>> list = this.activeActivities.get(activity.getWindow());
        if (list == null || list.isEmpty()) {
            this.activeWindowsListener.remove(activity.getWindow());
            this.activeActivities.remove(activity.getWindow());
            if (this.buildSdkVersionProvider.getVersion() >= 31) {
                Window window = activity.getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "activity.window");
                m214806n(window);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "window");
        m214803k(window, activity);
        boolean zContainsKey = this.activeWindowsListener.containsKey(window);
        m214804l(window);
        m214805m(zContainsKey, window, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (!this.activeActivities.containsKey(window)) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, c.f275416d, null, false, null, 56, null);
        }
        List<WeakReference<Activity>> arrayList = this.activeActivities.get(window);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        C41068k.m123551L(arrayList, new d(activity));
        this.activeActivities.put(window, arrayList);
        if (arrayList.isEmpty()) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.DEBUG, InterfaceC6448a.d.MAINTAINER, new e(window), null, false, null, 56, null);
            try {
                C4595c c4595c = this.activeWindowsListener.get(window);
                if (c4595c != null) {
                    if (c4595c.getIsTrackingEnabled()) {
                        c4595c.m21986d(false);
                    } else {
                        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.TELEMETRY, f.f275419d, null, false, null, 56, null);
                    }
                }
            } catch (IllegalArgumentException e14) {
                InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.TELEMETRY, g.f275420d, e14, false, null, 48, null);
            } catch (NullPointerException e15) {
                InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.TELEMETRY, h.f275421d, e15, false, null, 48, null);
            }
        }
    }

    public /* synthetic */ C68718g(List list, InterfaceC6448a interfaceC6448a, InterfaceC68719h interfaceC68719h, InterfaceC8154c interfaceC8154c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, interfaceC6448a, (i14 & 4) != 0 ? InterfaceC68719h.INSTANCE.m214810a() : interfaceC68719h, (i14 & 8) != 0 ? InterfaceC8154c.INSTANCE.m33467a() : interfaceC8154c);
    }
}
