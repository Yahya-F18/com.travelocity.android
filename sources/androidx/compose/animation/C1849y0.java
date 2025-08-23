package androidx.compose.animation;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC76939p0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: SplineBasedFloatDecayAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/animation/y0;", "Lv/p0;", "Ll2/d;", "density", "<init>", "(Ll2/d;)V", "", "initialValue", "initialVelocity", "d", "(FF)F", "", "playTimeNanos", "e", "(JFF)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FF)J", "b", "startVelocity", PhoneLaunchActivity.TAG, "(F)F", "Landroidx/compose/animation/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/animation/z;", "flingCalculator", "()F", "absVelocityThreshold", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.y0 */
/* loaded from: classes.dex */
public final class C1849y0 implements InterfaceC76939p0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C1850z flingCalculator;

    public C1849y0(@NotNull InterfaceC42755d interfaceC42755d) {
        this.flingCalculator = new C1850z(C1851z0.m6637a(), interfaceC42755d);
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: a */
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: b */
    public float mo6625b(long playTimeNanos, float initialValue, float initialVelocity) {
        return this.flingCalculator.m6633d(initialVelocity).m6636b(playTimeNanos / 1000000);
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: c */
    public long mo6626c(float initialValue, float initialVelocity) {
        return this.flingCalculator.m6632c(initialVelocity) * 1000000;
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: d */
    public float mo6627d(float initialValue, float initialVelocity) {
        return initialValue + m6629f(initialVelocity);
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: e */
    public float mo6628e(long playTimeNanos, float initialValue, float initialVelocity) {
        return initialValue + this.flingCalculator.m6633d(initialVelocity).m6635a(playTimeNanos / 1000000);
    }

    /* renamed from: f */
    public final float m6629f(float startVelocity) {
        return this.flingCalculator.m6631b(startVelocity) * Math.signum(startVelocity);
    }
}
