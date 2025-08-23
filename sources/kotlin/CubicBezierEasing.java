package kotlin;

import androidx.compose.p019ui.graphics.C3227v;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Easing.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0004\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, m122960d2 = {"Lv/x;", "Lv/d0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "<init>", "(FFFF)V", "fraction", "(F)F", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "(F)V", "F", "e", "min", PhoneLaunchActivity.TAG, "max", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.x, reason: from toString */
/* loaded from: classes.dex */
public final class CubicBezierEasing implements InterfaceC76891d0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    /* renamed from: e, reason: from kotlin metadata */
    public final float min;

    /* renamed from: f, reason: from kotlin metadata */
    public final float max;

    public CubicBezierEasing(float f14, float f15, float f16, float f17) {
        this.a = f14;
        this.b = f15;
        this.c = f16;
        this.d = f17;
        if (!((Float.isNaN(f14) || Float.isNaN(f15) || Float.isNaN(f16) || Float.isNaN(f17)) ? false : true)) {
            C76904g1.m240944a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f14 + ", " + f15 + ", " + f16 + ", " + f17 + '.');
        }
        long jM13603b = C3227v.m13603b(0.0f, f15, f17, 1.0f, new float[5], 0);
        this.min = Float.intBitsToFloat((int) (jM13603b >> 32));
        this.max = Float.intBitsToFloat((int) (jM13603b & 4294967295L));
    }

    @Override // kotlin.InterfaceC76891d0
    /* renamed from: a */
    public float mo27573a(float fraction) {
        if (fraction > 0.0f && fraction < 1.0f) {
            float fM13606e = C3227v.m13606e(0.0f - fraction, this.a - fraction, this.c - fraction, 1.0f - fraction);
            if (Float.isNaN(fM13606e)) {
                m241272b(fraction);
            }
            fraction = C3227v.m13604c(this.b, this.d, fM13606e);
            float f14 = this.min;
            float f15 = this.max;
            if (fraction < f14) {
                fraction = f14;
            }
            if (fraction > f15) {
                return f15;
            }
        }
        return fraction;
    }

    /* renamed from: b */
    public final void m241272b(float fraction) {
        throw new IllegalArgumentException("The cubic curve with parameters (" + this.a + ", " + this.b + ", " + this.c + ", " + this.d + ") has no solution at " + fraction);
    }

    public boolean equals(Object other) {
        if (!(other instanceof CubicBezierEasing)) {
            return false;
        }
        CubicBezierEasing cubicBezierEasing = (CubicBezierEasing) other;
        return this.a == cubicBezierEasing.a && this.b == cubicBezierEasing.b && this.c == cubicBezierEasing.c && this.d == cubicBezierEasing.d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.a) * 31) + Float.hashCode(this.b)) * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d);
    }

    @NotNull
    public String toString() {
        return "CubicBezierEasing(a=" + this.a + ", b=" + this.b + ", c=" + this.c + ", d=" + this.d + ')';
    }
}
