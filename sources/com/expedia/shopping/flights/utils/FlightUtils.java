package com.expedia.shopping.flights.utils;

import com.expedia.android.foundation.remotelogger.model.Configuration;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.server.EndPoint;
import com.expedia.bookings.utils.DateFormatSource;
import com.expedia.bookings.utils.time.JodaUtils;
import com.expedia.flights.C14424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: FlightUtils.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/shopping/flights/utils/FlightUtils;", "", "<init>", "()V", "getFlightDepartureArrivalTimeAndDays", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "departureTime", "arrivalTime", "elapsedDays", "", "dateFormatSource", "Lcom/expedia/bookings/utils/DateFormatSource;", "getFlightDepartureArrivalTime", "formatTimeShort", "timeStr", "convertStringToIntList", "", "string", "getEnvironment", "Lcom/expedia/android/foundation/remotelogger/model/Configuration$Environment;", "endPoint", "Lcom/expedia/bookings/server/EndPoint;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightUtils {
    public static final int $stable = 0;

    @NotNull
    public static final FlightUtils INSTANCE = new FlightUtils();

    private FlightUtils() {
    }

    private final String getFlightDepartureArrivalTime(StringSource stringSource, String departureTime, String arrivalTime) {
        return stringSource.fetchWithFormat(C14424R.string.flight_departure_arrival_time_template, departureTime, arrivalTime);
    }

    @NotNull
    public final List<Integer> convertStringToIntList(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        ArrayList arrayList = new ArrayList();
        if (StringsKt.m130352t1(string).toString().length() == 0) {
            return arrayList;
        }
        Iterator it = StringsKt.split$default(string, new String[]{","}, false, 0, 6, null).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((String) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public final String formatTimeShort(@NotNull DateFormatSource dateFormatSource, @NotNull String timeStr) {
        Intrinsics.checkNotNullParameter(dateFormatSource, "dateFormatSource");
        Intrinsics.checkNotNullParameter(timeStr, "timeStr");
        if (timeStr.length() == 0) {
            return "";
        }
        String str = JodaUtils.format(DateTime.parse(timeStr), dateFormatSource.getDeviceTimeFormat());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @NotNull
    public final Configuration.Environment getEnvironment(@NotNull EndPoint endPoint) {
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        return EndPoint.PRODUCTION == endPoint ? Configuration.Environment.PRODUCTION : Configuration.Environment.STAGE;
    }

    @NotNull
    public final String getFlightDepartureArrivalTimeAndDays(@NotNull StringSource stringSource, @NotNull String departureTime, @NotNull String arrivalTime, int elapsedDays, @NotNull DateFormatSource dateFormatSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(departureTime, "departureTime");
        Intrinsics.checkNotNullParameter(arrivalTime, "arrivalTime");
        Intrinsics.checkNotNullParameter(dateFormatSource, "dateFormatSource");
        if (elapsedDays != 0) {
            return stringSource.template(elapsedDays < 0 ? C14424R.string.flight_departure_arrival_time_negative_days_TEMPLATE : C14424R.string.departure_arrival_time_multi_day_TEMPLATE).put("departuretime", formatTimeShort(dateFormatSource, departureTime)).put("arrivaltime", formatTimeShort(dateFormatSource, arrivalTime)).put("elapseddays", Math.abs(elapsedDays)).format().toString();
        }
        return getFlightDepartureArrivalTime(stringSource, formatTimeShort(dateFormatSource, departureTime), formatTimeShort(dateFormatSource, arrivalTime));
    }
}
