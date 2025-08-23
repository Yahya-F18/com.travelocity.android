package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: FloatDecayAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lv/q0;", "Lv/p0;", "", "frictionMultiplier", "absVelocityThreshold", "<init>", "(FF)V", "", "playTimeNanos", "initialValue", "initialVelocity", "e", "(JFF)F", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FF)J", "d", "(FF)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "friction", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.q0 */
/* loaded from: classes.dex */
public final class C76943q0 implements InterfaceC76939p0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final float absVelocityThreshold;

    /* renamed from: b, reason: from kotlin metadata */
    public final float friction;

    public C76943q0(float f14, float f15) {
        this.absVelocityThreshold = Math.max(1.0E-7f, Math.abs(f15));
        this.friction = Math.max(1.0E-4f, f14) * (-4.2f);
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: a, reason: from getter */
    public float getAbsVelocityThreshold() {
        return this.absVelocityThreshold;
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: b */
    public float mo6625b(long playTimeNanos, float initialValue, float initialVelocity) {
        return initialVelocity * ((float) Math.exp(((playTimeNanos / 1000000) / 1000.0f) * this.friction));
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: c */
    public long mo6626c(float initialValue, float initialVelocity) {
        return ((long) ((((float) Math.log(getAbsVelocityThreshold() / Math.abs(initialVelocity))) * 1000.0f) / this.friction)) * 1000000;
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: d */
    public float mo6627d(float initialValue, float initialVelocity) {
        if (Math.abs(initialVelocity) <= getAbsVelocityThreshold()) {
            return initialValue;
        }
        double dLog = Math.log(Math.abs(getAbsVelocityThreshold() / initialVelocity));
        float f14 = this.friction;
        return (initialValue - (initialVelocity / f14)) + ((initialVelocity / f14) * ((float) Math.exp((f14 * ((dLog / f14) * 1000)) / 1000.0f)));
    }

    @Override // kotlin.InterfaceC76939p0
    /* renamed from: e */
    public float mo6628e(long playTimeNanos, float initialValue, float initialVelocity) {
        float f14 = this.friction;
        return (initialValue - (initialVelocity / f14)) + ((initialVelocity / f14) * ((float) Math.exp((f14 * (playTimeNanos / 1000000)) / 1000.0f)));
    }
}
