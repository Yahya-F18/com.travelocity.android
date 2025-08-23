package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u008d\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Passengers;", "", "fullName", "", "phoneNumbers", "", "Lcom/expedia/bookings/itin/tripstore/data/PhoneNumbers;", "emailAddress", "ticketNumbers", "TSARedressNumber", "TSAKnownTravelerNumber", "frequentFlyerPlans", "Lcom/expedia/bookings/itin/tripstore/data/FrequentFlyerPlans;", "specialAssistanceOptions", "typeCode", "Lcom/expedia/bookings/itin/tripstore/data/PassengerCategory;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/PassengerCategory;)V", "getFullName", "()Ljava/lang/String;", "getPhoneNumbers", "()Ljava/util/List;", "getEmailAddress", "getTicketNumbers", "getTSARedressNumber", "getTSAKnownTravelerNumber", "getFrequentFlyerPlans", "getSpecialAssistanceOptions", "getTypeCode", "()Lcom/expedia/bookings/itin/tripstore/data/PassengerCategory;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Passengers {
    private final String TSAKnownTravelerNumber;
    private final String TSARedressNumber;
    private final String emailAddress;
    private final List<FrequentFlyerPlans> frequentFlyerPlans;
    private final String fullName;
    private final List<PhoneNumbers> phoneNumbers;
    private final List<String> specialAssistanceOptions;
    private final List<String> ticketNumbers;
    private final PassengerCategory typeCode;

    public Passengers(String str, List<PhoneNumbers> list, String str2, List<String> list2, String str3, String str4, List<FrequentFlyerPlans> list3, List<String> list4, PassengerCategory passengerCategory) {
        this.fullName = str;
        this.phoneNumbers = list;
        this.emailAddress = str2;
        this.ticketNumbers = list2;
        this.TSARedressNumber = str3;
        this.TSAKnownTravelerNumber = str4;
        this.frequentFlyerPlans = list3;
        this.specialAssistanceOptions = list4;
        this.typeCode = passengerCategory;
    }

    public static /* synthetic */ Passengers copy$default(Passengers passengers, String str, List list, String str2, List list2, String str3, String str4, List list3, List list4, PassengerCategory passengerCategory, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = passengers.fullName;
        }
        if ((i14 & 2) != 0) {
            list = passengers.phoneNumbers;
        }
        if ((i14 & 4) != 0) {
            str2 = passengers.emailAddress;
        }
        if ((i14 & 8) != 0) {
            list2 = passengers.ticketNumbers;
        }
        if ((i14 & 16) != 0) {
            str3 = passengers.TSARedressNumber;
        }
        if ((i14 & 32) != 0) {
            str4 = passengers.TSAKnownTravelerNumber;
        }
        if ((i14 & 64) != 0) {
            list3 = passengers.frequentFlyerPlans;
        }
        if ((i14 & 128) != 0) {
            list4 = passengers.specialAssistanceOptions;
        }
        if ((i14 & 256) != 0) {
            passengerCategory = passengers.typeCode;
        }
        List list5 = list4;
        PassengerCategory passengerCategory2 = passengerCategory;
        String str5 = str4;
        List list6 = list3;
        String str6 = str3;
        String str7 = str2;
        return passengers.copy(str, list, str7, list2, str6, str5, list6, list5, passengerCategory2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    public final List<PhoneNumbers> component2() {
        return this.phoneNumbers;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final List<String> component4() {
        return this.ticketNumbers;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTSARedressNumber() {
        return this.TSARedressNumber;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTSAKnownTravelerNumber() {
        return this.TSAKnownTravelerNumber;
    }

    public final List<FrequentFlyerPlans> component7() {
        return this.frequentFlyerPlans;
    }

    public final List<String> component8() {
        return this.specialAssistanceOptions;
    }

    /* renamed from: component9, reason: from getter */
    public final PassengerCategory getTypeCode() {
        return this.typeCode;
    }

    @NotNull
    public final Passengers copy(String fullName, List<PhoneNumbers> phoneNumbers, String emailAddress, List<String> ticketNumbers, String TSARedressNumber, String TSAKnownTravelerNumber, List<FrequentFlyerPlans> frequentFlyerPlans, List<String> specialAssistanceOptions, PassengerCategory typeCode) {
        return new Passengers(fullName, phoneNumbers, emailAddress, ticketNumbers, TSARedressNumber, TSAKnownTravelerNumber, frequentFlyerPlans, specialAssistanceOptions, typeCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Passengers)) {
            return false;
        }
        Passengers passengers = (Passengers) other;
        return Intrinsics.m123810e(this.fullName, passengers.fullName) && Intrinsics.m123810e(this.phoneNumbers, passengers.phoneNumbers) && Intrinsics.m123810e(this.emailAddress, passengers.emailAddress) && Intrinsics.m123810e(this.ticketNumbers, passengers.ticketNumbers) && Intrinsics.m123810e(this.TSARedressNumber, passengers.TSARedressNumber) && Intrinsics.m123810e(this.TSAKnownTravelerNumber, passengers.TSAKnownTravelerNumber) && Intrinsics.m123810e(this.frequentFlyerPlans, passengers.frequentFlyerPlans) && Intrinsics.m123810e(this.specialAssistanceOptions, passengers.specialAssistanceOptions) && this.typeCode == passengers.typeCode;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final List<FrequentFlyerPlans> getFrequentFlyerPlans() {
        return this.frequentFlyerPlans;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final List<PhoneNumbers> getPhoneNumbers() {
        return this.phoneNumbers;
    }

    public final List<String> getSpecialAssistanceOptions() {
        return this.specialAssistanceOptions;
    }

    public final String getTSAKnownTravelerNumber() {
        return this.TSAKnownTravelerNumber;
    }

    public final String getTSARedressNumber() {
        return this.TSARedressNumber;
    }

    public final List<String> getTicketNumbers() {
        return this.ticketNumbers;
    }

    public final PassengerCategory getTypeCode() {
        return this.typeCode;
    }

    public int hashCode() {
        String str = this.fullName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PhoneNumbers> list = this.phoneNumbers;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.emailAddress;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.ticketNumbers;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.TSARedressNumber;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.TSAKnownTravelerNumber;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<FrequentFlyerPlans> list3 = this.frequentFlyerPlans;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.specialAssistanceOptions;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        PassengerCategory passengerCategory = this.typeCode;
        return iHashCode8 + (passengerCategory != null ? passengerCategory.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Passengers(fullName=" + this.fullName + ", phoneNumbers=" + this.phoneNumbers + ", emailAddress=" + this.emailAddress + ", ticketNumbers=" + this.ticketNumbers + ", TSARedressNumber=" + this.TSARedressNumber + ", TSAKnownTravelerNumber=" + this.TSAKnownTravelerNumber + ", frequentFlyerPlans=" + this.frequentFlyerPlans + ", specialAssistanceOptions=" + this.specialAssistanceOptions + ", typeCode=" + this.typeCode + ")";
    }
}
