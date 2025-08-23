package com.expedia.bookings.data.hotels;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetails.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/PriceDetails;", "", "priceLinkTitle", "", "lineItems", "", "Lcom/expedia/bookings/data/hotels/PriceDetailsLineItem;", "totalItems", "header", "footer", "Lcom/expedia/bookings/data/hotels/Footer;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/Footer;)V", "getPriceLinkTitle", "()Ljava/lang/String;", "getLineItems", "()Ljava/util/List;", "getTotalItems", "getHeader", "getFooter", "()Lcom/expedia/bookings/data/hotels/Footer;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PriceDetails {

    @NotNull
    private final Footer footer;
    private final String header;
    private final List<PriceDetailsLineItem> lineItems;
    private final String priceLinkTitle;
    private final List<PriceDetailsLineItem> totalItems;

    public PriceDetails(String str, List<PriceDetailsLineItem> list, List<PriceDetailsLineItem> list2, String str2, @NotNull Footer footer) {
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.priceLinkTitle = str;
        this.lineItems = list;
        this.totalItems = list2;
        this.header = str2;
        this.footer = footer;
    }

    public static /* synthetic */ PriceDetails copy$default(PriceDetails priceDetails, String str, List list, List list2, String str2, Footer footer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceDetails.priceLinkTitle;
        }
        if ((i14 & 2) != 0) {
            list = priceDetails.lineItems;
        }
        if ((i14 & 4) != 0) {
            list2 = priceDetails.totalItems;
        }
        if ((i14 & 8) != 0) {
            str2 = priceDetails.header;
        }
        if ((i14 & 16) != 0) {
            footer = priceDetails.footer;
        }
        Footer footer2 = footer;
        List list3 = list2;
        return priceDetails.copy(str, list, list3, str2, footer2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPriceLinkTitle() {
        return this.priceLinkTitle;
    }

    public final List<PriceDetailsLineItem> component2() {
        return this.lineItems;
    }

    public final List<PriceDetailsLineItem> component3() {
        return this.totalItems;
    }

    /* renamed from: component4, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    @NotNull
    public final PriceDetails copy(String priceLinkTitle, List<PriceDetailsLineItem> lineItems, List<PriceDetailsLineItem> totalItems, String header, @NotNull Footer footer) {
        Intrinsics.checkNotNullParameter(footer, "footer");
        return new PriceDetails(priceLinkTitle, lineItems, totalItems, header, footer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetails)) {
            return false;
        }
        PriceDetails priceDetails = (PriceDetails) other;
        return Intrinsics.m123810e(this.priceLinkTitle, priceDetails.priceLinkTitle) && Intrinsics.m123810e(this.lineItems, priceDetails.lineItems) && Intrinsics.m123810e(this.totalItems, priceDetails.totalItems) && Intrinsics.m123810e(this.header, priceDetails.header) && Intrinsics.m123810e(this.footer, priceDetails.footer);
    }

    @NotNull
    public final Footer getFooter() {
        return this.footer;
    }

    public final String getHeader() {
        return this.header;
    }

    public final List<PriceDetailsLineItem> getLineItems() {
        return this.lineItems;
    }

    public final String getPriceLinkTitle() {
        return this.priceLinkTitle;
    }

    public final List<PriceDetailsLineItem> getTotalItems() {
        return this.totalItems;
    }

    public int hashCode() {
        String str = this.priceLinkTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PriceDetailsLineItem> list = this.lineItems;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PriceDetailsLineItem> list2 = this.totalItems;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.header;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.footer.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceDetails(priceLinkTitle=" + this.priceLinkTitle + ", lineItems=" + this.lineItems + ", totalItems=" + this.totalItems + ", header=" + this.header + ", footer=" + this.footer + ")";
    }

    public /* synthetic */ PriceDetails(String str, List list, List list2, String str2, Footer footer, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : list2, str2, footer);
    }
}
