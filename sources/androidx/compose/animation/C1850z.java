package androidx.compose.animation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: FlingCalculator.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/animation/z;", "", "", "friction", "Ll2/d;", "density", "<init>", "(FLl2/d;)V", "velocity", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)J", "b", "(F)F", "Landroidx/compose/animation/z$a;", "d", "(F)Landroidx/compose/animation/z$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;)F", "", "e", "(F)D", "F", "Ll2/d;", "getDensity", "()Ll2/d;", "magicPhysicalCoefficient", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.z */
/* loaded from: classes.dex */
public final class C1850z {

    /* renamed from: a, reason: from kotlin metadata */
    public final float friction;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: c, reason: from kotlin metadata */
    public final float magicPhysicalCoefficient;

    /* compiled from: FlingCalculator.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/animation/z$a;", "", "", "initialVelocity", "distance", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "<init>", "(FFJ)V", "time", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)F", "b", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getInitialVelocity", "()F", "getDistance", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "getDuration", "()J", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.z$a, reason: from toString */
    public static final /* data */ class FlingInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float initialVelocity;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float distance;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public FlingInfo(float f14, float f15, long j14) {
            this.initialVelocity = f14;
            this.distance = f15;
            this.duration = j14;
        }

        /* renamed from: a */
        public final float m6635a(long time) {
            long j14 = this.duration;
            return this.distance * Math.signum(this.initialVelocity) * C1799a.f8657a.m6329b(j14 > 0 ? time / j14 : 1.0f).getDistanceCoefficient();
        }

        /* renamed from: b */
        public final float m6636b(long time) {
            long j14 = this.duration;
            return (((C1799a.f8657a.m6329b(j14 > 0 ? time / j14 : 1.0f).getVelocityCoefficient() * Math.signum(this.initialVelocity)) * this.distance) / this.duration) * 1000.0f;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlingInfo)) {
                return false;
            }
            FlingInfo flingInfo = (FlingInfo) other;
            return Float.compare(this.initialVelocity, flingInfo.initialVelocity) == 0 && Float.compare(this.distance, flingInfo.distance) == 0 && this.duration == flingInfo.duration;
        }

        public int hashCode() {
            return (((Float.hashCode(this.initialVelocity) * 31) + Float.hashCode(this.distance)) * 31) + Long.hashCode(this.duration);
        }

        @NotNull
        public String toString() {
            return "FlingInfo(initialVelocity=" + this.initialVelocity + ", distance=" + this.distance + ", duration=" + this.duration + ')';
        }
    }

    public C1850z(float f14, @NotNull InterfaceC42755d interfaceC42755d) {
        this.friction = f14;
        this.density = interfaceC42755d;
        this.magicPhysicalCoefficient = m6630a(interfaceC42755d);
    }

    /* renamed from: a */
    public final float m6630a(InterfaceC42755d density) {
        return C1800a0.m6334c(0.84f, density.getDensity());
    }

    /* renamed from: b */
    public final float m6631b(float velocity) {
        return (float) (this.friction * this.magicPhysicalCoefficient * Math.exp((C1800a0.f8663a / (C1800a0.f8663a - 1.0d)) * m6634e(velocity)));
    }

    /* renamed from: c */
    public final long m6632c(float velocity) {
        return (long) (Math.exp(m6634e(velocity) / (C1800a0.f8663a - 1.0d)) * 1000.0d);
    }

    @NotNull
    /* renamed from: d */
    public final FlingInfo m6633d(float velocity) {
        double dM6634e = m6634e(velocity);
        double d14 = C1800a0.f8663a - 1.0d;
        return new FlingInfo(velocity, (float) (this.friction * this.magicPhysicalCoefficient * Math.exp((C1800a0.f8663a / d14) * dM6634e)), (long) (Math.exp(dM6634e / d14) * 1000.0d));
    }

    /* renamed from: e */
    public final double m6634e(float velocity) {
        return C1799a.f8657a.m6328a(velocity, this.friction * this.magicPhysicalCoefficient);
    }
}
