package com.expedia.bookings.data.cars;

import com.expedia.bookings.data.SuggestionV4;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CarSearchParamsForSaving.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00100\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010%Jx\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0011HÖ\u0001J\t\u00106\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/data/cars/CarSearchParamsForSaving;", "", "pickUpLocation", "Lcom/expedia/bookings/data/SuggestionV4;", "dropOffLocation", "pickUpDate", "Lorg/joda/time/LocalDate;", "dropOffDate", "pickUpTime", "", "dropOffTime", "dropOffLocationIsSameAsPickup", "", C20314k.a.f69542n, "Ljava/util/Locale;", "driverCheckboxEnabled", "driverAge", "", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Locale;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getPickUpLocation", "()Lcom/expedia/bookings/data/SuggestionV4;", "getDropOffLocation", "getPickUpDate", "()Lorg/joda/time/LocalDate;", "getDropOffDate", "getPickUpTime", "()Ljava/lang/String;", "getDropOffTime", "getDropOffLocationIsSameAsPickup", "()Z", "getLocale", "()Ljava/util/Locale;", "getDriverCheckboxEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDriverAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Locale;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/expedia/bookings/data/cars/CarSearchParamsForSaving;", "equals", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarSearchParamsForSaving {
    private final Integer driverAge;
    private final Boolean driverCheckboxEnabled;

    @NotNull
    private final LocalDate dropOffDate;

    @NotNull
    private final SuggestionV4 dropOffLocation;
    private final boolean dropOffLocationIsSameAsPickup;

    @NotNull
    private final String dropOffTime;
    private final Locale locale;

    @NotNull
    private final LocalDate pickUpDate;

    @NotNull
    private final SuggestionV4 pickUpLocation;

    @NotNull
    private final String pickUpTime;

    public CarSearchParamsForSaving(@NotNull SuggestionV4 pickUpLocation, @NotNull SuggestionV4 dropOffLocation, @NotNull LocalDate pickUpDate, @NotNull LocalDate dropOffDate, @NotNull String pickUpTime, @NotNull String dropOffTime, boolean z14, Locale locale, Boolean bool, Integer num) {
        Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
        Intrinsics.checkNotNullParameter(dropOffLocation, "dropOffLocation");
        Intrinsics.checkNotNullParameter(pickUpDate, "pickUpDate");
        Intrinsics.checkNotNullParameter(dropOffDate, "dropOffDate");
        Intrinsics.checkNotNullParameter(pickUpTime, "pickUpTime");
        Intrinsics.checkNotNullParameter(dropOffTime, "dropOffTime");
        this.pickUpLocation = pickUpLocation;
        this.dropOffLocation = dropOffLocation;
        this.pickUpDate = pickUpDate;
        this.dropOffDate = dropOffDate;
        this.pickUpTime = pickUpTime;
        this.dropOffTime = dropOffTime;
        this.dropOffLocationIsSameAsPickup = z14;
        this.locale = locale;
        this.driverCheckboxEnabled = bool;
        this.driverAge = num;
    }

    public static /* synthetic */ CarSearchParamsForSaving copy$default(CarSearchParamsForSaving carSearchParamsForSaving, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, LocalDate localDate, LocalDate localDate2, String str, String str2, boolean z14, Locale locale, Boolean bool, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            suggestionV4 = carSearchParamsForSaving.pickUpLocation;
        }
        if ((i14 & 2) != 0) {
            suggestionV42 = carSearchParamsForSaving.dropOffLocation;
        }
        if ((i14 & 4) != 0) {
            localDate = carSearchParamsForSaving.pickUpDate;
        }
        if ((i14 & 8) != 0) {
            localDate2 = carSearchParamsForSaving.dropOffDate;
        }
        if ((i14 & 16) != 0) {
            str = carSearchParamsForSaving.pickUpTime;
        }
        if ((i14 & 32) != 0) {
            str2 = carSearchParamsForSaving.dropOffTime;
        }
        if ((i14 & 64) != 0) {
            z14 = carSearchParamsForSaving.dropOffLocationIsSameAsPickup;
        }
        if ((i14 & 128) != 0) {
            locale = carSearchParamsForSaving.locale;
        }
        if ((i14 & 256) != 0) {
            bool = carSearchParamsForSaving.driverCheckboxEnabled;
        }
        if ((i14 & 512) != 0) {
            num = carSearchParamsForSaving.driverAge;
        }
        Boolean bool2 = bool;
        Integer num2 = num;
        boolean z15 = z14;
        Locale locale2 = locale;
        String str3 = str;
        String str4 = str2;
        return carSearchParamsForSaving.copy(suggestionV4, suggestionV42, localDate, localDate2, str3, str4, z15, locale2, bool2, num2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SuggestionV4 getPickUpLocation() {
        return this.pickUpLocation;
    }

    /* renamed from: component10, reason: from getter */
    public final Integer getDriverAge() {
        return this.driverAge;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SuggestionV4 getDropOffLocation() {
        return this.dropOffLocation;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final LocalDate getPickUpDate() {
        return this.pickUpDate;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final LocalDate getDropOffDate() {
        return this.dropOffDate;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getPickUpTime() {
        return this.pickUpTime;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getDropOffTime() {
        return this.dropOffTime;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getDropOffLocationIsSameAsPickup() {
        return this.dropOffLocationIsSameAsPickup;
    }

    /* renamed from: component8, reason: from getter */
    public final Locale getLocale() {
        return this.locale;
    }

    /* renamed from: component9, reason: from getter */
    public final Boolean getDriverCheckboxEnabled() {
        return this.driverCheckboxEnabled;
    }

    @NotNull
    public final CarSearchParamsForSaving copy(@NotNull SuggestionV4 pickUpLocation, @NotNull SuggestionV4 dropOffLocation, @NotNull LocalDate pickUpDate, @NotNull LocalDate dropOffDate, @NotNull String pickUpTime, @NotNull String dropOffTime, boolean dropOffLocationIsSameAsPickup, Locale locale, Boolean driverCheckboxEnabled, Integer driverAge) {
        Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
        Intrinsics.checkNotNullParameter(dropOffLocation, "dropOffLocation");
        Intrinsics.checkNotNullParameter(pickUpDate, "pickUpDate");
        Intrinsics.checkNotNullParameter(dropOffDate, "dropOffDate");
        Intrinsics.checkNotNullParameter(pickUpTime, "pickUpTime");
        Intrinsics.checkNotNullParameter(dropOffTime, "dropOffTime");
        return new CarSearchParamsForSaving(pickUpLocation, dropOffLocation, pickUpDate, dropOffDate, pickUpTime, dropOffTime, dropOffLocationIsSameAsPickup, locale, driverCheckboxEnabled, driverAge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarSearchParamsForSaving)) {
            return false;
        }
        CarSearchParamsForSaving carSearchParamsForSaving = (CarSearchParamsForSaving) other;
        return Intrinsics.m123810e(this.pickUpLocation, carSearchParamsForSaving.pickUpLocation) && Intrinsics.m123810e(this.dropOffLocation, carSearchParamsForSaving.dropOffLocation) && Intrinsics.m123810e(this.pickUpDate, carSearchParamsForSaving.pickUpDate) && Intrinsics.m123810e(this.dropOffDate, carSearchParamsForSaving.dropOffDate) && Intrinsics.m123810e(this.pickUpTime, carSearchParamsForSaving.pickUpTime) && Intrinsics.m123810e(this.dropOffTime, carSearchParamsForSaving.dropOffTime) && this.dropOffLocationIsSameAsPickup == carSearchParamsForSaving.dropOffLocationIsSameAsPickup && Intrinsics.m123810e(this.locale, carSearchParamsForSaving.locale) && Intrinsics.m123810e(this.driverCheckboxEnabled, carSearchParamsForSaving.driverCheckboxEnabled) && Intrinsics.m123810e(this.driverAge, carSearchParamsForSaving.driverAge);
    }

    public final Integer getDriverAge() {
        return this.driverAge;
    }

    public final Boolean getDriverCheckboxEnabled() {
        return this.driverCheckboxEnabled;
    }

    @NotNull
    public final LocalDate getDropOffDate() {
        return this.dropOffDate;
    }

    @NotNull
    public final SuggestionV4 getDropOffLocation() {
        return this.dropOffLocation;
    }

    public final boolean getDropOffLocationIsSameAsPickup() {
        return this.dropOffLocationIsSameAsPickup;
    }

    @NotNull
    public final String getDropOffTime() {
        return this.dropOffTime;
    }

    public final Locale getLocale() {
        return this.locale;
    }

    @NotNull
    public final LocalDate getPickUpDate() {
        return this.pickUpDate;
    }

    @NotNull
    public final SuggestionV4 getPickUpLocation() {
        return this.pickUpLocation;
    }

    @NotNull
    public final String getPickUpTime() {
        return this.pickUpTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.pickUpLocation.hashCode() * 31) + this.dropOffLocation.hashCode()) * 31) + this.pickUpDate.hashCode()) * 31) + this.dropOffDate.hashCode()) * 31) + this.pickUpTime.hashCode()) * 31) + this.dropOffTime.hashCode()) * 31) + Boolean.hashCode(this.dropOffLocationIsSameAsPickup)) * 31;
        Locale locale = this.locale;
        int iHashCode2 = (iHashCode + (locale == null ? 0 : locale.hashCode())) * 31;
        Boolean bool = this.driverCheckboxEnabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.driverAge;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarSearchParamsForSaving(pickUpLocation=" + this.pickUpLocation + ", dropOffLocation=" + this.dropOffLocation + ", pickUpDate=" + this.pickUpDate + ", dropOffDate=" + this.dropOffDate + ", pickUpTime=" + this.pickUpTime + ", dropOffTime=" + this.dropOffTime + ", dropOffLocationIsSameAsPickup=" + this.dropOffLocationIsSameAsPickup + ", locale=" + this.locale + ", driverCheckboxEnabled=" + this.driverCheckboxEnabled + ", driverAge=" + this.driverAge + ")";
    }
}
