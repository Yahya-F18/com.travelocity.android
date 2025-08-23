package th0;

import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TimeBasedInteractionIdentifier.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\tB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lth0/d;", "Lth0/a;", "", "timeThresholdInMilliseconds", "<init>", "(J)V", "Lth0/c;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lth0/c;)Z", "b", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "timeThresholdInNanoSeconds", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: th0.d */
/* loaded from: classes17.dex */
public final class C72567d implements InterfaceC72564a {

    /* renamed from: a, reason: from kotlin metadata */
    public final long timeThresholdInMilliseconds;

    /* renamed from: b, reason: from kotlin metadata */
    public final long timeThresholdInNanoSeconds;

    public C72567d() {
        this(0L, 1, null);
    }

    @Override // th0.InterfaceC72564a
    /* renamed from: a */
    public boolean mo228644a(@NotNull PreviousViewLastInteractionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long currentViewCreationTimestamp = context.getCurrentViewCreationTimestamp();
        return currentViewCreationTimestamp != null && currentViewCreationTimestamp.longValue() - context.getEventCreatedAtNanos() < this.timeThresholdInNanoSeconds;
    }

    /* renamed from: b */
    public final boolean m228647b() {
        return ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN == this.timeThresholdInMilliseconds;
    }

    /* renamed from: c, reason: from getter */
    public final long getTimeThresholdInMilliseconds() {
        return this.timeThresholdInMilliseconds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(C72567d.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type com.datadog.android.rum.metric.interactiontonextview.TimeBasedInteractionIdentifier");
        return this.timeThresholdInNanoSeconds == ((C72567d) other).timeThresholdInNanoSeconds;
    }

    public int hashCode() {
        return Long.hashCode(this.timeThresholdInNanoSeconds);
    }

    public C72567d(long j14) {
        this.timeThresholdInMilliseconds = j14;
        this.timeThresholdInNanoSeconds = TimeUnit.MILLISECONDS.toNanos(j14);
    }

    public /* synthetic */ C72567d(long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN : j14);
    }
}
