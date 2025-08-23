package androidx.metrics.performance;

import android.view.Choreographer;
import android.view.View;
import androidx.metrics.performance.C4600h;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p281h7.AbstractC31466g;
import p281h7.C31467h;
import p281h7.FrameData;

/* compiled from: JankStatsApi16Impl.kt */
@Metadata(m122959d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001$\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Landroidx/metrics/performance/d;", "Landroidx/metrics/performance/g;", "Landroidx/metrics/performance/c;", "jankStats", "Landroid/view/View;", "view", "<init>", "(Landroidx/metrics/performance/c;Landroid/view/View;)V", "", "e", "(Landroid/view/View;)J", "Ljava/lang/ref/WeakReference;", "d", "Ljava/lang/ref/WeakReference;", "()Ljava/lang/ref/WeakReference;", "decorViewRef", "Landroid/view/Choreographer;", "Landroid/view/Choreographer;", "getChoreographer", "()Landroid/view/Choreographer;", "choreographer", "Landroidx/metrics/performance/h$b;", PhoneLaunchActivity.TAG, "Landroidx/metrics/performance/h$b;", "()Landroidx/metrics/performance/h$b;", "metricsStateHolder", "", "Lh7/h;", "g", "Ljava/util/List;", "()Ljava/util/List;", "stateInfo", "Lh7/a;", "h", "Lh7/a;", "frameData", "androidx/metrics/performance/d$a", "i", "Landroidx/metrics/performance/d$a;", "onFrameListenerDelegate", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.metrics.performance.d */
/* loaded from: classes12.dex */
public class C4596d extends C4599g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<View> decorViewRef;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Choreographer choreographer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C4600h.b metricsStateHolder;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<C31467h> stateInfo;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final FrameData frameData;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final a onFrameListenerDelegate;

    /* compiled from: JankStatsApi16Impl.kt */
    @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"androidx/metrics/performance/d$a", "Lh7/g;", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.metrics.performance.d$a */
    public static final class a extends AbstractC31466g {

        /* renamed from: a */
        public final /* synthetic */ C4595c f25518a;

        /* renamed from: b */
        public final /* synthetic */ C4596d f25519b;

        public a(C4595c c4595c, C4596d c4596d) {
            this.f25518a = c4595c;
            this.f25519b = c4596d;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4596d(@NotNull C4595c jankStats, @NotNull View view) {
        super(jankStats);
        Intrinsics.checkNotNullParameter(jankStats, "jankStats");
        Intrinsics.checkNotNullParameter(view, "view");
        this.decorViewRef = new WeakReference<>(view);
        Choreographer choreographer = Choreographer.getInstance();
        Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance()");
        this.choreographer = choreographer;
        this.metricsStateHolder = C4600h.INSTANCE.m22013b(view);
        ArrayList arrayList = new ArrayList();
        this.stateInfo = arrayList;
        this.frameData = new FrameData(0L, 0L, false, arrayList);
        this.onFrameListenerDelegate = new a(jankStats, this);
    }

    @NotNull
    /* renamed from: d */
    public final WeakReference<View> m21989d() {
        return this.decorViewRef;
    }

    /* renamed from: e */
    public final long m21990e(View view) {
        return ViewTreeObserverOnPreDrawListenerC4594b.INSTANCE.m21982a(view);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final C4600h.b getMetricsStateHolder() {
        return this.metricsStateHolder;
    }

    @NotNull
    /* renamed from: g */
    public final List<C31467h> m21992g() {
        return this.stateInfo;
    }
}
