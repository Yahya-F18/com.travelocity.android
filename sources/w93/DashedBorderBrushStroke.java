package w93;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p226f1.Stroke;

/* compiled from: DashedBorderCheckout.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lw93/a;", "", "Landroidx/compose/ui/graphics/b0;", "brush", "Lf1/k;", "stroke", "<init>", "(Landroidx/compose/ui/graphics/b0;Lf1/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/graphics/b0;", "()Landroidx/compose/ui/graphics/b0;", "b", "Lf1/k;", "()Lf1/k;", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: w93.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class DashedBorderBrushStroke {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC3154b0 brush;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Stroke stroke;

    public DashedBorderBrushStroke(@NotNull AbstractC3154b0 brush, @NotNull Stroke stroke) {
        Intrinsics.checkNotNullParameter(brush, "brush");
        Intrinsics.checkNotNullParameter(stroke, "stroke");
        this.brush = brush;
        this.stroke = stroke;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC3154b0 getBrush() {
        return this.brush;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Stroke getStroke() {
        return this.stroke;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashedBorderBrushStroke)) {
            return false;
        }
        DashedBorderBrushStroke dashedBorderBrushStroke = (DashedBorderBrushStroke) other;
        return Intrinsics.m123810e(this.brush, dashedBorderBrushStroke.brush) && Intrinsics.m123810e(this.stroke, dashedBorderBrushStroke.stroke);
    }

    public int hashCode() {
        return (this.brush.hashCode() * 31) + this.stroke.hashCode();
    }

    @NotNull
    public String toString() {
        return "DashedBorderBrushStroke(brush=" + this.brush + ", stroke=" + this.stroke + ")";
    }
}
