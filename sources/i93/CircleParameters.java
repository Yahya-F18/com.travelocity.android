package i93;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSTeamStepIndicatorBrandColorVertical.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m122960d2 = {"Li93/a;", "", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/Color;", "color", "<init>", "(FJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", "J", "()J", "air-app-excellence_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: i93.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CircleParameters {

    /* renamed from: c */
    public static final int f128568c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float radius;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long color;

    public /* synthetic */ CircleParameters(float f14, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, j14);
    }

    /* renamed from: a, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* renamed from: b, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircleParameters)) {
            return false;
        }
        CircleParameters circleParameters = (CircleParameters) other;
        return C42759h.m134764r(this.radius, circleParameters.radius) && Color.m13122p(this.color, circleParameters.color);
    }

    public int hashCode() {
        return (C42759h.m134765t(this.radius) * 31) + Color.m13128v(this.color);
    }

    @NotNull
    public String toString() {
        return "CircleParameters(radius=" + C42759h.m134766u(this.radius) + ", color=" + Color.m13129w(this.color) + ")";
    }

    public CircleParameters(float f14, long j14) {
        this.radius = f14;
        this.color = j14;
    }
}
