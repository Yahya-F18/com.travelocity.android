package sf3;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: CircleParameters.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lsf3/a;", "", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "Lsf3/h;", "stroke", "<init>", "(FJLsf3/h;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", "J", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsf3/h;", "()Lsf3/h;", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sf3.a, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class CircleParameters {

    /* renamed from: d */
    public static final int f275108d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float radius;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long backgroundColor;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final StrokeParameters stroke;

    public /* synthetic */ CircleParameters(float f14, long j14, StrokeParameters strokeParameters, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, j14, strokeParameters);
    }

    /* renamed from: a, reason: from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    /* renamed from: b, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    /* renamed from: c, reason: from getter */
    public final StrokeParameters getStroke() {
        return this.stroke;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircleParameters)) {
            return false;
        }
        CircleParameters circleParameters = (CircleParameters) other;
        return C42759h.m134764r(this.radius, circleParameters.radius) && Color.m13122p(this.backgroundColor, circleParameters.backgroundColor) && Intrinsics.m123810e(this.stroke, circleParameters.stroke);
    }

    public int hashCode() {
        int iM134765t = ((C42759h.m134765t(this.radius) * 31) + Color.m13128v(this.backgroundColor)) * 31;
        StrokeParameters strokeParameters = this.stroke;
        return iM134765t + (strokeParameters == null ? 0 : strokeParameters.hashCode());
    }

    @NotNull
    public String toString() {
        return "CircleParameters(radius=" + C42759h.m134766u(this.radius) + ", backgroundColor=" + Color.m13129w(this.backgroundColor) + ", stroke=" + this.stroke + ")";
    }

    public CircleParameters(float f14, long j14, StrokeParameters strokeParameters) {
        this.radius = f14;
        this.backgroundColor = j14;
        this.stroke = strokeParameters;
    }
}
