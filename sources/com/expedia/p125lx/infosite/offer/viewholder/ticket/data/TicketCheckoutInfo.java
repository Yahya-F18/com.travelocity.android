package com.expedia.p125lx.infosite.offer.viewholder.ticket.data;

import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityOffer;
import p707wk.ActivityOfferTicketType;

/* compiled from: TicketCheckoutInfo.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJX\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\u0018J\u001a\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0012R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0018R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010-\u001a\u0004\b/\u0010\u001a¨\u00060"}, m122960d2 = {"Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TicketCheckoutInfo;", "", "Lwk/f5;", "selectedOffer", "", "Lwk/p5;", "Lwk/p5$b;", "selectedTickets", "Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TotalPrice;", "totalPrice", "", "totalSelectedTicketCount", "", "hotelPickup", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "<init>", "(Lwk/f5;Ljava/util/Map;Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TotalPrice;IZZ)V", "component1", "()Lwk/f5;", "component2", "()Ljava/util/Map;", "component3", "()Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TotalPrice;", "component4", "()I", "component5", "()Z", "component6", "copy", "(Lwk/f5;Ljava/util/Map;Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TotalPrice;IZZ)Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TicketCheckoutInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Lwk/f5;", "getSelectedOffer", "Ljava/util/Map;", "getSelectedTickets", "Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TotalPrice;", "getTotalPrice", "I", "getTotalSelectedTicketCount", "Z", "getHotelPickup", "getShopWithPoints", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TicketCheckoutInfo {
    public static final int $stable = 8;
    private final boolean hotelPickup;

    @NotNull
    private final ActivityOffer selectedOffer;

    @NotNull
    private final Map<ActivityOfferTicketType, ActivityOfferTicketType.Price> selectedTickets;
    private final boolean shopWithPoints;

    @NotNull
    private final TotalPrice totalPrice;
    private final int totalSelectedTicketCount;

    public TicketCheckoutInfo(@NotNull ActivityOffer selectedOffer, @NotNull Map<ActivityOfferTicketType, ActivityOfferTicketType.Price> selectedTickets, @NotNull TotalPrice totalPrice, int i14, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(selectedOffer, "selectedOffer");
        Intrinsics.checkNotNullParameter(selectedTickets, "selectedTickets");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        this.selectedOffer = selectedOffer;
        this.selectedTickets = selectedTickets;
        this.totalPrice = totalPrice;
        this.totalSelectedTicketCount = i14;
        this.hotelPickup = z14;
        this.shopWithPoints = z15;
    }

    public static /* synthetic */ TicketCheckoutInfo copy$default(TicketCheckoutInfo ticketCheckoutInfo, ActivityOffer activityOffer, Map map, TotalPrice totalPrice, int i14, boolean z14, boolean z15, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            activityOffer = ticketCheckoutInfo.selectedOffer;
        }
        if ((i15 & 2) != 0) {
            map = ticketCheckoutInfo.selectedTickets;
        }
        if ((i15 & 4) != 0) {
            totalPrice = ticketCheckoutInfo.totalPrice;
        }
        if ((i15 & 8) != 0) {
            i14 = ticketCheckoutInfo.totalSelectedTicketCount;
        }
        if ((i15 & 16) != 0) {
            z14 = ticketCheckoutInfo.hotelPickup;
        }
        if ((i15 & 32) != 0) {
            z15 = ticketCheckoutInfo.shopWithPoints;
        }
        boolean z16 = z14;
        boolean z17 = z15;
        return ticketCheckoutInfo.copy(activityOffer, map, totalPrice, i14, z16, z17);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ActivityOffer getSelectedOffer() {
        return this.selectedOffer;
    }

    @NotNull
    public final Map<ActivityOfferTicketType, ActivityOfferTicketType.Price> component2() {
        return this.selectedTickets;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final TotalPrice getTotalPrice() {
        return this.totalPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalSelectedTicketCount() {
        return this.totalSelectedTicketCount;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getHotelPickup() {
        return this.hotelPickup;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    @NotNull
    public final TicketCheckoutInfo copy(@NotNull ActivityOffer selectedOffer, @NotNull Map<ActivityOfferTicketType, ActivityOfferTicketType.Price> selectedTickets, @NotNull TotalPrice totalPrice, int totalSelectedTicketCount, boolean hotelPickup, boolean shopWithPoints) {
        Intrinsics.checkNotNullParameter(selectedOffer, "selectedOffer");
        Intrinsics.checkNotNullParameter(selectedTickets, "selectedTickets");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        return new TicketCheckoutInfo(selectedOffer, selectedTickets, totalPrice, totalSelectedTicketCount, hotelPickup, shopWithPoints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketCheckoutInfo)) {
            return false;
        }
        TicketCheckoutInfo ticketCheckoutInfo = (TicketCheckoutInfo) other;
        return Intrinsics.m123810e(this.selectedOffer, ticketCheckoutInfo.selectedOffer) && Intrinsics.m123810e(this.selectedTickets, ticketCheckoutInfo.selectedTickets) && Intrinsics.m123810e(this.totalPrice, ticketCheckoutInfo.totalPrice) && this.totalSelectedTicketCount == ticketCheckoutInfo.totalSelectedTicketCount && this.hotelPickup == ticketCheckoutInfo.hotelPickup && this.shopWithPoints == ticketCheckoutInfo.shopWithPoints;
    }

    public final boolean getHotelPickup() {
        return this.hotelPickup;
    }

    @NotNull
    public final ActivityOffer getSelectedOffer() {
        return this.selectedOffer;
    }

    @NotNull
    public final Map<ActivityOfferTicketType, ActivityOfferTicketType.Price> getSelectedTickets() {
        return this.selectedTickets;
    }

    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    @NotNull
    public final TotalPrice getTotalPrice() {
        return this.totalPrice;
    }

    public final int getTotalSelectedTicketCount() {
        return this.totalSelectedTicketCount;
    }

    public int hashCode() {
        return (((((((((this.selectedOffer.hashCode() * 31) + this.selectedTickets.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + Integer.hashCode(this.totalSelectedTicketCount)) * 31) + Boolean.hashCode(this.hotelPickup)) * 31) + Boolean.hashCode(this.shopWithPoints);
    }

    @NotNull
    public String toString() {
        return "TicketCheckoutInfo(selectedOffer=" + this.selectedOffer + ", selectedTickets=" + this.selectedTickets + ", totalPrice=" + this.totalPrice + ", totalSelectedTicketCount=" + this.totalSelectedTicketCount + ", hotelPickup=" + this.hotelPickup + ", shopWithPoints=" + this.shopWithPoints + ")";
    }

    public /* synthetic */ TicketCheckoutInfo(ActivityOffer activityOffer, Map map, TotalPrice totalPrice, int i14, boolean z14, boolean z15, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(activityOffer, map, totalPrice, i14, (i15 & 16) != 0 ? false : z14, (i15 & 32) != 0 ? false : z15);
    }
}
