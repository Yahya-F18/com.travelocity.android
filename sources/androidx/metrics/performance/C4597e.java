package androidx.metrics.performance;

import android.os.Handler;
import android.os.HandlerThread;
import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import androidx.metrics.performance.C4597e;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p281h7.C31463d;
import p281h7.FrameData;

/* compiled from: JankStatsApi24Impl.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0011\u0018\u0000 -2\u00020\u0001:\u00013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001d\u001a\u00020\u0018*\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u001f*\u00020\u0006H\u0003¢\u0006\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\"\u0010(\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010+\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\"\u0010.\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u0014\u00100\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010/R\u0014\u00102\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101¨\u00064"}, m122960d2 = {"Landroidx/metrics/performance/e;", "Lh7/d;", "Landroidx/metrics/performance/c;", "jankStats", "Landroid/view/View;", "view", "Landroid/view/Window;", "window", "<init>", "(Landroidx/metrics/performance/c;Landroid/view/View;Landroid/view/Window;)V", "", "startTime", "expectedDuration", "Landroid/view/FrameMetrics;", "frameMetrics", "Lh7/b;", "k", "(JJLandroid/view/FrameMetrics;)Lh7/b;", "l", "(Landroid/view/FrameMetrics;)J", "metrics", "j", "", "enable", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)V", "Landroid/view/Window$OnFrameMetricsAvailableListener;", "delegate", "o", "(Landroid/view/Window;Landroid/view/Window$OnFrameMetricsAvailableListener;)V", "Landroidx/metrics/performance/a;", "m", "(Landroid/view/Window;)Landroidx/metrics/performance/a;", "Landroid/view/Window;", "J", "getPrevStart", "()J", "setPrevStart", "(J)V", "prevStart", "getListenerAddedTime", "setListenerAddedTime", "listenerAddedTime", "n", "p", "prevEnd", "Lh7/b;", "frameData", "Landroid/view/Window$OnFrameMetricsAvailableListener;", "frameMetricsAvailableListenerDelegate", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.metrics.performance.e */
/* loaded from: classes12.dex */
public class C4597e extends C31463d {

    /* renamed from: q */
    public static Handler f25521q;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Window window;

    /* renamed from: k, reason: from kotlin metadata */
    public long prevStart;

    /* renamed from: l, reason: from kotlin metadata */
    public long listenerAddedTime;

    /* renamed from: m, reason: from kotlin metadata */
    public long prevEnd;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final FrameData frameData;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Window.OnFrameMetricsAvailableListener frameMetricsAvailableListenerDelegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4597e(@NotNull final C4595c jankStats, @NotNull View view, @NotNull Window window) {
        super(jankStats, view);
        Intrinsics.checkNotNullParameter(jankStats, "jankStats");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(window, "window");
        this.window = window;
        this.frameData = new FrameData(0L, 0L, 0L, false, m21992g());
        this.frameMetricsAvailableListenerDelegate = new Window.OnFrameMetricsAvailableListener() { // from class: h7.e
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i14) {
                C4597e.m21994i(this.f117985a, jankStats, window2, frameMetrics, i14);
            }
        };
    }

    /* renamed from: i */
    public static final void m21994i(C4597e this$0, C4595c jankStats, Window window, FrameMetrics frameMetrics, int i14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(jankStats, "$jankStats");
        Intrinsics.checkNotNullExpressionValue(frameMetrics, "frameMetrics");
        long jMax = Math.max(this$0.mo21998l(frameMetrics), this$0.prevEnd);
        if (jMax < this$0.listenerAddedTime || jMax == this$0.prevStart) {
            return;
        }
        jankStats.m21985c(this$0.mo21997k(jMax, (long) (this$0.mo21996j(frameMetrics) * jankStats.getJankHeuristicMultiplier()), frameMetrics));
        this$0.prevStart = jMax;
    }

    @Override // androidx.metrics.performance.C4599g
    /* renamed from: c */
    public void mo21995c(boolean enable) {
        synchronized (this.window) {
            try {
                if (!enable) {
                    m22001o(this.window, this.frameMetricsAvailableListenerDelegate);
                    this.listenerAddedTime = 0L;
                } else if (this.listenerAddedTime == 0) {
                    m21999m(this.window).m21980a(this.frameMetricsAvailableListenerDelegate);
                    this.listenerAddedTime = System.nanoTime();
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: j */
    public long mo21996j(@NotNull FrameMetrics metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return m21990e(m21989d().get());
    }

    @NotNull
    /* renamed from: k */
    public FrameData mo21997k(long startTime, long expectedDuration, @NotNull FrameMetrics frameMetrics) {
        Intrinsics.checkNotNullParameter(frameMetrics, "frameMetrics");
        long metric = frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
        this.prevEnd = startTime + metric;
        C4600h state = getMetricsStateHolder().getState();
        if (state != null) {
            state.m22010c(startTime, this.prevEnd, m21992g());
        }
        this.frameData.m93624g(startTime, metric, frameMetrics.getMetric(8), metric > expectedDuration);
        return this.frameData;
    }

    /* renamed from: l */
    public long mo21998l(@NotNull FrameMetrics frameMetrics) {
        throw null;
    }

    /* renamed from: m */
    public final WindowOnFrameMetricsAvailableListenerC4593a m21999m(Window window) {
        WindowOnFrameMetricsAvailableListenerC4593a windowOnFrameMetricsAvailableListenerC4593a = (WindowOnFrameMetricsAvailableListenerC4593a) window.getDecorView().getTag(C4592R.id.metricsDelegator);
        if (windowOnFrameMetricsAvailableListenerC4593a != null) {
            return windowOnFrameMetricsAvailableListenerC4593a;
        }
        WindowOnFrameMetricsAvailableListenerC4593a windowOnFrameMetricsAvailableListenerC4593a2 = new WindowOnFrameMetricsAvailableListenerC4593a(new ArrayList());
        if (f25521q == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            handlerThread.start();
            f25521q = new Handler(handlerThread.getLooper());
        }
        window.addOnFrameMetricsAvailableListener(windowOnFrameMetricsAvailableListenerC4593a2, f25521q);
        window.getDecorView().setTag(C4592R.id.metricsDelegator, windowOnFrameMetricsAvailableListenerC4593a2);
        return windowOnFrameMetricsAvailableListenerC4593a2;
    }

    /* renamed from: n, reason: from getter */
    public final long getPrevEnd() {
        return this.prevEnd;
    }

    /* renamed from: o */
    public final void m22001o(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
        WindowOnFrameMetricsAvailableListenerC4593a windowOnFrameMetricsAvailableListenerC4593a = (WindowOnFrameMetricsAvailableListenerC4593a) window.getDecorView().getTag(C4592R.id.metricsDelegator);
        if (windowOnFrameMetricsAvailableListenerC4593a != null) {
            windowOnFrameMetricsAvailableListenerC4593a.m21981b(onFrameMetricsAvailableListener, window);
        }
    }

    /* renamed from: p */
    public final void m22002p(long j14) {
        this.prevEnd = j14;
    }
}
