package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageFee.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/BaggageFeeInfo;", "", "charges", "", "Lcom/expedia/bookings/itin/tripstore/data/BaggageCharge;", "chargesHeading", "", "disclaimerMessage", "visitAirlineText", "airlineUrl", "Lcom/expedia/bookings/itin/tripstore/data/BaggageInfoAirlineUrl;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/BaggageInfoAirlineUrl;)V", "getCharges", "()Ljava/util/List;", "getChargesHeading", "()Ljava/lang/String;", "getDisclaimerMessage", "getVisitAirlineText", "getAirlineUrl", "()Lcom/expedia/bookings/itin/tripstore/data/BaggageInfoAirlineUrl;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BaggageFeeInfo {

    @InterfaceC55851c("airlineURL")
    private final BaggageInfoAirlineUrl airlineUrl;
    private final List<BaggageCharge> charges;
    private final String chargesHeading;
    private final String disclaimerMessage;
    private final String visitAirlineText;

    public BaggageFeeInfo(List<BaggageCharge> list, String str, String str2, String str3, BaggageInfoAirlineUrl baggageInfoAirlineUrl) {
        this.charges = list;
        this.chargesHeading = str;
        this.disclaimerMessage = str2;
        this.visitAirlineText = str3;
        this.airlineUrl = baggageInfoAirlineUrl;
    }

    public static /* synthetic */ BaggageFeeInfo copy$default(BaggageFeeInfo baggageFeeInfo, List list, String str, String str2, String str3, BaggageInfoAirlineUrl baggageInfoAirlineUrl, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = baggageFeeInfo.charges;
        }
        if ((i14 & 2) != 0) {
            str = baggageFeeInfo.chargesHeading;
        }
        if ((i14 & 4) != 0) {
            str2 = baggageFeeInfo.disclaimerMessage;
        }
        if ((i14 & 8) != 0) {
            str3 = baggageFeeInfo.visitAirlineText;
        }
        if ((i14 & 16) != 0) {
            baggageInfoAirlineUrl = baggageFeeInfo.airlineUrl;
        }
        BaggageInfoAirlineUrl baggageInfoAirlineUrl2 = baggageInfoAirlineUrl;
        String str4 = str2;
        return baggageFeeInfo.copy(list, str, str4, str3, baggageInfoAirlineUrl2);
    }

    public final List<BaggageCharge> component1() {
        return this.charges;
    }

    /* renamed from: component2, reason: from getter */
    public final String getChargesHeading() {
        return this.chargesHeading;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDisclaimerMessage() {
        return this.disclaimerMessage;
    }

    /* renamed from: component4, reason: from getter */
    public final String getVisitAirlineText() {
        return this.visitAirlineText;
    }

    /* renamed from: component5, reason: from getter */
    public final BaggageInfoAirlineUrl getAirlineUrl() {
        return this.airlineUrl;
    }

    @NotNull
    public final BaggageFeeInfo copy(List<BaggageCharge> charges, String chargesHeading, String disclaimerMessage, String visitAirlineText, BaggageInfoAirlineUrl airlineUrl) {
        return new BaggageFeeInfo(charges, chargesHeading, disclaimerMessage, visitAirlineText, airlineUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaggageFeeInfo)) {
            return false;
        }
        BaggageFeeInfo baggageFeeInfo = (BaggageFeeInfo) other;
        return Intrinsics.m123810e(this.charges, baggageFeeInfo.charges) && Intrinsics.m123810e(this.chargesHeading, baggageFeeInfo.chargesHeading) && Intrinsics.m123810e(this.disclaimerMessage, baggageFeeInfo.disclaimerMessage) && Intrinsics.m123810e(this.visitAirlineText, baggageFeeInfo.visitAirlineText) && Intrinsics.m123810e(this.airlineUrl, baggageFeeInfo.airlineUrl);
    }

    public final BaggageInfoAirlineUrl getAirlineUrl() {
        return this.airlineUrl;
    }

    public final List<BaggageCharge> getCharges() {
        return this.charges;
    }

    public final String getChargesHeading() {
        return this.chargesHeading;
    }

    public final String getDisclaimerMessage() {
        return this.disclaimerMessage;
    }

    public final String getVisitAirlineText() {
        return this.visitAirlineText;
    }

    public int hashCode() {
        List<BaggageCharge> list = this.charges;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.chargesHeading;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.disclaimerMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.visitAirlineText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        BaggageInfoAirlineUrl baggageInfoAirlineUrl = this.airlineUrl;
        return iHashCode4 + (baggageInfoAirlineUrl != null ? baggageInfoAirlineUrl.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BaggageFeeInfo(charges=" + this.charges + ", chargesHeading=" + this.chargesHeading + ", disclaimerMessage=" + this.disclaimerMessage + ", visitAirlineText=" + this.visitAirlineText + ", airlineUrl=" + this.airlineUrl + ")";
    }
}
