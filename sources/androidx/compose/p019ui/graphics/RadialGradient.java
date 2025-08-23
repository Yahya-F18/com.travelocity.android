package androidx.compose.p019ui.graphics;

import android.graphics.Shader;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;

/* compiled from: Brush.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\u00020!8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, m122960d2 = {"Landroidx/compose/ui/graphics/RadialGradient;", "Landroidx/compose/ui/graphics/b2;", "Ld1/m;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "b", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "Landroidx/compose/ui/graphics/Color;", "colors", "Ljava/util/List;", "", "e", "stops", "Ld1/g;", PhoneLaunchActivity.TAG, "J", "center", "g", "F", "radius", "Landroidx/compose/ui/graphics/k2;", "h", "I", "tileMode", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class RadialGradient extends AbstractC3156b2 {

    @NotNull
    private final List<Color> colors;

    /* renamed from: e, reason: from kotlin metadata */
    public final List<Float> stops;

    /* renamed from: f, reason: from kotlin metadata */
    public final long center;

    /* renamed from: g, reason: from kotlin metadata */
    public final float radius;

    /* renamed from: h, reason: from kotlin metadata */
    public final int tileMode;

    @Override // androidx.compose.p019ui.graphics.AbstractC3156b2
    @NotNull
    /* renamed from: b */
    public Shader mo13140b(long size) {
        float fM61968i;
        float fM61966g;
        if (C21062h.m61912d(this.center)) {
            long jM61977b = C21068n.m61977b(size);
            fM61968i = C21061g.m61896m(jM61977b);
            fM61966g = C21061g.m61897n(jM61977b);
        } else {
            fM61968i = C21061g.m61896m(this.center) == Float.POSITIVE_INFINITY ? C21067m.m61968i(size) : C21061g.m61896m(this.center);
            fM61966g = C21061g.m61897n(this.center) == Float.POSITIVE_INFINITY ? C21067m.m61966g(size) : C21061g.m61897n(this.center);
        }
        List<Color> list = this.colors;
        List<Float> list2 = this.stops;
        long jM61909a = C21062h.m61909a(fM61968i, fM61966g);
        float fM61967h = this.radius;
        if (fM61967h == Float.POSITIVE_INFINITY) {
            fM61967h = C21067m.m61967h(size) / 2;
        }
        return C3160c2.m13253b(jM61909a, fM61967h, list, list2, this.tileMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadialGradient)) {
            return false;
        }
        RadialGradient radialGradient = (RadialGradient) other;
        return Intrinsics.m123810e(this.colors, radialGradient.colors) && Intrinsics.m123810e(this.stops, radialGradient.stops) && C21061g.m61893j(this.center, radialGradient.center) && this.radius == radialGradient.radius && C3192k2.m13457f(this.tileMode, radialGradient.tileMode);
    }

    public int hashCode() {
        int iHashCode = this.colors.hashCode() * 31;
        List<Float> list = this.stops;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + C21061g.m61898o(this.center)) * 31) + Float.hashCode(this.radius)) * 31) + C3192k2.m13458g(this.tileMode);
    }

    @NotNull
    public String toString() {
        String str;
        String str2 = "";
        if (C21062h.m61911c(this.center)) {
            str = "center=" + ((Object) C21061g.m61903t(this.center)) + ", ";
        } else {
            str = "";
        }
        float f14 = this.radius;
        if (!Float.isInfinite(f14) && !Float.isNaN(f14)) {
            str2 = "radius=" + this.radius + ", ";
        }
        return "RadialGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + str2 + "tileMode=" + ((Object) C3192k2.m13459h(this.tileMode)) + ')';
    }
}
