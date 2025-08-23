package androidx.metrics.performance;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.metrics.performance.C4600h;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p281h7.C31465f;
import p281h7.FrameData;

/* compiled from: JankStats.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0002\r\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00138\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R*\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0010\u0010\u001c\"\u0004\b\u001a\u0010\u001dR*\u0010%\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\r\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, m122960d2 = {"Landroidx/metrics/performance/c;", "", "Landroid/view/Window;", "window", "Landroidx/metrics/performance/c$b;", "frameListener", "<init>", "(Landroid/view/Window;Landroidx/metrics/performance/c$b;)V", "Lh7/a;", "volatileFrameData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh7/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/metrics/performance/c$b;", "Landroidx/metrics/performance/h$b;", "b", "Landroidx/metrics/performance/h$b;", "holder", "Landroidx/metrics/performance/g;", "Landroidx/metrics/performance/g;", "getImplementation$metrics_performance_release", "()Landroidx/metrics/performance/g;", "implementation", "", "value", "d", "Z", "()Z", "(Z)V", "isTrackingEnabled", "", "e", "F", "()F", "setJankHeuristicMultiplier", "(F)V", "jankHeuristicMultiplier", PhoneLaunchActivity.TAG, "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.metrics.performance.c */
/* loaded from: classes12.dex */
public final class C4595c {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final b frameListener;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4600h.b holder;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4599g implementation;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isTrackingEnabled;

    /* renamed from: e, reason: from kotlin metadata */
    public float jankHeuristicMultiplier;

    /* compiled from: JankStats.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/metrics/performance/c$a;", "", "<init>", "()V", "Landroid/view/Window;", "window", "Landroidx/metrics/performance/c$b;", "frameListener", "Landroidx/metrics/performance/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/Window;Landroidx/metrics/performance/c$b;)Landroidx/metrics/performance/c;", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.metrics.performance.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C4595c m21987a(@NotNull Window window, @NotNull b frameListener) {
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(frameListener, "frameListener");
            return new C4595c(window, frameListener, null);
        }

        public Companion() {
        }
    }

    /* compiled from: JankStats.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m122960d2 = {"Landroidx/metrics/performance/c$b;", "", "Lh7/a;", "volatileFrameData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh7/a;)V", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.metrics.performance.c$b */
    public interface b {
        /* renamed from: c */
        void mo21988c(@NotNull FrameData volatileFrameData);
    }

    public /* synthetic */ C4595c(Window window, b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(window, bVar);
    }

    /* renamed from: a, reason: from getter */
    public final float getJankHeuristicMultiplier() {
        return this.jankHeuristicMultiplier;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsTrackingEnabled() {
        return this.isTrackingEnabled;
    }

    /* renamed from: c */
    public final void m21985c(@NotNull FrameData volatileFrameData) {
        Intrinsics.checkNotNullParameter(volatileFrameData, "volatileFrameData");
        this.frameListener.mo21988c(volatileFrameData);
    }

    /* renamed from: d */
    public final void m21986d(boolean z14) {
        this.implementation.mo21995c(z14);
        this.isTrackingEnabled = z14;
    }

    public C4595c(Window window, b bVar) {
        this.frameListener = bVar;
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            throw new IllegalStateException("window.peekDecorView() is null: JankStats can only be created with a Window that has a non-null DecorView");
        }
        this.holder = C4600h.INSTANCE.m22012a(viewPeekDecorView);
        C4599g c4598f = Build.VERSION.SDK_INT >= 31 ? new C4598f(this, viewPeekDecorView, window) : new C31465f(this, viewPeekDecorView, window);
        this.implementation = c4598f;
        c4598f.mo21995c(true);
        this.isTrackingEnabled = true;
        this.jankHeuristicMultiplier = 2.0f;
    }
}
