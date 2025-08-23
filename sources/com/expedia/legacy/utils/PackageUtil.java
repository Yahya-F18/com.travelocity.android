package com.expedia.legacy.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.FlightTripResponse;
import com.expedia.bookings.data.flights.FlightLeg;
import com.expedia.bookings.data.flights.FlightTripDetails;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.bookings.utils.Strings;
import com.expedia.bookings.utils.time.BaseJodaUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.flights.C14424R;
import com.expedia.flights.search.params.FlightServiceClassType;
import com.expedia.packages.C16389R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: PackageUtil.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ.\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ.\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ.\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ.\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ.\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ.\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ\u001e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ\u0016\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"J\u0016\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\tJ\u0016\u0010#\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\tJ\u0016\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\tJ\u001e\u0010*\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\tJ\u0016\u0010-\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010.\u001a\u00020/J\u001a\u00100\u001a\u0004\u0018\u00010\u000f2\u0006\u0010$\u001a\u00020%2\u0006\u00101\u001a\u00020\tH\u0002J\u0018\u00100\u001a\u0002022\u0006\u0010'\u001a\u00020\u00112\u0006\u00101\u001a\u00020\tH\u0002J$\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t042\u000e\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010706H\u0002¨\u00068"}, m122960d2 = {"Lcom/expedia/legacy/utils/PackageUtil;", "", "<init>", "()V", "isPackageLOBUnderSatelliteFeatureFlag", "", "pos", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "packageTitle", "", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "packageTravelDatesWithTravelersAndRooms", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "numberOfRooms", "numberOfGuests", "packageTravelDatesWithTravelersAndRoomsContentDescription", "packageTravelDatesWithTravelersAndNightsAndRooms", "travelDatesWithTravelersAndRoomsV2", "travelDatesWithTravelersAndRoomsContentDescriptionV2", "travelDatesWithTravelersAndNightsAndRoomsV2", "packageRoomsAndGuestsInfo", "getSelectedClassesStringForPackages", "flightTripDetails", "Lcom/expedia/bookings/data/flights/FlightTripDetails;", "getSelectedClassesStringWithRestrictiveFare", "tripResponse", "Lcom/expedia/bookings/data/FlightTripResponse;", "formatBundlePriceForAllPersonsString", "context", "Landroid/content/Context;", "numberOfPerson", "source", "formatNightsString", "nightsCount", "formatRoomsAndTravelersString", "roomsCount", "numOfTravelers", "isPackagesSupported", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "formatMultiplePersonString", "numOfPersons", "", "getBasicEconomyLeg", "Lkotlin/Pair;", "flightLegs", "", "Lcom/expedia/bookings/data/flights/FlightLeg;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PackageUtil {
    public static final int $stable = 0;

    @NotNull
    public static final PackageUtil INSTANCE = new PackageUtil();

    private PackageUtil() {
    }

    private final String formatMultiplePersonString(Context context, int numOfPersons) {
        return context.getResources().getQuantityString(C16389R.plurals.number_of_persons_TEMPLATE, numOfPersons, Integer.valueOf(numOfPersons));
    }

    private final Pair<Boolean, Integer> getBasicEconomyLeg(List<? extends FlightLeg> flightLegs) {
        int i14 = 0;
        for (Object obj : flightLegs) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            FlightLeg flightLeg = (FlightLeg) obj;
            if (flightLeg != null && flightLeg.isBasicEconomy) {
                return new Pair<>(Boolean.TRUE, Integer.valueOf(i14));
            }
            i14 = i15;
        }
        return new Pair<>(Boolean.FALSE, -1);
    }

    @NotNull
    public final String formatBundlePriceForAllPersonsString(@NotNull Context context, int numberOfPerson) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C37921a.m113653e(context.getString(C16389R.string.package_price_all_persons_includes_hotel_and_flight_TEMPLATE)).m113662l("persons", formatMultiplePersonString(context, numberOfPerson)).m113657b().toString();
    }

    @NotNull
    public final String formatNightsString(@NotNull StringSource stringSource, int nightsCount) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return stringSource.template(C10001R.plurals.number_of_nights_TEMPLATE, nightsCount).put("night", nightsCount).format().toString();
    }

    @NotNull
    public final String formatRoomsAndTravelersString(@NotNull StringSource stringSource, int roomsCount, int numOfTravelers) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        String roomString = StrUtils.formatRoomString(stringSource, roomsCount);
        StrUtils strUtils = StrUtils.INSTANCE;
        return strUtils.formatMultiRoomString(stringSource, roomString, strUtils.formatTravelerString(stringSource, numOfTravelers));
    }

    @NotNull
    public final String getSelectedClassesStringForPackages(@NotNull StringSource stringSource, @NotNull FlightTripDetails flightTripDetails) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(flightTripDetails, "flightTripDetails");
        ArrayList arrayList = new ArrayList();
        List<FlightLeg> legs = flightTripDetails.legs;
        Intrinsics.checkNotNullExpressionValue(legs, "legs");
        Pair<Boolean, Integer> basicEconomyLeg = getBasicEconomyLeg(legs);
        List<FlightLeg> legs2 = flightTripDetails.legs;
        Intrinsics.checkNotNullExpressionValue(legs2, "legs");
        for (FlightLeg flightLeg : CollectionsKt.m123355s0(legs2)) {
            if (flightLeg.isBasicEconomy) {
                arrayList.add(stringSource.fetch(C14424R.string.cabin_code_basic_economy));
            } else {
                List<FlightLeg.FlightSegment> segments = flightLeg.segments;
                Intrinsics.checkNotNullExpressionValue(segments, "segments");
                for (FlightLeg.FlightSegment flightSegment : segments) {
                    FlightServiceClassType flightServiceClassType = FlightServiceClassType.INSTANCE;
                    String seatClass = flightSegment.seatClass;
                    Intrinsics.checkNotNullExpressionValue(seatClass, "seatClass");
                    arrayList.add(stringSource.fetch(flightServiceClassType.getCabinCodeResourceId(seatClass)));
                }
            }
        }
        List listT1 = CollectionsKt.m123358t1(CollectionsKt.m123341l0(arrayList));
        return listT1.size() == 1 ? (String) listT1.get(0) : listT1.size() == 2 ? stringSource.fetchWithPhrase(C16389R.string.flight_selected_classes_two_class_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("class_one", listT1.get(0)), TuplesKt.m122991a("class_two", listT1.get(1)))) : basicEconomyLeg.m122970e().booleanValue() ? basicEconomyLeg.m122971f().intValue() == 0 ? stringSource.fetchWithPhrase(C16389R.string.flight_selected_classes_two_class_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("class_one", stringSource.fetch(C14424R.string.cabin_code_basic_economy)), TuplesKt.m122991a("class_two", stringSource.fetch(C16389R.string.flight_cabin_mixed_classes)))) : stringSource.fetchWithPhrase(C16389R.string.flight_selected_classes_two_class_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("class_one", stringSource.fetch(C16389R.string.flight_cabin_mixed_classes)), TuplesKt.m122991a("class_two", stringSource.fetch(C14424R.string.cabin_code_basic_economy)))) : stringSource.fetch(C16389R.string.flight_cabin_mixed_classes);
    }

    @NotNull
    public final String getSelectedClassesStringWithRestrictiveFare(@NotNull StringSource stringSource, @NotNull FlightTripResponse tripResponse) {
        FlightTripResponse.FareFamilyDetails[] fareFamilyDetails;
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tripResponse, "tripResponse");
        FlightTripResponse.FareFamilies fareFamilyList = tripResponse.getFareFamilyList();
        FlightTripResponse.FareFamilyDetails fareFamilyDetails2 = (fareFamilyList == null || (fareFamilyDetails = fareFamilyList.getFareFamilyDetails()) == null) ? null : (FlightTripResponse.FareFamilyDetails) ArraysKt___ArraysKt.m123239X(fareFamilyDetails);
        String strCapitalize = "";
        if (fareFamilyDetails2 != null) {
            String fareFamilyName = fareFamilyDetails2.getFareFamilyName();
            if (fareFamilyName != null && fareFamilyName.length() != 0) {
                strCapitalize = Strings.capitalize(fareFamilyDetails2.getFareFamilyName(), Locale.US);
            }
            if (strCapitalize.length() == 0) {
                return stringSource.fetch(FlightServiceClassType.INSTANCE.getCabinCodeResourceId(fareFamilyDetails2.getCabinClass()));
            }
        }
        return strCapitalize;
    }

    public final boolean isPackageLOBUnderSatelliteFeatureFlag(@NotNull IPointOfSale pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        PointOfSaleId pointOfSaleId = pos.getPointOfSaleId();
        return pointOfSaleId == PointOfSaleId.FINLAND || pointOfSaleId == PointOfSaleId.SWITZERLAND || pointOfSaleId == PointOfSaleId.TAIWAN || pointOfSaleId == PointOfSaleId.BRAZIL || pointOfSaleId == PointOfSaleId.SPAIN || pointOfSaleId == PointOfSaleId.NETHERLANDS || pointOfSaleId == PointOfSaleId.AUSTRIA || pointOfSaleId == PointOfSaleId.SWEDEN || pointOfSaleId == PointOfSaleId.DENMARK || pointOfSaleId == PointOfSaleId.NORWAY || pointOfSaleId == PointOfSaleId.EBOOKERS_FINLAND || pointOfSaleId == PointOfSaleId.EBOOKERS_SWITZERLAND || pointOfSaleId == PointOfSaleId.MRJET_SWEDEN;
    }

    public final boolean isPackagesSupported(@NotNull IPointOfSale pos, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        return pos.supports(LineOfBusiness.PACKAGES) && (!isPackageLOBUnderSatelliteFeatureFlag(pos) || featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getMultiItemPOSaRollOut()));
    }

    @NotNull
    public final String packageRoomsAndGuestsInfo(@NotNull StringSource stringSource, int numberOfRooms, int numberOfGuests) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return formatRoomsAndTravelersString(stringSource, numberOfRooms, numberOfGuests);
    }

    public final int packageTitle(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        return new PackageTitleProvider(pointOfSaleSource, tnLEvaluator).getTitleResId();
    }

    @NotNull
    public final String packageTravelDatesWithTravelersAndNightsAndRooms(@NotNull StringSource stringSource, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int numberOfRooms, int numberOfGuests) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        int iDaysBetween = BaseJodaUtils.daysBetween(startDate, endDate);
        String strLocalDateToMMMd = LocaleBasedDateFormatUtils.localDateToMMMd(startDate);
        return stringSource.template(C16389R.string.f53384x98306d67).put("startdate", strLocalDateToMMMd).put("enddate", LocaleBasedDateFormatUtils.localDateToMMMd(endDate)).put("nights", formatNightsString(stringSource, iDaysBetween)).put(ShareLogConstants.ROOMS, StrUtils.formatRoomString(stringSource, numberOfRooms)).put("travelers", StrUtils.INSTANCE.formatTravelerString(stringSource, numberOfGuests)).format().toString();
    }

    @NotNull
    public final String packageTravelDatesWithTravelersAndRooms(@NotNull StringSource stringSource, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int numberOfRooms, int numberOfGuests) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return stringSource.fetchWithPhrase(C16389R.string.start_dash_end_date_range_with_rooms_and_travelers_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("startdate", LocaleBasedDateFormatUtils.localeBasedDateWithMonthAndDay(startDate)), TuplesKt.m122991a("enddate", LocaleBasedDateFormatUtils.localeBasedDateWithMonthAndDay(endDate)), TuplesKt.m122991a(ShareLogConstants.ROOMS, StrUtils.formatRoomString(stringSource, numberOfRooms)), TuplesKt.m122991a("travelers", StrUtils.INSTANCE.formatTravelerString(stringSource, numberOfGuests))));
    }

    @NotNull
    public final String packageTravelDatesWithTravelersAndRoomsContentDescription(@NotNull StringSource stringSource, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int numberOfRooms, int numberOfGuests) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return stringSource.fetchWithPhrase(C16389R.string.f53385x692ce54e, C41077t.m123594n(TuplesKt.m122991a("startdate", LocaleBasedDateFormatUtils.localDateToMMMd(startDate)), TuplesKt.m122991a("enddate", LocaleBasedDateFormatUtils.localDateToMMMd(endDate)), TuplesKt.m122991a(ShareLogConstants.ROOMS, StrUtils.formatRoomString(stringSource, numberOfRooms)), TuplesKt.m122991a("travelers", StrUtils.INSTANCE.formatTravelerString(stringSource, numberOfGuests))));
    }

    @NotNull
    public final String travelDatesWithTravelersAndNightsAndRoomsV2(@NotNull StringSource stringSource, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int numberOfRooms, int numberOfGuests) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        int iDaysBetween = BaseJodaUtils.daysBetween(startDate, endDate);
        String strLocalDateToMMMd = LocaleBasedDateFormatUtils.localDateToMMMd(startDate);
        return stringSource.template(C16389R.string.start_end_date_range_with_nights_travelers_and_rooms_TEMPLATE).put("startdate", strLocalDateToMMMd).put("enddate", LocaleBasedDateFormatUtils.localDateToMMMd(endDate)).put("nights", formatNightsString(stringSource, iDaysBetween)).put(ShareLogConstants.ROOMS, StrUtils.formatRoomString(stringSource, numberOfRooms)).put("travelers", StrUtils.INSTANCE.formatTravelerString(stringSource, numberOfGuests)).format().toString();
    }

    @NotNull
    public final String travelDatesWithTravelersAndRoomsContentDescriptionV2(@NotNull StringSource stringSource, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int numberOfRooms, int numberOfGuests) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return stringSource.fetchWithPhrase(C16389R.string.f53386x41000dce, C41077t.m123594n(TuplesKt.m122991a("startdate", LocaleBasedDateFormatUtils.localDateToMMMd(startDate)), TuplesKt.m122991a("enddate", LocaleBasedDateFormatUtils.localDateToMMMd(endDate)), TuplesKt.m122991a(ShareLogConstants.ROOMS, StrUtils.formatRoomString(stringSource, numberOfRooms)), TuplesKt.m122991a("travelers", StrUtils.INSTANCE.formatTravelerString(stringSource, numberOfGuests))));
    }

    @NotNull
    public final String travelDatesWithTravelersAndRoomsV2(@NotNull StringSource stringSource, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int numberOfRooms, int numberOfGuests) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return stringSource.fetchWithPhrase(C16389R.string.start_end_date_range_with_travelers_and_rooms_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("startdate", LocaleBasedDateFormatUtils.localeBasedDateWithMonthAndDay(startDate)), TuplesKt.m122991a("enddate", LocaleBasedDateFormatUtils.localeBasedDateWithMonthAndDay(endDate)), TuplesKt.m122991a(ShareLogConstants.ROOMS, StrUtils.formatRoomString(stringSource, numberOfRooms)), TuplesKt.m122991a("travelers", StrUtils.INSTANCE.formatTravelerString(stringSource, numberOfGuests))));
    }

    private final CharSequence formatMultiplePersonString(StringSource source, int numOfPersons) {
        return source.fetchQuantityString(C16389R.plurals.number_of_persons_TEMPLATE, numOfPersons, Integer.valueOf(numOfPersons));
    }

    @NotNull
    public final String formatBundlePriceForAllPersonsString(@NotNull StringSource source, int numberOfPerson) {
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap();
        map.put("persons", formatMultiplePersonString(source, numberOfPerson));
        return source.fetchWithPhrase(C16389R.string.package_price_all_persons_includes_hotel_and_flight_TEMPLATE, map);
    }
}
