package androidx.metrics.performance;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import androidx.metrics.performance.C4600h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JankStatsApi24Impl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0016¨\u0006$"}, m122960d2 = {"Landroidx/metrics/performance/a;", "Landroid/view/Window$OnFrameMetricsAvailableListener;", "", "delegates", "<init>", "(Ljava/util/List;)V", "Landroid/view/Window;", "window", "Landroid/view/FrameMetrics;", "frameMetrics", "", "dropCount", "", "onFrameMetricsAvailable", "(Landroid/view/Window;Landroid/view/FrameMetrics;I)V", "delegate", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/Window$OnFrameMetricsAvailableListener;)V", "b", "(Landroid/view/Window$OnFrameMetricsAvailableListener;Landroid/view/Window;)V", "Ljava/util/List;", "getDelegates", "()Ljava/util/List;", "", "Z", "getIterating", "()Z", "setIterating", "(Z)V", "iterating", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getToBeAdded", "toBeAdded", "d", "getToBeRemoved", "toBeRemoved", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.metrics.performance.a */
/* loaded from: classes12.dex */
public final class WindowOnFrameMetricsAvailableListenerC4593a implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<Window.OnFrameMetricsAvailableListener> delegates;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean iterating;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<Window.OnFrameMetricsAvailableListener> toBeAdded;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Window.OnFrameMetricsAvailableListener> toBeRemoved;

    public WindowOnFrameMetricsAvailableListenerC4593a(@NotNull List<Window.OnFrameMetricsAvailableListener> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.delegates = delegates;
        this.toBeAdded = new ArrayList();
        this.toBeRemoved = new ArrayList();
    }

    /* renamed from: a */
    public final void m21980a(@NotNull Window.OnFrameMetricsAvailableListener delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        synchronized (this) {
            try {
                if (this.iterating) {
                    this.toBeAdded.add(delegate);
                } else {
                    this.delegates.add(delegate);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: b */
    public final void m21981b(@NotNull Window.OnFrameMetricsAvailableListener delegate, @NotNull Window window) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(window, "window");
        synchronized (this) {
            try {
                if (this.iterating) {
                    this.toBeRemoved.add(delegate);
                } else {
                    boolean zIsEmpty = this.delegates.isEmpty();
                    this.delegates.remove(delegate);
                    if (!zIsEmpty && this.delegates.isEmpty()) {
                        window.removeOnFrameMetricsAvailableListener(this);
                        window.getDecorView().setTag(C4592R.id.metricsDelegator, null);
                    }
                    Unit unit = Unit.f159932a;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int dropCount) {
        View decorView;
        synchronized (this) {
            try {
                this.iterating = true;
                Iterator<Window.OnFrameMetricsAvailableListener> it = this.delegates.iterator();
                while (it.hasNext()) {
                    it.next().onFrameMetricsAvailable(window, frameMetrics, dropCount);
                }
                if (!this.toBeAdded.isEmpty()) {
                    Iterator<Window.OnFrameMetricsAvailableListener> it4 = this.toBeAdded.iterator();
                    while (it4.hasNext()) {
                        this.delegates.add(it4.next());
                    }
                    this.toBeAdded.clear();
                }
                if (!this.toBeRemoved.isEmpty()) {
                    boolean zIsEmpty = this.delegates.isEmpty();
                    Iterator<Window.OnFrameMetricsAvailableListener> it5 = this.toBeRemoved.iterator();
                    while (it5.hasNext()) {
                        this.delegates.remove(it5.next());
                    }
                    this.toBeRemoved.clear();
                    if (!zIsEmpty && this.delegates.isEmpty()) {
                        if (window != null) {
                            window.removeOnFrameMetricsAvailableListener(this);
                        }
                        if (window != null && (decorView = window.getDecorView()) != null) {
                            decorView.setTag(C4592R.id.metricsDelegator, null);
                        }
                    }
                }
                this.iterating = false;
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (window != null) {
            C4600h.Companion companion = C4600h.INSTANCE;
            View decorView2 = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView2, "window.decorView");
            C4600h state = companion.m22013b(decorView2).getState();
            if (state != null) {
                state.m22009b();
            }
        }
    }
}
