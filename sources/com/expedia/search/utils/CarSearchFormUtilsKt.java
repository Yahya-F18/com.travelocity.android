package com.expedia.search.utils;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.cars.CarSearchParams;
import com.expedia.bookings.extensions.HotelGraphQLSearchExtensionsKt;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.utils.StringExtKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CarRentalLocationInput;
import md0.CarSearchCriteriaInput;
import md0.DateTimeInput;
import md0.PrimaryCarCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;

/* compiled from: CarSearchFormUtils.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aC\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/cars/CarSearchParams;", "", "pattern", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "firebaseCrashlyticsLogger", "Lmd0/fy;", "toSearchCriteriaInput", "(Lcom/expedia/bookings/data/cars/CarSearchParams;Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)Lmd0/fy;", "", "driverAge", "Lmd0/t93;", "getDriverAgeCriteria", "(I)Lmd0/t93;", "Lcom/expedia/bookings/data/SuggestionV4;", "location", "Lmd0/vx;", "convertSuggestion2CarRentalLocationInput", "(Lcom/expedia/bookings/data/SuggestionV4;)Lmd0/vx;", "Lorg/joda/time/LocalDate;", "date", "time", "Ljava/util/Locale;", C20314k.a.f69542n, "Lmd0/oc0;", "mergeDateAndTime", "(Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)Lmd0/oc0;", "search_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CarSearchFormUtilsKt {
    public static final CarRentalLocationInput convertSuggestion2CarRentalLocationInput(SuggestionV4 suggestionV4) {
        if (suggestionV4 == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        SuggestionV4.RegionNames regionNames = suggestionV4.regionNames;
        String anyAvailableName = regionNames != null ? regionNames.getAnyAvailableName() : null;
        if (anyAvailableName == null) {
            anyAvailableName = "";
        }
        return new CarRentalLocationInput(null, companion.m146519c(HotelGraphQLSearchExtensionsKt.toCoordinatesInput(suggestionV4)), null, null, companion.m146519c(suggestionV4.gaiaId), companion.m146519c(StringExtKt.nullIfBlank(anyAvailableName)), 13, null);
    }

    @NotNull
    public static final SelectedValueInput getDriverAgeCriteria(int i14) {
        return new SelectedValueInput("age", String.valueOf(i14));
    }

    private static final DateTimeInput mergeDateAndTime(LocalDate localDate, String str, String str2, Locale locale, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        if (localDate != null && str != null) {
            try {
                DateTime dateTime = DateTimeFormat.forPattern(str2).withLocale(locale).parseDateTime(str);
                return new DateTimeInput(localDate.getDayOfMonth(), dateTime.getHourOfDay(), dateTime.getMinuteOfHour(), localDate.getMonthOfYear(), dateTime.getSecondOfMinute(), localDate.getYear());
            } catch (Exception e14) {
                if (firebaseCrashlyticsLogger != null) {
                    firebaseCrashlyticsLogger.logException(e14);
                }
            }
        }
        return null;
    }

    public static /* synthetic */ DateTimeInput mergeDateAndTime$default(LocalDate localDate, String str, String str2, Locale locale, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            firebaseCrashlyticsLogger = null;
        }
        return mergeDateAndTime(localDate, str, str2, locale, firebaseCrashlyticsLogger);
    }

    public static final CarSearchCriteriaInput toSearchCriteriaInput(CarSearchParams carSearchParams, @NotNull String pattern, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (carSearchParams == null) {
            return null;
        }
        CarRentalLocationInput carRentalLocationInputConvertSuggestion2CarRentalLocationInput = convertSuggestion2CarRentalLocationInput(carSearchParams.getPickUpLocation());
        DateTimeInput dateTimeInputMergeDateAndTime = mergeDateAndTime(carSearchParams.getPickUpDate(), carSearchParams.getPickUpTime(), pattern, carSearchParams.getLocale(), firebaseCrashlyticsLogger);
        DateTimeInput dateTimeInputMergeDateAndTime2 = mergeDateAndTime(carSearchParams.getDropOffDate(), carSearchParams.getDropOffTime(), pattern, carSearchParams.getLocale(), firebaseCrashlyticsLogger);
        if (carRentalLocationInputConvertSuggestion2CarRentalLocationInput == null || dateTimeInputMergeDateAndTime == null || dateTimeInputMergeDateAndTime2 == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        PrimaryCarCriteriaInput primaryCarCriteriaInput = new PrimaryCarCriteriaInput(dateTimeInputMergeDateAndTime2, companion.m146519c(convertSuggestion2CarRentalLocationInput(carSearchParams.getDropOffLocation())), dateTimeInputMergeDateAndTime, carRentalLocationInputConvertSuggestion2CarRentalLocationInput);
        Integer driverAge = carSearchParams.getDriverAge();
        return new CarSearchCriteriaInput(primaryCarCriteriaInput, companion.m146519c(driverAge != null ? new ShoppingSearchCriteriaInput(null, null, null, null, companion.m146518b(C41062e.m123518e(getDriverAgeCriteria(driverAge.intValue()))), 15, null) : null));
    }

    public static /* synthetic */ CarSearchCriteriaInput toSearchCriteriaInput$default(CarSearchParams carSearchParams, String str, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            firebaseCrashlyticsLogger = null;
        }
        return toSearchCriteriaInput(carSearchParams, str, firebaseCrashlyticsLogger);
    }
}
