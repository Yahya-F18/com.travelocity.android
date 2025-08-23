package androidx.metrics.performance;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p281h7.C31465f;
import p281h7.FrameData;

/* compiled from: JankStatsApi31Impl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Landroidx/metrics/performance/f;", "Lh7/f;", "Landroidx/metrics/performance/c;", "jankStats", "Landroid/view/View;", "view", "Landroid/view/Window;", "window", "<init>", "(Landroidx/metrics/performance/c;Landroid/view/View;Landroid/view/Window;)V", "", "startTime", "expectedDuration", "Landroid/view/FrameMetrics;", "frameMetrics", "Lh7/c;", "q", "(JJLandroid/view/FrameMetrics;)Lh7/c;", "metrics", "j", "(Landroid/view/FrameMetrics;)J", "r", "Lh7/c;", "getFrameData", "()Lh7/c;", "frameData", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.metrics.performance.f */
/* loaded from: classes12.dex */
public final class C4598f extends C31465f {

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final FrameData frameData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4598f(@NotNull C4595c jankStats, @NotNull View view, @NotNull Window window) {
        super(jankStats, view, window);
        Intrinsics.checkNotNullParameter(jankStats, "jankStats");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(window, "window");
        this.frameData = new FrameData(0L, 0L, 0L, 0L, 0L, false, m21992g());
    }

    @Override // androidx.metrics.performance.C4597e
    /* renamed from: j */
    public long mo21996j(@NotNull FrameMetrics metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return metrics.getMetric(13);
    }

    @Override // androidx.metrics.performance.C4597e
    @NotNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public FrameData mo21997k(long startTime, long expectedDuration, @NotNull FrameMetrics frameMetrics) {
        Intrinsics.checkNotNullParameter(frameMetrics, "frameMetrics");
        long metric = frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
        m22002p(startTime + metric);
        C4600h state = getMetricsStateHolder().getState();
        if (state != null) {
            state.m22010c(startTime, getPrevEnd(), m21992g());
        }
        boolean z14 = metric > expectedDuration;
        long metric2 = frameMetrics.getMetric(8);
        this.frameData.m93625h(startTime, metric, (metric2 - frameMetrics.getMetric(12)) + frameMetrics.getMetric(7), metric2, metric2 - frameMetrics.getMetric(13), z14);
        return this.frameData;
    }
}
