package e43;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableLineText.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, m122960d2 = {"Le43/i0;", "", "", "primary", "Le43/l;", "additionalInfo", "Le43/g;", "priceAdditionalInfo", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "leadingGraphic", "<init>", "(Ljava/lang/CharSequence;Le43/l;Le43/g;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/CharSequence;", "d", "()Ljava/lang/CharSequence;", "b", "Le43/l;", "()Le43/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le43/g;", "()Le43/g;", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.i0, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PriceTableLineText {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CharSequence primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PriceTableAdditionInformation additionalInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PriceAdditionInformation priceAdditionalInfo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DrawableResource.ResIdHolder leadingGraphic;

    public PriceTableLineText(@NotNull CharSequence primary, PriceTableAdditionInformation c23966l, PriceAdditionInformation c23956g, DrawableResource.ResIdHolder resIdHolder) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        this.primary = primary;
        this.additionalInfo = c23966l;
        this.priceAdditionalInfo = c23956g;
        this.leadingGraphic = resIdHolder;
    }

    /* renamed from: a, reason: from getter */
    public final PriceTableAdditionInformation getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* renamed from: b, reason: from getter */
    public final DrawableResource.ResIdHolder getLeadingGraphic() {
        return this.leadingGraphic;
    }

    /* renamed from: c, reason: from getter */
    public final PriceAdditionInformation getPriceAdditionalInfo() {
        return this.priceAdditionalInfo;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final CharSequence getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceTableLineText)) {
            return false;
        }
        PriceTableLineText priceTableLineText = (PriceTableLineText) other;
        return Intrinsics.m123810e(this.primary, priceTableLineText.primary) && Intrinsics.m123810e(this.additionalInfo, priceTableLineText.additionalInfo) && Intrinsics.m123810e(this.priceAdditionalInfo, priceTableLineText.priceAdditionalInfo) && Intrinsics.m123810e(this.leadingGraphic, priceTableLineText.leadingGraphic);
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        PriceTableAdditionInformation c23966l = this.additionalInfo;
        int iHashCode2 = (iHashCode + (c23966l == null ? 0 : c23966l.hashCode())) * 31;
        PriceAdditionInformation c23956g = this.priceAdditionalInfo;
        int iHashCode3 = (iHashCode2 + (c23956g == null ? 0 : c23956g.hashCode())) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.leadingGraphic;
        return iHashCode3 + (resIdHolder != null ? resIdHolder.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.primary;
        return "PriceTableLineText(primary=" + ((Object) charSequence) + ", additionalInfo=" + this.additionalInfo + ", priceAdditionalInfo=" + this.priceAdditionalInfo + ", leadingGraphic=" + this.leadingGraphic + ")";
    }
}
