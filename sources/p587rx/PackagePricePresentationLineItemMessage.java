package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagePricePresentationLineItemMessage.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lrx/x9;", "Lma/m0;", "", "__typename", "Lrx/ic;", "priceLineHeading", "Lrx/a9;", "packagePriceLineText", "Lrx/ec;", "priceLineBadge", "Lrx/x8;", "packageInlinePriceLineText", "<init>", "(Ljava/lang/String;Lrx/ic;Lrx/a9;Lrx/ec;Lrx/x8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lrx/ic;", "()Lrx/ic;", PhoneLaunchActivity.TAG, "Lrx/a9;", "b", "()Lrx/a9;", "g", "Lrx/ec;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/ec;", "h", "Lrx/x8;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/x8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.x9, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PackagePricePresentationLineItemMessage implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PriceLineHeading priceLineHeading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PackagePriceLineText packagePriceLineText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PriceLineBadge priceLineBadge;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final PackageInlinePriceLineText packageInlinePriceLineText;

    public PackagePricePresentationLineItemMessage(@NotNull String __typename, PriceLineHeading c66452ic, PackagePriceLineText packagePriceLineText, PriceLineBadge c66388ec, PackageInlinePriceLineText c66678x8) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.priceLineHeading = c66452ic;
        this.packagePriceLineText = packagePriceLineText;
        this.priceLineBadge = c66388ec;
        this.packageInlinePriceLineText = c66678x8;
    }

    /* renamed from: a, reason: from getter */
    public final PackageInlinePriceLineText getPackageInlinePriceLineText() {
        return this.packageInlinePriceLineText;
    }

    /* renamed from: b, reason: from getter */
    public final PackagePriceLineText getPackagePriceLineText() {
        return this.packagePriceLineText;
    }

    /* renamed from: c, reason: from getter */
    public final PriceLineBadge getPriceLineBadge() {
        return this.priceLineBadge;
    }

    /* renamed from: d, reason: from getter */
    public final PriceLineHeading getPriceLineHeading() {
        return this.priceLineHeading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagePricePresentationLineItemMessage)) {
            return false;
        }
        PackagePricePresentationLineItemMessage packagePricePresentationLineItemMessage = (PackagePricePresentationLineItemMessage) other;
        return Intrinsics.m123810e(this.__typename, packagePricePresentationLineItemMessage.__typename) && Intrinsics.m123810e(this.priceLineHeading, packagePricePresentationLineItemMessage.priceLineHeading) && Intrinsics.m123810e(this.packagePriceLineText, packagePricePresentationLineItemMessage.packagePriceLineText) && Intrinsics.m123810e(this.priceLineBadge, packagePricePresentationLineItemMessage.priceLineBadge) && Intrinsics.m123810e(this.packageInlinePriceLineText, packagePricePresentationLineItemMessage.packageInlinePriceLineText);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        PriceLineHeading c66452ic = this.priceLineHeading;
        int iHashCode2 = (iHashCode + (c66452ic == null ? 0 : c66452ic.hashCode())) * 31;
        PackagePriceLineText packagePriceLineText = this.packagePriceLineText;
        int iHashCode3 = (iHashCode2 + (packagePriceLineText == null ? 0 : packagePriceLineText.hashCode())) * 31;
        PriceLineBadge c66388ec = this.priceLineBadge;
        int iHashCode4 = (iHashCode3 + (c66388ec == null ? 0 : c66388ec.hashCode())) * 31;
        PackageInlinePriceLineText c66678x8 = this.packageInlinePriceLineText;
        return iHashCode4 + (c66678x8 != null ? c66678x8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackagePricePresentationLineItemMessage(__typename=" + this.__typename + ", priceLineHeading=" + this.priceLineHeading + ", packagePriceLineText=" + this.packagePriceLineText + ", priceLineBadge=" + this.priceLineBadge + ", packageInlinePriceLineText=" + this.packageInlinePriceLineText + ")";
    }
}
