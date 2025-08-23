package w93;

import androidx.compose.p019ui.graphics.AbstractC3179h1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DashedBorderCheckout.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lw93/d;", "", "Landroidx/compose/ui/graphics/h1;", "outline", "insetOutline", "<init>", "(Landroidx/compose/ui/graphics/h1;Landroidx/compose/ui/graphics/h1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/graphics/h1;", "b", "()Landroidx/compose/ui/graphics/h1;", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: w93.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class DashedBorderOutlines {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC3179h1 outline;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AbstractC3179h1 insetOutline;

    public DashedBorderOutlines(@NotNull AbstractC3179h1 outline, AbstractC3179h1 abstractC3179h1) {
        Intrinsics.checkNotNullParameter(outline, "outline");
        this.outline = outline;
        this.insetOutline = abstractC3179h1;
    }

    /* renamed from: a, reason: from getter */
    public final AbstractC3179h1 getInsetOutline() {
        return this.insetOutline;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC3179h1 getOutline() {
        return this.outline;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashedBorderOutlines)) {
            return false;
        }
        DashedBorderOutlines dashedBorderOutlines = (DashedBorderOutlines) other;
        return Intrinsics.m123810e(this.outline, dashedBorderOutlines.outline) && Intrinsics.m123810e(this.insetOutline, dashedBorderOutlines.insetOutline);
    }

    public int hashCode() {
        int iHashCode = this.outline.hashCode() * 31;
        AbstractC3179h1 abstractC3179h1 = this.insetOutline;
        return iHashCode + (abstractC3179h1 == null ? 0 : abstractC3179h1.hashCode());
    }

    @NotNull
    public String toString() {
        return "DashedBorderOutlines(outline=" + this.outline + ", insetOutline=" + this.insetOutline + ")";
    }
}
