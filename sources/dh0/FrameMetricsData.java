package dh0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Settings;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FrameMetricsData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b3\b\u0080\b\u0018\u0000 )2\u00020\u0001:\u0001 B§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001c\"\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010&\u001a\u0004\b/\u0010(\"\u0004\b+\u0010*R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010&\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010&\u001a\u0004\b4\u0010(\"\u0004\b5\u0010*R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010&\u001a\u0004\b6\u0010(\"\u0004\b7\u0010*R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010&\u001a\u0004\b8\u0010(\"\u0004\b.\u0010*R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010&\u001a\u0004\b:\u0010(\"\u0004\b;\u0010*R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010&\u001a\u0004\b=\u0010(\"\u0004\b>\u0010*R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010?\u001a\u0004\b@\u0010A\"\u0004\b9\u0010BR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010&\u001a\u0004\bD\u0010(\"\u0004\bC\u0010*R\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010&\u001a\u0004\bE\u0010(\"\u0004\bF\u0010*R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010&\u001a\u0004\bG\u0010(\"\u0004\b<\u0010*R\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010&\u001a\u0004\b \u0010(\"\u0004\b0\u0010*R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010H\u001a\u0004\b%\u0010I\"\u0004\b3\u0010J¨\u0006K"}, m122960d2 = {"Ldh0/a;", "", "", "droppedFrames", "", "unknownDelayDuration", "inputHandlingDuration", "animationDuration", "layoutMeasureDuration", "drawDuration", "syncDuration", "commandIssueDuration", "swapBuffersDuration", "totalDuration", "", "firstDrawFrame", "intendedVsyncTimestamp", "vsyncTimestamp", "gpuDuration", "deadline", "", "displayRefreshRate", "<init>", "(IJJJJJJJJJZJJJJD)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getDroppedFrames", "h", "(I)V", "b", "J", "getUnknownDelayDuration", "()J", "q", "(J)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getInputHandlingDuration", "k", "d", "getAnimationDuration", "e", "getLayoutMeasureDuration", "m", PhoneLaunchActivity.TAG, "getDrawDuration", "g", "getSyncDuration", "o", "getCommandIssueDuration", "i", "getSwapBuffersDuration", "n", "j", "getTotalDuration", "p", "Z", "getFirstDrawFrame", "()Z", "(Z)V", "l", "getIntendedVsyncTimestamp", "getVsyncTimestamp", "r", "getGpuDuration", "D", "()D", "(D)V", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: dh0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FrameMetricsData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int droppedFrames;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long unknownDelayDuration;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public long inputHandlingDuration;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public long animationDuration;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public long layoutMeasureDuration;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public long drawDuration;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public long syncDuration;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public long commandIssueDuration;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public long swapBuffersDuration;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public long totalDuration;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public boolean firstDrawFrame;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public long intendedVsyncTimestamp;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public long vsyncTimestamp;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public long gpuDuration;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public long deadline;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public double displayRefreshRate;

    public FrameMetricsData() {
        this(0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, false, 0L, 0L, 0L, 0L, MapConstants.DEFAULT_COORDINATE, Settings.DEFAULT_INITIAL_WINDOW_SIZE, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getDeadline() {
        return this.deadline;
    }

    /* renamed from: b, reason: from getter */
    public final double getDisplayRefreshRate() {
        return this.displayRefreshRate;
    }

    /* renamed from: c */
    public final void m64046c(long j14) {
        this.animationDuration = j14;
    }

    /* renamed from: d */
    public final void m64047d(long j14) {
        this.commandIssueDuration = j14;
    }

    /* renamed from: e */
    public final void m64048e(long j14) {
        this.deadline = j14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameMetricsData)) {
            return false;
        }
        FrameMetricsData frameMetricsData = (FrameMetricsData) other;
        return this.droppedFrames == frameMetricsData.droppedFrames && this.unknownDelayDuration == frameMetricsData.unknownDelayDuration && this.inputHandlingDuration == frameMetricsData.inputHandlingDuration && this.animationDuration == frameMetricsData.animationDuration && this.layoutMeasureDuration == frameMetricsData.layoutMeasureDuration && this.drawDuration == frameMetricsData.drawDuration && this.syncDuration == frameMetricsData.syncDuration && this.commandIssueDuration == frameMetricsData.commandIssueDuration && this.swapBuffersDuration == frameMetricsData.swapBuffersDuration && this.totalDuration == frameMetricsData.totalDuration && this.firstDrawFrame == frameMetricsData.firstDrawFrame && this.intendedVsyncTimestamp == frameMetricsData.intendedVsyncTimestamp && this.vsyncTimestamp == frameMetricsData.vsyncTimestamp && this.gpuDuration == frameMetricsData.gpuDuration && this.deadline == frameMetricsData.deadline && Double.compare(this.displayRefreshRate, frameMetricsData.displayRefreshRate) == 0;
    }

    /* renamed from: f */
    public final void m64049f(double d14) {
        this.displayRefreshRate = d14;
    }

    /* renamed from: g */
    public final void m64050g(long j14) {
        this.drawDuration = j14;
    }

    /* renamed from: h */
    public final void m64051h(int i14) {
        this.droppedFrames = i14;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((Integer.hashCode(this.droppedFrames) * 31) + Long.hashCode(this.unknownDelayDuration)) * 31) + Long.hashCode(this.inputHandlingDuration)) * 31) + Long.hashCode(this.animationDuration)) * 31) + Long.hashCode(this.layoutMeasureDuration)) * 31) + Long.hashCode(this.drawDuration)) * 31) + Long.hashCode(this.syncDuration)) * 31) + Long.hashCode(this.commandIssueDuration)) * 31) + Long.hashCode(this.swapBuffersDuration)) * 31) + Long.hashCode(this.totalDuration)) * 31) + Boolean.hashCode(this.firstDrawFrame)) * 31) + Long.hashCode(this.intendedVsyncTimestamp)) * 31) + Long.hashCode(this.vsyncTimestamp)) * 31) + Long.hashCode(this.gpuDuration)) * 31) + Long.hashCode(this.deadline)) * 31) + Double.hashCode(this.displayRefreshRate);
    }

    /* renamed from: i */
    public final void m64052i(boolean z14) {
        this.firstDrawFrame = z14;
    }

    /* renamed from: j */
    public final void m64053j(long j14) {
        this.gpuDuration = j14;
    }

    /* renamed from: k */
    public final void m64054k(long j14) {
        this.inputHandlingDuration = j14;
    }

    /* renamed from: l */
    public final void m64055l(long j14) {
        this.intendedVsyncTimestamp = j14;
    }

    /* renamed from: m */
    public final void m64056m(long j14) {
        this.layoutMeasureDuration = j14;
    }

    /* renamed from: n */
    public final void m64057n(long j14) {
        this.swapBuffersDuration = j14;
    }

    /* renamed from: o */
    public final void m64058o(long j14) {
        this.syncDuration = j14;
    }

    /* renamed from: p */
    public final void m64059p(long j14) {
        this.totalDuration = j14;
    }

    /* renamed from: q */
    public final void m64060q(long j14) {
        this.unknownDelayDuration = j14;
    }

    /* renamed from: r */
    public final void m64061r(long j14) {
        this.vsyncTimestamp = j14;
    }

    @NotNull
    public String toString() {
        return "FrameMetricsData(droppedFrames=" + this.droppedFrames + ", unknownDelayDuration=" + this.unknownDelayDuration + ", inputHandlingDuration=" + this.inputHandlingDuration + ", animationDuration=" + this.animationDuration + ", layoutMeasureDuration=" + this.layoutMeasureDuration + ", drawDuration=" + this.drawDuration + ", syncDuration=" + this.syncDuration + ", commandIssueDuration=" + this.commandIssueDuration + ", swapBuffersDuration=" + this.swapBuffersDuration + ", totalDuration=" + this.totalDuration + ", firstDrawFrame=" + this.firstDrawFrame + ", intendedVsyncTimestamp=" + this.intendedVsyncTimestamp + ", vsyncTimestamp=" + this.vsyncTimestamp + ", gpuDuration=" + this.gpuDuration + ", deadline=" + this.deadline + ", displayRefreshRate=" + this.displayRefreshRate + ")";
    }

    public FrameMetricsData(int i14, long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, boolean z14, long j27, long j28, long j29, long j34, double d14) {
        this.droppedFrames = i14;
        this.unknownDelayDuration = j14;
        this.inputHandlingDuration = j15;
        this.animationDuration = j16;
        this.layoutMeasureDuration = j17;
        this.drawDuration = j18;
        this.syncDuration = j19;
        this.commandIssueDuration = j24;
        this.swapBuffersDuration = j25;
        this.totalDuration = j26;
        this.firstDrawFrame = z14;
        this.intendedVsyncTimestamp = j27;
        this.vsyncTimestamp = j28;
        this.gpuDuration = j29;
        this.deadline = j34;
        this.displayRefreshRate = d14;
    }

    public /* synthetic */ FrameMetricsData(int i14, long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, boolean z14, long j27, long j28, long j29, long j34, double d14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? 0L : j14, (i15 & 4) != 0 ? 0L : j15, (i15 & 8) != 0 ? 0L : j16, (i15 & 16) != 0 ? 0L : j17, (i15 & 32) != 0 ? 0L : j18, (i15 & 64) != 0 ? 0L : j19, (i15 & 128) != 0 ? 0L : j24, (i15 & 256) != 0 ? 0L : j25, (i15 & 512) != 0 ? 0L : j26, (i15 & 1024) == 0 ? z14 : false, (i15 & 2048) != 0 ? 0L : j27, (i15 & 4096) != 0 ? 0L : j28, (i15 & Segment.SIZE) != 0 ? 0L : j29, (i15 & Http2.INITIAL_MAX_FRAME_SIZE) == 0 ? j34 : 0L, (i15 & 32768) != 0 ? 60.0d : d14);
    }
}
