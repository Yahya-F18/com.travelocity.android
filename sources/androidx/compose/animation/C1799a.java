package androidx.compose.animation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: SplineBasedDecay.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/animation/a;", "", "<init>", "()V", "", "time", "Landroidx/compose/animation/a$a;", "b", "(F)Landroidx/compose/animation/a$a;", "velocity", "friction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)D", "", "[F", "SplinePositions", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "SplineTimes", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.animation.a */
/* loaded from: classes.dex */
public final class C1799a {

    /* renamed from: a */
    @NotNull
    public static final C1799a f8657a = new C1799a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final float[] SplinePositions;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final float[] SplineTimes;

    /* renamed from: d */
    public static final int f8660d;

    /* compiled from: SplineBasedDecay.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/animation/a$a;", "", "", "distanceCoefficient", "velocityCoefficient", "<init>", "(FF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "b", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.a$a, reason: from toString */
    public static final /* data */ class FlingResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float distanceCoefficient;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float velocityCoefficient;

        public FlingResult(float f14, float f15) {
            this.distanceCoefficient = f14;
            this.velocityCoefficient = f15;
        }

        /* renamed from: a, reason: from getter */
        public final float getDistanceCoefficient() {
            return this.distanceCoefficient;
        }

        /* renamed from: b, reason: from getter */
        public final float getVelocityCoefficient() {
            return this.velocityCoefficient;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlingResult)) {
                return false;
            }
            FlingResult flingResult = (FlingResult) other;
            return Float.compare(this.distanceCoefficient, flingResult.distanceCoefficient) == 0 && Float.compare(this.velocityCoefficient, flingResult.velocityCoefficient) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.distanceCoefficient) * 31) + Float.hashCode(this.velocityCoefficient);
        }

        @NotNull
        public String toString() {
            return "FlingResult(distanceCoefficient=" + this.distanceCoefficient + ", velocityCoefficient=" + this.velocityCoefficient + ')';
        }
    }

    static {
        float[] fArr = new float[101];
        SplinePositions = fArr;
        float[] fArr2 = new float[101];
        SplineTimes = fArr2;
        C1847x0.m6620b(fArr, fArr2, 100);
        f8660d = 8;
    }

    /* renamed from: a */
    public final double m6328a(float velocity, float friction) {
        return Math.log((Math.abs(velocity) * 0.35f) / friction);
    }

    @NotNull
    /* renamed from: b */
    public final FlingResult m6329b(float time) {
        float f14 = 0.0f;
        float f15 = 1.0f;
        float fM123978p = C41123b.m123978p(time, 0.0f, 1.0f);
        float f16 = 100;
        int i14 = (int) (f16 * fM123978p);
        if (i14 < 100) {
            float f17 = i14 / f16;
            int i15 = i14 + 1;
            float f18 = i15 / f16;
            float[] fArr = SplinePositions;
            float f19 = fArr[i14];
            float f24 = (fArr[i15] - f19) / (f18 - f17);
            f15 = f19 + ((fM123978p - f17) * f24);
            f14 = f24;
        }
        return new FlingResult(f15, f14);
    }
}
