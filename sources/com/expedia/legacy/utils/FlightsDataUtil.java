package com.expedia.legacy.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.flights.data.Airport;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.data.SuggestionBuilder;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.services.LocalDateTypeAdapter;
import com.expedia.bookings.utils.Strings;
import com.expedia.flights.C14424R;
import com.expedia.flights.search.params.FlightSearchParams;
import com.expedia.flights.search.params.FlightsMetaParams;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.JsonSyntaxException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: FlightsDataUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/legacy/utils/FlightsDataUtil;", "", "<init>", "()V", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsDataUtil {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FlightsDataUtil.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/legacy/utils/FlightsDataUtil$Companion;", "", "<init>", "()V", "", "flightSearchParamsJSON", "Lcom/expedia/flights/search/params/FlightSearchParams;", "getFlightSearchParamsFromJSON", "(Ljava/lang/String;)Lcom/expedia/flights/search/params/FlightSearchParams;", "flightMetaSearchParamsJSON", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "getFlightRateDetailMetaParamsFromJSON", "(Ljava/lang/String;)Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "searchMetaParamsJSON", "Lcom/expedia/flights/search/params/FlightsMetaParams;", "getFlightSearchMetaParamsFromJSON", "(Ljava/lang/String;)Lcom/expedia/flights/search/params/FlightsMetaParams;", "deeplinkLocation", "Lcom/expedia/bookings/data/SuggestionV4;", "getSuggestionFromDeeplinkLocation", "(Ljava/lang/String;)Lcom/expedia/bookings/data/SuggestionV4;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/flights/data/Airport;", PlaceTypes.AIRPORT, "getSuggestionV4FromAirport", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/flights/data/Airport;)Lcom/expedia/bookings/data/SuggestionV4;", "Lcom/google/gson/e;", "generateGson", "()Lcom/google/gson/e;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final C19427e generateGson() {
            C19427e c19427eM53935c = new C19428f().m53937e(LocalDate.class, new LocalDateTypeAdapter("yyyy-MM-dd")).m53935c();
            Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
            return c19427eM53935c;
        }

        public final FlightsRateDetailsMetaParams getFlightRateDetailMetaParamsFromJSON(String flightMetaSearchParamsJSON) {
            C19427e c19427eGenerateGson = generateGson();
            if (!Strings.isNotEmpty(flightMetaSearchParamsJSON)) {
                return null;
            }
            try {
                return (FlightsRateDetailsMetaParams) c19427eGenerateGson.m53906l(flightMetaSearchParamsJSON, FlightsRateDetailsMetaParams.class);
            } catch (JsonSyntaxException unused) {
                throw new UnsupportedOperationException();
            }
        }

        public final FlightsMetaParams getFlightSearchMetaParamsFromJSON(String searchMetaParamsJSON) {
            C19427e c19427eGenerateGson = generateGson();
            if (!Strings.isNotEmpty(searchMetaParamsJSON)) {
                return null;
            }
            try {
                return (FlightsMetaParams) c19427eGenerateGson.m53906l(searchMetaParamsJSON, FlightsMetaParams.class);
            } catch (JsonSyntaxException unused) {
                throw new UnsupportedOperationException();
            }
        }

        public final FlightSearchParams getFlightSearchParamsFromJSON(String flightSearchParamsJSON) {
            C19427e c19427eGenerateGson = generateGson();
            if (!Strings.isNotEmpty(flightSearchParamsJSON)) {
                return null;
            }
            try {
                return (FlightSearchParams) c19427eGenerateGson.m53906l(flightSearchParamsJSON, FlightSearchParams.class);
            } catch (JsonSyntaxException unused) {
                throw new UnsupportedOperationException();
            }
        }

        public final SuggestionV4 getSuggestionFromDeeplinkLocation(String deeplinkLocation) {
            if (deeplinkLocation != null) {
                return new SuggestionBuilder().gaiaId("").displayName(deeplinkLocation).fullName(deeplinkLocation).shortName(deeplinkLocation).lastSearchName(deeplinkLocation).airportCode(deeplinkLocation).build();
            }
            return null;
        }

        @NotNull
        public final SuggestionV4 getSuggestionV4FromAirport(@NotNull Context context, @NotNull Airport airport) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(airport, "airport");
            HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
            String string = context.getString(C14424R.string.dropdown_airport_selection, airport.mAirportCode, airport.mName);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strStripHtml = htmlCompat.stripHtml(string);
            return new SuggestionBuilder().displayName(strStripHtml).fullName(strStripHtml).shortName(strStripHtml).lastSearchName(strStripHtml).airportCode(airport.mAirportCode).regionId(airport.mRegionId).gaiaId(airport.mRegionId).isChild(Boolean.FALSE).countryCode(airport.mCountryCode).name(airport.mCountry).build();
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final C19427e generateGson() {
        return INSTANCE.generateGson();
    }
}
