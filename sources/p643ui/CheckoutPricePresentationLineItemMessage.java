package p643ui;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p587rx.InlinePriceLineText;
import p587rx.PriceLineHeading;
import p587rx.PriceLineText;

/* compiled from: CheckoutPricePresentationLineItemMessage.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lui/w;", "Lma/m0;", "", "__typename", "Lrx/ic;", "priceLineHeading", "Lrx/mc;", "priceLineText", "Lui/e;", "checkoutPriceLineBadge", "Lrx/u8;", "inlinePriceLineText", "<init>", "(Ljava/lang/String;Lrx/ic;Lrx/mc;Lui/e;Lrx/u8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lrx/ic;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/ic;", PhoneLaunchActivity.TAG, "Lrx/mc;", "()Lrx/mc;", "g", "Lui/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lui/e;", "h", "Lrx/u8;", "b", "()Lrx/u8;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ui.w, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CheckoutPricePresentationLineItemMessage implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PriceLineHeading priceLineHeading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PriceLineText priceLineText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final CheckoutPriceLineBadge checkoutPriceLineBadge;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final InlinePriceLineText inlinePriceLineText;

    public CheckoutPricePresentationLineItemMessage(@NotNull String __typename, PriceLineHeading c66452ic, PriceLineText c66516mc, CheckoutPriceLineBadge c75675e, InlinePriceLineText c66633u8) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.priceLineHeading = c66452ic;
        this.priceLineText = c66516mc;
        this.checkoutPriceLineBadge = c75675e;
        this.inlinePriceLineText = c66633u8;
    }

    /* renamed from: a, reason: from getter */
    public final CheckoutPriceLineBadge getCheckoutPriceLineBadge() {
        return this.checkoutPriceLineBadge;
    }

    /* renamed from: b, reason: from getter */
    public final InlinePriceLineText getInlinePriceLineText() {
        return this.inlinePriceLineText;
    }

    /* renamed from: c, reason: from getter */
    public final PriceLineHeading getPriceLineHeading() {
        return this.priceLineHeading;
    }

    /* renamed from: d, reason: from getter */
    public final PriceLineText getPriceLineText() {
        return this.priceLineText;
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
        if (!(other instanceof CheckoutPricePresentationLineItemMessage)) {
            return false;
        }
        CheckoutPricePresentationLineItemMessage checkoutPricePresentationLineItemMessage = (CheckoutPricePresentationLineItemMessage) other;
        return Intrinsics.m123810e(this.__typename, checkoutPricePresentationLineItemMessage.__typename) && Intrinsics.m123810e(this.priceLineHeading, checkoutPricePresentationLineItemMessage.priceLineHeading) && Intrinsics.m123810e(this.priceLineText, checkoutPricePresentationLineItemMessage.priceLineText) && Intrinsics.m123810e(this.checkoutPriceLineBadge, checkoutPricePresentationLineItemMessage.checkoutPriceLineBadge) && Intrinsics.m123810e(this.inlinePriceLineText, checkoutPricePresentationLineItemMessage.inlinePriceLineText);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        PriceLineHeading c66452ic = this.priceLineHeading;
        int iHashCode2 = (iHashCode + (c66452ic == null ? 0 : c66452ic.hashCode())) * 31;
        PriceLineText c66516mc = this.priceLineText;
        int iHashCode3 = (iHashCode2 + (c66516mc == null ? 0 : c66516mc.hashCode())) * 31;
        CheckoutPriceLineBadge c75675e = this.checkoutPriceLineBadge;
        int iHashCode4 = (iHashCode3 + (c75675e == null ? 0 : c75675e.hashCode())) * 31;
        InlinePriceLineText c66633u8 = this.inlinePriceLineText;
        return iHashCode4 + (c66633u8 != null ? c66633u8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckoutPricePresentationLineItemMessage(__typename=" + this.__typename + ", priceLineHeading=" + this.priceLineHeading + ", priceLineText=" + this.priceLineText + ", checkoutPriceLineBadge=" + this.checkoutPriceLineBadge + ", inlinePriceLineText=" + this.inlinePriceLineText + ")";
    }
}
