package com.expedia.bookings.data.cars;

import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.SuggestionV4;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.Hours;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* compiled from: CarSearchParams.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001+B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010)H\u0096\u0002J\b\u0010*\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/data/cars/CarSearchParams;", "Lcom/expedia/bookings/data/BaseSearchParams;", "pickUpLocation", "Lcom/expedia/bookings/data/SuggestionV4;", "dropOffLocation", "pickUpDate", "Lorg/joda/time/LocalDate;", "dropOffDate", "pickUpTime", "", "dropOffTime", "dropOffLocationIsSameAsPickup", "", C20314k.a.f69542n, "Ljava/util/Locale;", "driverCheckboxEnabled", "driverAge", "", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Locale;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getPickUpLocation", "()Lcom/expedia/bookings/data/SuggestionV4;", "getDropOffLocation", "getPickUpDate", "()Lorg/joda/time/LocalDate;", "getDropOffDate", "getPickUpTime", "()Ljava/lang/String;", "getDropOffTime", "getDropOffLocationIsSameAsPickup", "()Z", "getLocale", "()Ljava/util/Locale;", "getDriverCheckboxEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDriverAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "equals", "other", "", "hashCode", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarSearchParams extends BaseSearchParams {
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

    /* compiled from: CarSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\tJ\u0015\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010-J\u0015\u0010'\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010.J\b\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020\u001cH\u0016J\b\u00102\u001a\u00020\u001cH\u0016J\u0006\u00103\u001a\u00020\u001cJ\b\u00104\u001a\u00020\u001cH\u0016J\u0006\u00105\u001a\u00020\u001cJ\u0006\u00106\u001a\u00020\u001cJ\u001c\u00107\u001a\u00020\u001c2\b\u00108\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u000109H\u0002R\u001a\u0010\f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010'\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/data/cars/CarSearchParams$Builder;", "Lcom/expedia/bookings/data/BaseSearchParams$Builder;", "maxStay", "", "maxRange", "startingTime", "", "pat", "loc", "Ljava/util/Locale;", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/Locale;)V", "pickUpTime", "getPickUpTime", "()Ljava/lang/String;", "setPickUpTime", "(Ljava/lang/String;)V", "dropOffTime", "getDropOffTime", "setDropOffTime", "pattern", "getPattern", C20314k.a.f69542n, "getLocale", "()Ljava/util/Locale;", "setLocale", "(Ljava/util/Locale;)V", "dropOffLocationIsSameAsPickup", "", "getDropOffLocationIsSameAsPickup", "()Z", "setDropOffLocationIsSameAsPickup", "(Z)V", "driverCheckboxEnabled", "getDriverCheckboxEnabled", "()Ljava/lang/Boolean;", "setDriverCheckboxEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "driverAge", "getDriverAge", "()Ljava/lang/Integer;", "setDriverAge", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "(Ljava/lang/Boolean;)Lcom/expedia/bookings/data/cars/CarSearchParams$Builder;", "(Ljava/lang/Integer;)Lcom/expedia/bookings/data/cars/CarSearchParams$Builder;", "build", "Lcom/expedia/bookings/data/cars/CarSearchParams;", "areRequiredParamsFilled", "hasValidDateDuration", "hasValidTimeRange", "isOriginSameAsDestination", "hasValidAgeRange", "hasDriverAge", "hasTwoHoursGap", "pickUpDate", "Lorg/joda/time/LocalDate;", "dropOffDate", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder extends BaseSearchParams.Builder {
        private Integer driverAge;
        private Boolean driverCheckboxEnabled;
        private boolean dropOffLocationIsSameAsPickup;

        @NotNull
        private String dropOffTime;
        private Locale locale;

        @NotNull
        private final String pattern;

        @NotNull
        private String pickUpTime;

        public /* synthetic */ Builder(int i14, int i15, String str, String str2, Locale locale, int i16, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, i15, str, str2, (i16 & 16) != 0 ? Locale.getDefault() : locale);
        }

        private final boolean hasTwoHoursGap(LocalDate pickUpDate, LocalDate dropOffDate) {
            DateTimeFormatter dateTimeFormatterWithLocale;
            try {
                dateTimeFormatterWithLocale = DateTimeFormat.forPattern(this.pattern).withLocale(this.locale);
            } catch (Exception unused) {
            }
            return Hours.hoursBetween(DateTime.parse(this.pickUpTime, dateTimeFormatterWithLocale).withDate(pickUpDate), DateTime.parse(this.dropOffTime, dateTimeFormatterWithLocale).withDate(dropOffDate)).getHours() >= 2;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean areRequiredParamsFilled() {
            return hasOriginLocation() && hasValidDateDuration() && hasValidTimeRange();
        }

        @NotNull
        public final Builder driverAge(Integer driverAge) {
            this.driverAge = driverAge;
            return this;
        }

        @NotNull
        public final Builder driverCheckboxEnabled(Boolean driverCheckboxEnabled) {
            this.driverCheckboxEnabled = driverCheckboxEnabled;
            return this;
        }

        @NotNull
        public final Builder dropOffLocationIsSameAsPickup(boolean dropOffLocationIsSameAsPickup) {
            this.dropOffLocationIsSameAsPickup = dropOffLocationIsSameAsPickup;
            return this;
        }

        @NotNull
        public final Builder dropOffTime(@NotNull String dropOffTime) {
            Intrinsics.checkNotNullParameter(dropOffTime, "dropOffTime");
            this.dropOffTime = dropOffTime;
            return this;
        }

        public final Integer getDriverAge() {
            return this.driverAge;
        }

        public final Boolean getDriverCheckboxEnabled() {
            return this.driverCheckboxEnabled;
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
        public final String getPattern() {
            return this.pattern;
        }

        @NotNull
        public final String getPickUpTime() {
            return this.pickUpTime;
        }

        public final boolean hasDriverAge() {
            return this.driverAge != null;
        }

        public final boolean hasValidAgeRange() {
            int iIntValue;
            Boolean bool = this.driverCheckboxEnabled;
            if (bool == null) {
                return false;
            }
            if (bool.booleanValue()) {
                return true;
            }
            Integer num = this.driverAge;
            return num != null && (iIntValue = num.intValue()) >= 18 && iIntValue <= 99;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean hasValidDateDuration() {
            return hasStart() && hasEnd();
        }

        public final boolean hasValidTimeRange() {
            if (hasStart() && hasEnd()) {
                return hasTwoHoursGap(getStartDate(), getEndDate());
            }
            return true;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean isOriginSameAsDestination() {
            String str;
            SuggestionV4.HierarchyInfo hierarchyInfo;
            SuggestionV4.Airport airport;
            String str2;
            SuggestionV4.HierarchyInfo hierarchyInfo2;
            SuggestionV4.Airport airport2;
            SuggestionV4 originLocation = getOriginLocation();
            String str3 = "";
            if (originLocation == null || (hierarchyInfo2 = originLocation.hierarchyInfo) == null || (airport2 = hierarchyInfo2.airport) == null || (str = airport2.airportCode) == null) {
                str = "";
            }
            SuggestionV4 destinationLocation = getDestinationLocation();
            if (destinationLocation != null && (hierarchyInfo = destinationLocation.hierarchyInfo) != null && (airport = hierarchyInfo.airport) != null && (str2 = airport.airportCode) != null) {
                str3 = str2;
            }
            return str.equals(str3);
        }

        @NotNull
        public final Builder locale(Locale locale) {
            this.locale = locale;
            return this;
        }

        @NotNull
        public final Builder pickUpTime(@NotNull String pickUpTime) {
            Intrinsics.checkNotNullParameter(pickUpTime, "pickUpTime");
            this.pickUpTime = pickUpTime;
            return this;
        }

        public final void setDriverAge(Integer num) {
            this.driverAge = num;
        }

        public final void setDriverCheckboxEnabled(Boolean bool) {
            this.driverCheckboxEnabled = bool;
        }

        public final void setDropOffLocationIsSameAsPickup(boolean z14) {
            this.dropOffLocationIsSameAsPickup = z14;
        }

        public final void setDropOffTime(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.dropOffTime = str;
        }

        public final void setLocale(Locale locale) {
            this.locale = locale;
        }

        public final void setPickUpTime(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.pickUpTime = str;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(int i14, int i15, @NotNull String startingTime, @NotNull String pat, @NotNull Locale loc) {
            super(i14, i15);
            Intrinsics.checkNotNullParameter(startingTime, "startingTime");
            Intrinsics.checkNotNullParameter(pat, "pat");
            Intrinsics.checkNotNullParameter(loc, "loc");
            this.pickUpTime = startingTime;
            this.dropOffTime = startingTime;
            this.pattern = pat;
            this.locale = loc;
            this.dropOffLocationIsSameAsPickup = true;
            this.driverCheckboxEnabled = Boolean.TRUE;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        @NotNull
        public CarSearchParams build() {
            SuggestionV4 destinationLocation;
            SuggestionV4 originLocation = getOriginLocation();
            if (originLocation == null) {
                throw new IllegalArgumentException();
            }
            SuggestionV4 suggestionV4 = (this.dropOffLocationIsSameAsPickup || (destinationLocation = getDestinationLocation()) == null) ? originLocation : destinationLocation;
            LocalDate startDate = getStartDate();
            if (startDate == null) {
                throw new IllegalArgumentException();
            }
            LocalDate endDate = getEndDate();
            if (endDate != null) {
                return new CarSearchParams(originLocation, suggestionV4, startDate, endDate, this.pickUpTime, this.dropOffTime, this.dropOffLocationIsSameAsPickup, this.locale, this.driverCheckboxEnabled, this.driverAge);
            }
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarSearchParams(@NotNull SuggestionV4 pickUpLocation, @NotNull SuggestionV4 dropOffLocation, @NotNull LocalDate pickUpDate, @NotNull LocalDate dropOffDate, @NotNull String pickUpTime, @NotNull String dropOffTime, boolean z14, Locale locale, Boolean bool, Integer num) {
        super(pickUpLocation, dropOffLocation, 0, C41063f.m123527n(), pickUpDate, dropOffDate);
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

    public boolean equals(Object other) {
        if (!(other instanceof CarSearchParams)) {
            return false;
        }
        CarSearchParams carSearchParams = (CarSearchParams) other;
        return Intrinsics.m123810e(this.pickUpLocation, carSearchParams.pickUpLocation) && Intrinsics.m123810e(this.dropOffLocation, carSearchParams.dropOffLocation) && Intrinsics.m123810e(this.pickUpDate, carSearchParams.pickUpDate) && Intrinsics.m123810e(this.dropOffDate, carSearchParams.dropOffDate) && Intrinsics.m123810e(this.pickUpTime, carSearchParams.pickUpTime) && Intrinsics.m123810e(this.dropOffTime, carSearchParams.dropOffTime) && this.dropOffLocationIsSameAsPickup == carSearchParams.dropOffLocationIsSameAsPickup && Intrinsics.m123810e(this.driverCheckboxEnabled, carSearchParams.driverCheckboxEnabled) && Intrinsics.m123810e(this.driverAge, carSearchParams.driverAge) && Intrinsics.m123810e(this.locale, carSearchParams.locale);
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
        int iHashCode2 = (iHashCode + (locale != null ? locale.hashCode() : 0)) * 31;
        Boolean bool = this.driverCheckboxEnabled;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this.driverAge;
        return iHashCode3 + (num != null ? num.intValue() : 0);
    }
}
