package com.expedia.bookings.data.hotels;

import com.expedia.bookings.data.hotels.HotelRate;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailSection.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003J]\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/PriceDetailSection;", "Ljava/io/Serializable;", "heading", "", "sectionHeading", "Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;", "items", "", "Lcom/expedia/bookings/data/hotels/PriceDetailItem;", "priceItems", "Lcom/expedia/bookings/data/hotels/PriceDetailItemV3;", "footer", "sectionFooter", "Lcom/expedia/bookings/data/hotels/SectionFooter;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/data/hotels/PriceDetailItem;Lcom/expedia/bookings/data/hotels/SectionFooter;)V", "getHeading", "()Ljava/lang/String;", "getSectionHeading", "()Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;", "getItems", "()Ljava/util/List;", "getPriceItems", "getFooter", "()Lcom/expedia/bookings/data/hotels/PriceDetailItem;", "getSectionFooter", "()Lcom/expedia/bookings/data/hotels/SectionFooter;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PriceDetailSection implements Serializable {
    private final PriceDetailItem footer;
    private final String heading;
    private final List<PriceDetailItem> items;
    private final List<PriceDetailItemV3> priceItems;
    private final SectionFooter sectionFooter;
    private final HotelRate.LodgingMessage sectionHeading;

    public PriceDetailSection(String str, HotelRate.LodgingMessage lodgingMessage, List<PriceDetailItem> list, List<PriceDetailItemV3> list2, PriceDetailItem priceDetailItem, SectionFooter sectionFooter) {
        this.heading = str;
        this.sectionHeading = lodgingMessage;
        this.items = list;
        this.priceItems = list2;
        this.footer = priceDetailItem;
        this.sectionFooter = sectionFooter;
    }

    public static /* synthetic */ PriceDetailSection copy$default(PriceDetailSection priceDetailSection, String str, HotelRate.LodgingMessage lodgingMessage, List list, List list2, PriceDetailItem priceDetailItem, SectionFooter sectionFooter, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceDetailSection.heading;
        }
        if ((i14 & 2) != 0) {
            lodgingMessage = priceDetailSection.sectionHeading;
        }
        if ((i14 & 4) != 0) {
            list = priceDetailSection.items;
        }
        if ((i14 & 8) != 0) {
            list2 = priceDetailSection.priceItems;
        }
        if ((i14 & 16) != 0) {
            priceDetailItem = priceDetailSection.footer;
        }
        if ((i14 & 32) != 0) {
            sectionFooter = priceDetailSection.sectionFooter;
        }
        PriceDetailItem priceDetailItem2 = priceDetailItem;
        SectionFooter sectionFooter2 = sectionFooter;
        return priceDetailSection.copy(str, lodgingMessage, list, list2, priceDetailItem2, sectionFooter2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component2, reason: from getter */
    public final HotelRate.LodgingMessage getSectionHeading() {
        return this.sectionHeading;
    }

    public final List<PriceDetailItem> component3() {
        return this.items;
    }

    public final List<PriceDetailItemV3> component4() {
        return this.priceItems;
    }

    /* renamed from: component5, reason: from getter */
    public final PriceDetailItem getFooter() {
        return this.footer;
    }

    /* renamed from: component6, reason: from getter */
    public final SectionFooter getSectionFooter() {
        return this.sectionFooter;
    }

    @NotNull
    public final PriceDetailSection copy(String heading, HotelRate.LodgingMessage sectionHeading, List<PriceDetailItem> items, List<PriceDetailItemV3> priceItems, PriceDetailItem footer, SectionFooter sectionFooter) {
        return new PriceDetailSection(heading, sectionHeading, items, priceItems, footer, sectionFooter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailSection)) {
            return false;
        }
        PriceDetailSection priceDetailSection = (PriceDetailSection) other;
        return Intrinsics.m123810e(this.heading, priceDetailSection.heading) && Intrinsics.m123810e(this.sectionHeading, priceDetailSection.sectionHeading) && Intrinsics.m123810e(this.items, priceDetailSection.items) && Intrinsics.m123810e(this.priceItems, priceDetailSection.priceItems) && Intrinsics.m123810e(this.footer, priceDetailSection.footer) && Intrinsics.m123810e(this.sectionFooter, priceDetailSection.sectionFooter);
    }

    public final PriceDetailItem getFooter() {
        return this.footer;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final List<PriceDetailItem> getItems() {
        return this.items;
    }

    public final List<PriceDetailItemV3> getPriceItems() {
        return this.priceItems;
    }

    public final SectionFooter getSectionFooter() {
        return this.sectionFooter;
    }

    public final HotelRate.LodgingMessage getSectionHeading() {
        return this.sectionHeading;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        HotelRate.LodgingMessage lodgingMessage = this.sectionHeading;
        int iHashCode2 = (iHashCode + (lodgingMessage == null ? 0 : lodgingMessage.hashCode())) * 31;
        List<PriceDetailItem> list = this.items;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<PriceDetailItemV3> list2 = this.priceItems;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PriceDetailItem priceDetailItem = this.footer;
        int iHashCode5 = (iHashCode4 + (priceDetailItem == null ? 0 : priceDetailItem.hashCode())) * 31;
        SectionFooter sectionFooter = this.sectionFooter;
        return iHashCode5 + (sectionFooter != null ? sectionFooter.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceDetailSection(heading=" + this.heading + ", sectionHeading=" + this.sectionHeading + ", items=" + this.items + ", priceItems=" + this.priceItems + ", footer=" + this.footer + ", sectionFooter=" + this.sectionFooter + ")";
    }
}
