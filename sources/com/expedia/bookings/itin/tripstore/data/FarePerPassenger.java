package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\\\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/FarePerPassenger;", "", "passengerIndex", "", "passengerTypeCodeLocalized", "", "baseFormatted", "taxesFormatted", "totalFormatted", "ancillaryFees", "", "Lcom/expedia/bookings/itin/tripstore/data/AncillaryFees;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPassengerIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPassengerTypeCodeLocalized", "()Ljava/lang/String;", "getBaseFormatted", "getTaxesFormatted", "getTotalFormatted", "getAncillaryFees", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/itin/tripstore/data/FarePerPassenger;", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FarePerPassenger {
    private final List<AncillaryFees> ancillaryFees;
    private final String baseFormatted;
    private final Integer passengerIndex;
    private final String passengerTypeCodeLocalized;
    private final String taxesFormatted;
    private final String totalFormatted;

    public FarePerPassenger(Integer num, String str, String str2, String str3, String str4, List<AncillaryFees> list) {
        this.passengerIndex = num;
        this.passengerTypeCodeLocalized = str;
        this.baseFormatted = str2;
        this.taxesFormatted = str3;
        this.totalFormatted = str4;
        this.ancillaryFees = list;
    }

    public static /* synthetic */ FarePerPassenger copy$default(FarePerPassenger farePerPassenger, Integer num, String str, String str2, String str3, String str4, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = farePerPassenger.passengerIndex;
        }
        if ((i14 & 2) != 0) {
            str = farePerPassenger.passengerTypeCodeLocalized;
        }
        if ((i14 & 4) != 0) {
            str2 = farePerPassenger.baseFormatted;
        }
        if ((i14 & 8) != 0) {
            str3 = farePerPassenger.taxesFormatted;
        }
        if ((i14 & 16) != 0) {
            str4 = farePerPassenger.totalFormatted;
        }
        if ((i14 & 32) != 0) {
            list = farePerPassenger.ancillaryFees;
        }
        String str5 = str4;
        List list2 = list;
        return farePerPassenger.copy(num, str, str2, str3, str5, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getPassengerIndex() {
        return this.passengerIndex;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPassengerTypeCodeLocalized() {
        return this.passengerTypeCodeLocalized;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBaseFormatted() {
        return this.baseFormatted;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTaxesFormatted() {
        return this.taxesFormatted;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTotalFormatted() {
        return this.totalFormatted;
    }

    public final List<AncillaryFees> component6() {
        return this.ancillaryFees;
    }

    @NotNull
    public final FarePerPassenger copy(Integer passengerIndex, String passengerTypeCodeLocalized, String baseFormatted, String taxesFormatted, String totalFormatted, List<AncillaryFees> ancillaryFees) {
        return new FarePerPassenger(passengerIndex, passengerTypeCodeLocalized, baseFormatted, taxesFormatted, totalFormatted, ancillaryFees);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FarePerPassenger)) {
            return false;
        }
        FarePerPassenger farePerPassenger = (FarePerPassenger) other;
        return Intrinsics.m123810e(this.passengerIndex, farePerPassenger.passengerIndex) && Intrinsics.m123810e(this.passengerTypeCodeLocalized, farePerPassenger.passengerTypeCodeLocalized) && Intrinsics.m123810e(this.baseFormatted, farePerPassenger.baseFormatted) && Intrinsics.m123810e(this.taxesFormatted, farePerPassenger.taxesFormatted) && Intrinsics.m123810e(this.totalFormatted, farePerPassenger.totalFormatted) && Intrinsics.m123810e(this.ancillaryFees, farePerPassenger.ancillaryFees);
    }

    public final List<AncillaryFees> getAncillaryFees() {
        return this.ancillaryFees;
    }

    public final String getBaseFormatted() {
        return this.baseFormatted;
    }

    public final Integer getPassengerIndex() {
        return this.passengerIndex;
    }

    public final String getPassengerTypeCodeLocalized() {
        return this.passengerTypeCodeLocalized;
    }

    public final String getTaxesFormatted() {
        return this.taxesFormatted;
    }

    public final String getTotalFormatted() {
        return this.totalFormatted;
    }

    public int hashCode() {
        Integer num = this.passengerIndex;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.passengerTypeCodeLocalized;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.baseFormatted;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.taxesFormatted;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.totalFormatted;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<AncillaryFees> list = this.ancillaryFees;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FarePerPassenger(passengerIndex=" + this.passengerIndex + ", passengerTypeCodeLocalized=" + this.passengerTypeCodeLocalized + ", baseFormatted=" + this.baseFormatted + ", taxesFormatted=" + this.taxesFormatted + ", totalFormatted=" + this.totalFormatted + ", ancillaryFees=" + this.ancillaryFees + ")";
    }
}
