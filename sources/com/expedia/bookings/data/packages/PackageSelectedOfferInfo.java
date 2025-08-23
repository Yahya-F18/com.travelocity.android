package com.expedia.bookings.data.packages;

import com.expedia.bookings.data.packages.PackageOfferModel;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSelectedOfferInfo.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u000bHÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u0099\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010=\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010$\"\u0004\b%\u0010&R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010$\"\u0004\b'\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006B"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageSelectedOfferInfo;", "", "hotelId", "", "ratePlanCode", "roomTypeCode", "inventoryType", "hotelCheckInDate", "hotelCheckOutDate", "flightPIID", "isSplitTicketFlights", "", "isEvolable", "outboundFlightBaggageFeesUrl", "inboundFlightBaggageFeesUrl", "productOfferPriceStack", "Ljava/util/Stack;", "Lcom/expedia/bookings/data/packages/PackageOfferModel$PackagePrice;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/util/Stack;)V", "getHotelId", "()Ljava/lang/String;", "setHotelId", "(Ljava/lang/String;)V", "getRatePlanCode", "setRatePlanCode", "getRoomTypeCode", "setRoomTypeCode", "getInventoryType", "setInventoryType", "getHotelCheckInDate", "setHotelCheckInDate", "getHotelCheckOutDate", "setHotelCheckOutDate", "getFlightPIID", "setFlightPIID", "()Z", "setSplitTicketFlights", "(Z)V", "setEvolable", "getOutboundFlightBaggageFeesUrl", "setOutboundFlightBaggageFeesUrl", "getInboundFlightBaggageFeesUrl", "setInboundFlightBaggageFeesUrl", "getProductOfferPriceStack", "()Ljava/util/Stack;", "setProductOfferPriceStack", "(Ljava/util/Stack;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PackageSelectedOfferInfo {
    private String flightPIID;
    private String hotelCheckInDate;
    private String hotelCheckOutDate;
    private String hotelId;
    private String inboundFlightBaggageFeesUrl;
    private String inventoryType;
    private boolean isEvolable;
    private boolean isSplitTicketFlights;
    private String outboundFlightBaggageFeesUrl;

    @NotNull
    private Stack<PackageOfferModel.PackagePrice> productOfferPriceStack;
    private String ratePlanCode;
    private String roomTypeCode;

    public PackageSelectedOfferInfo() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, 4095, null);
    }

    public static /* synthetic */ PackageSelectedOfferInfo copy$default(PackageSelectedOfferInfo packageSelectedOfferInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z14, boolean z15, String str8, String str9, Stack stack, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packageSelectedOfferInfo.hotelId;
        }
        if ((i14 & 2) != 0) {
            str2 = packageSelectedOfferInfo.ratePlanCode;
        }
        if ((i14 & 4) != 0) {
            str3 = packageSelectedOfferInfo.roomTypeCode;
        }
        if ((i14 & 8) != 0) {
            str4 = packageSelectedOfferInfo.inventoryType;
        }
        if ((i14 & 16) != 0) {
            str5 = packageSelectedOfferInfo.hotelCheckInDate;
        }
        if ((i14 & 32) != 0) {
            str6 = packageSelectedOfferInfo.hotelCheckOutDate;
        }
        if ((i14 & 64) != 0) {
            str7 = packageSelectedOfferInfo.flightPIID;
        }
        if ((i14 & 128) != 0) {
            z14 = packageSelectedOfferInfo.isSplitTicketFlights;
        }
        if ((i14 & 256) != 0) {
            z15 = packageSelectedOfferInfo.isEvolable;
        }
        if ((i14 & 512) != 0) {
            str8 = packageSelectedOfferInfo.outboundFlightBaggageFeesUrl;
        }
        if ((i14 & 1024) != 0) {
            str9 = packageSelectedOfferInfo.inboundFlightBaggageFeesUrl;
        }
        if ((i14 & 2048) != 0) {
            stack = packageSelectedOfferInfo.productOfferPriceStack;
        }
        String str10 = str9;
        Stack stack2 = stack;
        boolean z16 = z15;
        String str11 = str8;
        String str12 = str7;
        boolean z17 = z14;
        String str13 = str5;
        String str14 = str6;
        return packageSelectedOfferInfo.copy(str, str2, str3, str4, str13, str14, str12, z17, z16, str11, str10, stack2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getOutboundFlightBaggageFeesUrl() {
        return this.outboundFlightBaggageFeesUrl;
    }

    /* renamed from: component11, reason: from getter */
    public final String getInboundFlightBaggageFeesUrl() {
        return this.inboundFlightBaggageFeesUrl;
    }

    @NotNull
    public final Stack<PackageOfferModel.PackagePrice> component12() {
        return this.productOfferPriceStack;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRatePlanCode() {
        return this.ratePlanCode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRoomTypeCode() {
        return this.roomTypeCode;
    }

    /* renamed from: component4, reason: from getter */
    public final String getInventoryType() {
        return this.inventoryType;
    }

    /* renamed from: component5, reason: from getter */
    public final String getHotelCheckInDate() {
        return this.hotelCheckInDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getHotelCheckOutDate() {
        return this.hotelCheckOutDate;
    }

    /* renamed from: component7, reason: from getter */
    public final String getFlightPIID() {
        return this.flightPIID;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsSplitTicketFlights() {
        return this.isSplitTicketFlights;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsEvolable() {
        return this.isEvolable;
    }

    @NotNull
    public final PackageSelectedOfferInfo copy(String hotelId, String ratePlanCode, String roomTypeCode, String inventoryType, String hotelCheckInDate, String hotelCheckOutDate, String flightPIID, boolean isSplitTicketFlights, boolean isEvolable, String outboundFlightBaggageFeesUrl, String inboundFlightBaggageFeesUrl, @NotNull Stack<PackageOfferModel.PackagePrice> productOfferPriceStack) {
        Intrinsics.checkNotNullParameter(productOfferPriceStack, "productOfferPriceStack");
        return new PackageSelectedOfferInfo(hotelId, ratePlanCode, roomTypeCode, inventoryType, hotelCheckInDate, hotelCheckOutDate, flightPIID, isSplitTicketFlights, isEvolable, outboundFlightBaggageFeesUrl, inboundFlightBaggageFeesUrl, productOfferPriceStack);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSelectedOfferInfo)) {
            return false;
        }
        PackageSelectedOfferInfo packageSelectedOfferInfo = (PackageSelectedOfferInfo) other;
        return Intrinsics.m123810e(this.hotelId, packageSelectedOfferInfo.hotelId) && Intrinsics.m123810e(this.ratePlanCode, packageSelectedOfferInfo.ratePlanCode) && Intrinsics.m123810e(this.roomTypeCode, packageSelectedOfferInfo.roomTypeCode) && Intrinsics.m123810e(this.inventoryType, packageSelectedOfferInfo.inventoryType) && Intrinsics.m123810e(this.hotelCheckInDate, packageSelectedOfferInfo.hotelCheckInDate) && Intrinsics.m123810e(this.hotelCheckOutDate, packageSelectedOfferInfo.hotelCheckOutDate) && Intrinsics.m123810e(this.flightPIID, packageSelectedOfferInfo.flightPIID) && this.isSplitTicketFlights == packageSelectedOfferInfo.isSplitTicketFlights && this.isEvolable == packageSelectedOfferInfo.isEvolable && Intrinsics.m123810e(this.outboundFlightBaggageFeesUrl, packageSelectedOfferInfo.outboundFlightBaggageFeesUrl) && Intrinsics.m123810e(this.inboundFlightBaggageFeesUrl, packageSelectedOfferInfo.inboundFlightBaggageFeesUrl) && Intrinsics.m123810e(this.productOfferPriceStack, packageSelectedOfferInfo.productOfferPriceStack);
    }

    public final String getFlightPIID() {
        return this.flightPIID;
    }

    public final String getHotelCheckInDate() {
        return this.hotelCheckInDate;
    }

    public final String getHotelCheckOutDate() {
        return this.hotelCheckOutDate;
    }

    public final String getHotelId() {
        return this.hotelId;
    }

    public final String getInboundFlightBaggageFeesUrl() {
        return this.inboundFlightBaggageFeesUrl;
    }

    public final String getInventoryType() {
        return this.inventoryType;
    }

    public final String getOutboundFlightBaggageFeesUrl() {
        return this.outboundFlightBaggageFeesUrl;
    }

    @NotNull
    public final Stack<PackageOfferModel.PackagePrice> getProductOfferPriceStack() {
        return this.productOfferPriceStack;
    }

    public final String getRatePlanCode() {
        return this.ratePlanCode;
    }

    public final String getRoomTypeCode() {
        return this.roomTypeCode;
    }

    public int hashCode() {
        String str = this.hotelId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ratePlanCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.roomTypeCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.inventoryType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.hotelCheckInDate;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hotelCheckOutDate;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.flightPIID;
        int iHashCode7 = (((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.isSplitTicketFlights)) * 31) + Boolean.hashCode(this.isEvolable)) * 31;
        String str8 = this.outboundFlightBaggageFeesUrl;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.inboundFlightBaggageFeesUrl;
        return ((iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.productOfferPriceStack.hashCode();
    }

    public final boolean isEvolable() {
        return this.isEvolable;
    }

    public final boolean isSplitTicketFlights() {
        return this.isSplitTicketFlights;
    }

    public final void setEvolable(boolean z14) {
        this.isEvolable = z14;
    }

    public final void setFlightPIID(String str) {
        this.flightPIID = str;
    }

    public final void setHotelCheckInDate(String str) {
        this.hotelCheckInDate = str;
    }

    public final void setHotelCheckOutDate(String str) {
        this.hotelCheckOutDate = str;
    }

    public final void setHotelId(String str) {
        this.hotelId = str;
    }

    public final void setInboundFlightBaggageFeesUrl(String str) {
        this.inboundFlightBaggageFeesUrl = str;
    }

    public final void setInventoryType(String str) {
        this.inventoryType = str;
    }

    public final void setOutboundFlightBaggageFeesUrl(String str) {
        this.outboundFlightBaggageFeesUrl = str;
    }

    public final void setProductOfferPriceStack(@NotNull Stack<PackageOfferModel.PackagePrice> stack) {
        Intrinsics.checkNotNullParameter(stack, "<set-?>");
        this.productOfferPriceStack = stack;
    }

    public final void setRatePlanCode(String str) {
        this.ratePlanCode = str;
    }

    public final void setRoomTypeCode(String str) {
        this.roomTypeCode = str;
    }

    public final void setSplitTicketFlights(boolean z14) {
        this.isSplitTicketFlights = z14;
    }

    @NotNull
    public String toString() {
        return "PackageSelectedOfferInfo(hotelId=" + this.hotelId + ", ratePlanCode=" + this.ratePlanCode + ", roomTypeCode=" + this.roomTypeCode + ", inventoryType=" + this.inventoryType + ", hotelCheckInDate=" + this.hotelCheckInDate + ", hotelCheckOutDate=" + this.hotelCheckOutDate + ", flightPIID=" + this.flightPIID + ", isSplitTicketFlights=" + this.isSplitTicketFlights + ", isEvolable=" + this.isEvolable + ", outboundFlightBaggageFeesUrl=" + this.outboundFlightBaggageFeesUrl + ", inboundFlightBaggageFeesUrl=" + this.inboundFlightBaggageFeesUrl + ", productOfferPriceStack=" + this.productOfferPriceStack + ")";
    }

    public PackageSelectedOfferInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z14, boolean z15, String str8, String str9, @NotNull Stack<PackageOfferModel.PackagePrice> productOfferPriceStack) {
        Intrinsics.checkNotNullParameter(productOfferPriceStack, "productOfferPriceStack");
        this.hotelId = str;
        this.ratePlanCode = str2;
        this.roomTypeCode = str3;
        this.inventoryType = str4;
        this.hotelCheckInDate = str5;
        this.hotelCheckOutDate = str6;
        this.flightPIID = str7;
        this.isSplitTicketFlights = z14;
        this.isEvolable = z15;
        this.outboundFlightBaggageFeesUrl = str8;
        this.inboundFlightBaggageFeesUrl = str9;
        this.productOfferPriceStack = productOfferPriceStack;
    }

    public /* synthetic */ PackageSelectedOfferInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z14, boolean z15, String str8, String str9, Stack stack, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6, (i14 & 64) != 0 ? null : str7, (i14 & 128) != 0 ? false : z14, (i14 & 256) == 0 ? z15 : false, (i14 & 512) != 0 ? null : str8, (i14 & 1024) == 0 ? str9 : null, (i14 & 2048) != 0 ? new Stack() : stack);
    }
}
