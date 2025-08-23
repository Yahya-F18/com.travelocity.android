package com.expedia.bookings.data.hotels;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.data.hotels.HotelRate;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailSection.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/PriceDetailItemV3;", "Ljava/io/Serializable;", "title", "Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;", "subTitle", "", AppsFlyerConstants.PRICE, "<init>", "(Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;Ljava/util/List;Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;)V", "getTitle", "()Lcom/expedia/bookings/data/hotels/HotelRate$LodgingMessage;", "getSubTitle", "()Ljava/util/List;", "getPrice", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PriceDetailItemV3 implements Serializable {

    @NotNull
    private final HotelRate.LodgingMessage price;
    private final List<HotelRate.LodgingMessage> subTitle;
    private final HotelRate.LodgingMessage title;

    /* JADX WARN: Multi-variable type inference failed */
    public PriceDetailItemV3(HotelRate.LodgingMessage lodgingMessage, List<? extends HotelRate.LodgingMessage> list, @NotNull HotelRate.LodgingMessage price) {
        Intrinsics.checkNotNullParameter(price, "price");
        this.title = lodgingMessage;
        this.subTitle = list;
        this.price = price;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PriceDetailItemV3 copy$default(PriceDetailItemV3 priceDetailItemV3, HotelRate.LodgingMessage lodgingMessage, List list, HotelRate.LodgingMessage lodgingMessage2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            lodgingMessage = priceDetailItemV3.title;
        }
        if ((i14 & 2) != 0) {
            list = priceDetailItemV3.subTitle;
        }
        if ((i14 & 4) != 0) {
            lodgingMessage2 = priceDetailItemV3.price;
        }
        return priceDetailItemV3.copy(lodgingMessage, list, lodgingMessage2);
    }

    /* renamed from: component1, reason: from getter */
    public final HotelRate.LodgingMessage getTitle() {
        return this.title;
    }

    public final List<HotelRate.LodgingMessage> component2() {
        return this.subTitle;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final HotelRate.LodgingMessage getPrice() {
        return this.price;
    }

    @NotNull
    public final PriceDetailItemV3 copy(HotelRate.LodgingMessage title, List<? extends HotelRate.LodgingMessage> subTitle, @NotNull HotelRate.LodgingMessage price) {
        Intrinsics.checkNotNullParameter(price, "price");
        return new PriceDetailItemV3(title, subTitle, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailItemV3)) {
            return false;
        }
        PriceDetailItemV3 priceDetailItemV3 = (PriceDetailItemV3) other;
        return Intrinsics.m123810e(this.title, priceDetailItemV3.title) && Intrinsics.m123810e(this.subTitle, priceDetailItemV3.subTitle) && Intrinsics.m123810e(this.price, priceDetailItemV3.price);
    }

    @NotNull
    public final HotelRate.LodgingMessage getPrice() {
        return this.price;
    }

    public final List<HotelRate.LodgingMessage> getSubTitle() {
        return this.subTitle;
    }

    public final HotelRate.LodgingMessage getTitle() {
        return this.title;
    }

    public int hashCode() {
        HotelRate.LodgingMessage lodgingMessage = this.title;
        int iHashCode = (lodgingMessage == null ? 0 : lodgingMessage.hashCode()) * 31;
        List<HotelRate.LodgingMessage> list = this.subTitle;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.price.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceDetailItemV3(title=" + this.title + ", subTitle=" + this.subTitle + ", price=" + this.price + ")";
    }
}
