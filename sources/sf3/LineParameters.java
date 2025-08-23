package sf3;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: LineParameters.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsf3/f;", "", "Ll2/h;", "strokeWidth", "Landroidx/compose/ui/graphics/b0;", "brush", "<init>", "(FLandroidx/compose/ui/graphics/b0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", "Landroidx/compose/ui/graphics/b0;", "()Landroidx/compose/ui/graphics/b0;", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sf3.f, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class LineParameters {

    /* renamed from: c */
    public static final int f275123c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float strokeWidth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC3154b0 brush;

    public /* synthetic */ LineParameters(float f14, AbstractC3154b0 abstractC3154b0, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, abstractC3154b0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC3154b0 getBrush() {
        return this.brush;
    }

    /* renamed from: b, reason: from getter */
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
        return C42759h.m134764r(this.strokeWidth, lineParameters.strokeWidth) && Intrinsics.m123810e(this.brush, lineParameters.brush);
    }

    public int hashCode() {
        return (C42759h.m134765t(this.strokeWidth) * 31) + this.brush.hashCode();
    }

    @NotNull
    public String toString() {
        return "LineParameters(strokeWidth=" + C42759h.m134766u(this.strokeWidth) + ", brush=" + this.brush + ")";
    }

    public LineParameters(float f14, AbstractC3154b0 brush) {
        Intrinsics.checkNotNullParameter(brush, "brush");
        this.strokeWidth = f14;
        this.brush = brush;
    }
}
