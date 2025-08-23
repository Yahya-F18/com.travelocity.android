package com.expedia.cars.data;

import android.net.Uri;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.cars.CarSearchParams;
import com.expedia.bookings.data.cars.LatLong;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.cars.utils.StringExtensionsKt;
import com.expedia.cars.utils.TimeFormattersKt;
import com.google.android.gms.maps.model.LatLng;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.LocalTime;
import org.joda.time.format.DateTimeFormat;

/* compiled from: CarSearchParamsData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u001a\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u001c\u0010\u0007\u001a\u00020\b*\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002\u001a\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u00022\u0006\u0010\f\u001a\u00020\r\u001a\n\u0010\u000e\u001a\u00020\u000f*\u00020\u0010\u001a\n\u0010\u000e\u001a\u00020\u000f*\u00020\u0011\u001a\n\u0010\u0012\u001a\u00020\u0013*\u00020\u000b¨\u0006\u0014"}, m122960d2 = {"toLocalDate", "Lorg/joda/time/LocalDate;", "", "format", "isSilent", "", "tryAllDateFormats", "toLocalTime", "Lorg/joda/time/LocalTime;", "localIdentifier", "getDataFromUrl", "Lcom/expedia/cars/data/CarSearchParamsData;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "toLatLng", "Lcom/google/android/gms/maps/model/LatLng;", "Lcom/expedia/bookings/data/cars/LatLong;", "Lcom/expedia/bookings/data/SuggestionV4$LatLng;", "toCarSearchParams", "Lcom/expedia/bookings/data/cars/CarSearchParams;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarSearchParamsDataKt {
    public static final CarSearchParamsData getDataFromUrl(@NotNull String str, @NotNull IPointOfSale pointOfSale) {
        Object objM122974b;
        CarSearchParamsData carSearchParamsData;
        Object objM122974b2;
        Object objM122974b3;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        try {
            Result.Companion companion = Result.INSTANCE;
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String dateFormat = pointOfSale.getDateFormat();
                String timeFormat = pointOfSale.getTimeFormat();
                String localeIdentifier = pointOfSale.getLocaleIdentifier();
                String orNull = StringExtensionsKt.getOrNull(uri.getQueryParameter("dpln"));
                String queryParameter = uri.getQueryParameter("locn");
                String orNull2 = StringExtensionsKt.getOrNull(uri.getQueryParameter("drid1"));
                String orNull3 = StringExtensionsKt.getOrNull(uri.getQueryParameter("loc2"));
                String queryParameter2 = uri.getQueryParameter("date1");
                Intrinsics.m123812g(dateFormat);
                LocalDate localDate$default = toLocalDate$default(queryParameter2, dateFormat, false, 2, null);
                LocalDate localDate$default2 = toLocalDate$default(uri.getQueryParameter("date2"), dateFormat, false, 2, null);
                String queryParameter3 = uri.getQueryParameter("time1");
                Intrinsics.m123812g(timeFormat);
                Intrinsics.m123812g(localeIdentifier);
                String timeForCarSrp = TimeFormattersKt.formatTimeForCarSrp(queryParameter3, timeFormat, localeIdentifier);
                String timeForCarSrp2 = TimeFormattersKt.formatTimeForCarSrp(uri.getQueryParameter("time2"), timeFormat, localeIdentifier);
                String strValueOf = String.valueOf(pointOfSale.getDualLanguageId());
                String queryParameter4 = uri.getQueryParameter("age");
                String host = uri.getHost();
                Intrinsics.m123812g(host);
                try {
                    LatLong latLongFromLatLngStrings = LatLong.fromLatLngStrings(uri.getQueryParameter(CarSearchUrlQueryParams.PARAM_PICK_UP_LATITUDE), uri.getQueryParameter(CarSearchUrlQueryParams.PARAM_PICK_UP_LONGITUDE));
                    Intrinsics.checkNotNullExpressionValue(latLongFromLatLngStrings, "fromLatLngStrings(...)");
                    objM122974b2 = Result.m122974b(toLatLng(latLongFromLatLngStrings));
                } catch (Throwable th4) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM122974b2 = Result.m122974b(ResultKt.m122983a(th4));
                }
                if (Result.m122979g(objM122974b2)) {
                    objM122974b2 = null;
                }
                LatLng latLng = (LatLng) objM122974b2;
                try {
                    LatLong latLongFromLatLngStrings2 = LatLong.fromLatLngStrings(uri.getQueryParameter(CarSearchUrlQueryParams.PARAM_DROP_OFF_LATITUDE), uri.getQueryParameter(CarSearchUrlQueryParams.PARAM_DROP_OFF_LONGITUDE));
                    Intrinsics.checkNotNullExpressionValue(latLongFromLatLngStrings2, "fromLatLngStrings(...)");
                    objM122974b3 = Result.m122974b(toLatLng(latLongFromLatLngStrings2));
                } catch (Throwable th5) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM122974b3 = Result.m122974b(ResultKt.m122983a(th5));
                }
                if (Result.m122979g(objM122974b3)) {
                    objM122974b3 = null;
                }
                carSearchParamsData = new CarSearchParamsData(orNull, queryParameter, orNull2, orNull3, localDate$default, localDate$default2, timeForCarSrp, timeForCarSrp2, strValueOf, CarSearchUrlQueryParams.MICID_VALUE, host, dateFormat, timeFormat, localeIdentifier, queryParameter4, uri, latLng, (LatLng) objM122974b3);
            } else {
                carSearchParamsData = null;
            }
            objM122974b = Result.m122974b(carSearchParamsData);
        } catch (Throwable th6) {
            Result.Companion companion4 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th6));
        }
        return (CarSearchParamsData) (Result.m122979g(objM122974b) ? null : objM122974b);
    }

    @NotNull
    public static final CarSearchParams toCarSearchParams(@NotNull CarSearchParamsData carSearchParamsData) {
        Intrinsics.checkNotNullParameter(carSearchParamsData, "<this>");
        String driverAge = carSearchParamsData.getDriverAge();
        Integer intOrNull = driverAge != null ? StringsKt.toIntOrNull(driverAge) : null;
        SuggestionV4 suggestionV4 = new SuggestionV4();
        suggestionV4.gaiaId = carSearchParamsData.getPickUpLocationId();
        SuggestionV4.RegionNames regionNames = new SuggestionV4.RegionNames();
        regionNames.fullName = carSearchParamsData.getPickUpLocation();
        suggestionV4.regionNames = regionNames;
        LatLng pickUpLatLng = carSearchParamsData.getPickUpLatLng();
        Double dValueOf = pickUpLatLng != null ? Double.valueOf(pickUpLatLng.latitude) : null;
        LatLng pickUpLatLng2 = carSearchParamsData.getPickUpLatLng();
        Double dValueOf2 = pickUpLatLng2 != null ? Double.valueOf(pickUpLatLng2.longitude) : null;
        if (dValueOf != null && dValueOf2 != null) {
            SuggestionV4.LatLng latLng = new SuggestionV4.LatLng();
            latLng.lat = dValueOf.doubleValue();
            latLng.lng = dValueOf2.doubleValue();
            suggestionV4.coordinates = latLng;
        }
        SuggestionV4 suggestionV42 = new SuggestionV4();
        suggestionV42.gaiaId = carSearchParamsData.getDropOffLocationId();
        SuggestionV4.RegionNames regionNames2 = new SuggestionV4.RegionNames();
        regionNames2.fullName = carSearchParamsData.getDropOffLocation();
        suggestionV42.regionNames = regionNames2;
        LatLng dropOffLatLng = carSearchParamsData.getDropOffLatLng();
        Double dValueOf3 = dropOffLatLng != null ? Double.valueOf(dropOffLatLng.latitude) : null;
        LatLng dropOffLatLng2 = carSearchParamsData.getDropOffLatLng();
        Double dValueOf4 = dropOffLatLng2 != null ? Double.valueOf(dropOffLatLng2.longitude) : null;
        if (dValueOf3 != null && dValueOf4 != null) {
            SuggestionV4.LatLng latLng2 = new SuggestionV4.LatLng();
            latLng2.lat = dValueOf3.doubleValue();
            latLng2.lng = dValueOf4.doubleValue();
            suggestionV42.coordinates = latLng2;
        }
        LocalDate pickUpDate = carSearchParamsData.getPickUpDate();
        LocalDate dropOffDate = carSearchParamsData.getDropOffDate();
        String pickUpTime = carSearchParamsData.getPickUpTime();
        String str = pickUpTime == null ? "" : pickUpTime;
        String dropOffTime = carSearchParamsData.getDropOffTime();
        return new CarSearchParams(suggestionV4, suggestionV42, pickUpDate, dropOffDate, str, dropOffTime == null ? "" : dropOffTime, carSearchParamsData.isDropOffLocationSame(), TimeFormattersKt.getLocaleFormat(carSearchParamsData.getLocalIdentifier()), Boolean.valueOf(intOrNull != null && intOrNull.intValue() > 0), intOrNull);
    }

    @NotNull
    public static final LatLng toLatLng(@NotNull LatLong latLong) {
        Intrinsics.checkNotNullParameter(latLong, "<this>");
        return new LatLng(latLong.getLatitude(), latLong.getLongitude());
    }

    @NotNull
    public static final LocalDate toLocalDate(String str, @NotNull String format, boolean z14) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (str == null || str.length() == 0) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            return localDateNow;
        }
        try {
            return LocalDate.parse(str, DateTimeFormat.forPattern(format));
        } catch (IllegalArgumentException unused) {
            LocalDate localDateTryAllDateFormats = tryAllDateFormats(str, z14);
            return localDateTryAllDateFormats == null ? LocalDate.now() : localDateTryAllDateFormats;
        }
    }

    public static /* synthetic */ LocalDate toLocalDate$default(String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return toLocalDate(str, str2, z14);
    }

    @NotNull
    public static final LocalTime toLocalTime(String str, @NotNull String format, @NotNull String localIdentifier) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(localIdentifier, "localIdentifier");
        try {
            return LocalTime.parse(str, DateTimeFormat.forPattern(format));
        } catch (Exception unused) {
            return LocalTime.parse(str, DateTimeFormat.forPattern(format).withLocale(TimeFormattersKt.getLocaleFormat(localIdentifier)));
        }
    }

    private static final LocalDate tryAllDateFormats(String str, boolean z14) {
        LocalDate localDate;
        Iterator<T> it = CarConstants.INSTANCE.getKNOWN_DATE_FORMATTERS().iterator();
        do {
            localDate = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            try {
                localDate = LocalDate.parse(str, DateTimeFormat.forPattern(str2));
            } catch (IllegalArgumentException e14) {
                if (!z14) {
                    System.out.println((Object) ("Failed to parse date with known format '" + str2 + "': " + e14.getMessage()));
                }
            }
        } while (localDate == null);
        return localDate;
    }

    @NotNull
    public static final LatLng toLatLng(@NotNull SuggestionV4.LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "<this>");
        return new LatLng(latLng.lat, latLng.lng);
    }
}
