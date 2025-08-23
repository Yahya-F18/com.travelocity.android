package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: FloatAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006 "}, m122960d2 = {"Lv/s0;", "Lv/o0;", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "delay", "Lv/d0;", "easing", "<init>", "(IILv/d0;)V", "", "playTimeNanos", "", "initialValue", "targetValue", "initialVelocity", "e", "(JFFF)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFF)J", "b", PhoneLaunchActivity.TAG, "(J)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getDuration", "()I", "getDelay", "Lv/d0;", "d", "J", "durationNanos", "delayNanos", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.s0 */
/* loaded from: classes.dex */
public final class C76950s0 implements InterfaceC76935o0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int duration;

    /* renamed from: b, reason: from kotlin metadata */
    public final int delay;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76891d0 easing;

    /* renamed from: d, reason: from kotlin metadata */
    public final long durationNanos;

    /* renamed from: e, reason: from kotlin metadata */
    public final long delayNanos;

    public C76950s0(int i14, int i15, @NotNull InterfaceC76891d0 interfaceC76891d0) {
        this.duration = i14;
        this.delay = i15;
        this.easing = interfaceC76891d0;
        this.durationNanos = i14 * 1000000;
        this.delayNanos = i15 * 1000000;
    }

    @Override // kotlin.InterfaceC76935o0
    /* renamed from: b */
    public float mo241060b(long playTimeNanos, float initialValue, float targetValue, float initialVelocity) {
        long jM241093f = m241093f(playTimeNanos);
        if (jM241093f < 0) {
            return 0.0f;
        }
        if (jM241093f == 0) {
            return initialVelocity;
        }
        return (mo241063e(jM241093f, initialValue, targetValue, initialVelocity) - mo241063e(jM241093f - 1000000, initialValue, targetValue, initialVelocity)) * 1000.0f;
    }

    @Override // kotlin.InterfaceC76935o0
    /* renamed from: c */
    public long mo241061c(float initialValue, float targetValue, float initialVelocity) {
        return (this.delay + this.duration) * 1000000;
    }

    @Override // kotlin.InterfaceC76935o0
    /* renamed from: e */
    public float mo241063e(long playTimeNanos, float initialValue, float targetValue, float initialVelocity) {
        float fM241093f = this.duration == 0 ? 1.0f : m241093f(playTimeNanos) / this.durationNanos;
        InterfaceC76891d0 interfaceC76891d0 = this.easing;
        if (fM241093f < 0.0f) {
            fM241093f = 0.0f;
        }
        return C76885b2.m240868k(initialValue, targetValue, interfaceC76891d0.mo27573a(fM241093f <= 1.0f ? fM241093f : 1.0f));
    }

    /* renamed from: f */
    public final long m241093f(long playTimeNanos) {
        return C41123b.m123981s(playTimeNanos - this.delayNanos, 0L, this.durationNanos);
    }
}
