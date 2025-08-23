package sh0;

import cg0.InterfaceC8154c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import dh0.FrameMetricsData;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p281h7.FrameData;

/* compiled from: FPSVitalListener.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017¨\u0006 "}, m122960d2 = {"Lsh0/c;", "Lsh0/e;", "Lsh0/n;", "vitalObserver", "Lcg0/c;", "buildSdkVersionProvider", "", "screenRefreshRate", "<init>", "(Lsh0/n;Lcg0/c;D)V", "Lh7/a;", "volatileFrameData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh7/a;)V", "Ldh0/a;", "data", "e", "(Ldh0/a;)V", "d", "Lsh0/n;", "Lcg0/c;", PhoneLaunchActivity.TAG, "D", "", "g", "J", "frameDeadline", "h", "displayRefreshRate", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: sh0.c */
/* loaded from: classes17.dex */
public final class C68714c implements InterfaceC68716e {

    /* renamed from: j */
    public static final double f275395j = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68725n vitalObserver;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8154c buildSdkVersionProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public double screenRefreshRate;

    /* renamed from: g, reason: from kotlin metadata */
    public long frameDeadline;

    /* renamed from: h, reason: from kotlin metadata */
    public double displayRefreshRate;

    public C68714c(@NotNull InterfaceC68725n vitalObserver, @NotNull InterfaceC8154c buildSdkVersionProvider, double d14) {
        Intrinsics.checkNotNullParameter(vitalObserver, "vitalObserver");
        Intrinsics.checkNotNullParameter(buildSdkVersionProvider, "buildSdkVersionProvider");
        this.vitalObserver = vitalObserver;
        this.buildSdkVersionProvider = buildSdkVersionProvider;
        this.screenRefreshRate = d14;
        this.frameDeadline = 16666666L;
        this.displayRefreshRate = 60.0d;
    }

    @Override // androidx.metrics.performance.C4595c.b
    /* renamed from: c */
    public void mo21988c(@NotNull FrameData volatileFrameData) {
        Intrinsics.checkNotNullParameter(volatileFrameData, "volatileFrameData");
        double frameDurationUiNanos = volatileFrameData.getFrameDurationUiNanos();
        if (frameDurationUiNanos > MapConstants.DEFAULT_COORDINATE) {
            double d14 = f275395j;
            double d15 = d14 / frameDurationUiNanos;
            if (this.buildSdkVersionProvider.getVersion() >= 31) {
                this.screenRefreshRate = d14 / this.frameDeadline;
            } else if (this.buildSdkVersionProvider.getVersion() == 30) {
                this.screenRefreshRate = this.displayRefreshRate;
            }
            double dM123972j = C41123b.m123972j(d15 * (60.0d / this.screenRefreshRate), 60.0d);
            if (dM123972j > 1.0d) {
                this.vitalObserver.mo214792c(dM123972j);
            }
        }
    }

    @Override // sh0.InterfaceC68715d
    /* renamed from: e */
    public void mo214796e(@NotNull FrameMetricsData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.displayRefreshRate = data.getDisplayRefreshRate();
        if (this.buildSdkVersionProvider.getVersion() >= 31) {
            this.frameDeadline = data.getDeadline();
        }
    }

    public /* synthetic */ C68714c(InterfaceC68725n interfaceC68725n, InterfaceC8154c interfaceC8154c, double d14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC68725n, (i14 & 2) != 0 ? InterfaceC8154c.INSTANCE.m33467a() : interfaceC8154c, (i14 & 4) != 0 ? 60.0d : d14);
    }
}
