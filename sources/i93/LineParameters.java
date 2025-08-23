package i93;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSTeamStepIndicatorBrandColorVertical.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, m122960d2 = {"Li93/i;", "", "Ll2/h;", "strokeWidth", "Landroidx/compose/ui/graphics/b0;", "brush", "startX", "", "startY", "<init>", "(FLandroidx/compose/ui/graphics/b0;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "d", "()F", "b", "Landroidx/compose/ui/graphics/b0;", "()Landroidx/compose/ui/graphics/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "air-app-excellence_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: i93.i, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class LineParameters {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float strokeWidth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC3154b0 brush;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float startX;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float startY;

    public /* synthetic */ LineParameters(float f14, AbstractC3154b0 abstractC3154b0, float f15, float f16, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, abstractC3154b0, f15, f16);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC3154b0 getBrush() {
        return this.brush;
    }

    /* renamed from: b, reason: from getter */
    public final float getStartX() {
        return this.startX;
    }

    /* renamed from: c, reason: from getter */
    public final float getStartY() {
        return this.startY;
    }

    /* renamed from: d, reason: from getter */
    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LineParameters)) {
            return false;
        }
        LineParameters lineParameters = (LineParameters) other;
        return C42759h.m134764r(this.strokeWidth, lineParameters.strokeWidth) && Intrinsics.m123810e(this.brush, lineParameters.brush) && C42759h.m134764r(this.startX, lineParameters.startX) && Float.compare(this.startY, lineParameters.startY) == 0;
    }

    public int hashCode() {
        return (((((C42759h.m134765t(this.strokeWidth) * 31) + this.brush.hashCode()) * 31) + C42759h.m134765t(this.startX)) * 31) + Float.hashCode(this.startY);
    }

    @NotNull
    public String toString() {
        return "LineParameters(strokeWidth=" + C42759h.m134766u(this.strokeWidth) + ", brush=" + this.brush + ", startX=" + C42759h.m134766u(this.startX) + ", startY=" + this.startY + ")";
    }

    public LineParameters(float f14, AbstractC3154b0 brush, float f15, float f16) {
        Intrinsics.checkNotNullParameter(brush, "brush");
        this.strokeWidth = f14;
        this.brush = brush;
        this.startX = f15;
        this.startY = f16;
    }
}
