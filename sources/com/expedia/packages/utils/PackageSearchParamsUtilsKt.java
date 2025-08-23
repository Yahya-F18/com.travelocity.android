package com.expedia.packages.utils;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.services.OptionalTypeAdapter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.psr.common.ReqResponseLog;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PackagesSearchParamsMultiItem;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.CarRentalLocationInput;
import md0.CarSearchCriteriaInput;
import md0.DateInput;
import md0.DateTimeInput;
import md0.DestinationInput;
import md0.FlightSearchCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.GroundTransfersJourneyCriteriaInput;
import md0.GroundTransfersLocationInput;
import md0.GroundTransfersNaturalKeyInput;
import md0.GroundTransfersTravelerDetailsInput;
import md0.MultiItemSearchContextInput;
import md0.OptionalDateTimeRangeInput;
import md0.PaginationInput;
import md0.PrimaryCarCriteriaInput;
import md0.PrimaryFlightCriteriaInput;
import md0.PrimaryGroundTransfersCriteriaInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.TravelerDetailsInput;
import md0.gf1;
import md0.jc3;
import md0.mf1;
import md0.ud1;
import md0.we1;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: PackageSearchParamsUtils.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aC\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00110\u0019*\u00020\u00002\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\"\"\u0014\u0010$\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\"¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "packagesTelemetryLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lmd0/nd2;", "multiItemSearchContextInput", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lmd0/nd2;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getHotelSearchParams", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lmd0/fm2;", "paginationInput", "", "propertyID", "", "selectedGTOffers", "Lmd0/ty2;", "toGTProductShoppingCriteriaInput", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lmd0/fm2;Ljava/lang/String;Ljava/util/List;)Lmd0/ty2;", "Lmd0/hw2;", "toPrimaryGTCriteriaInput", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Ljava/lang/String;Ljava/util/List;)Lmd0/hw2;", "Lma/w0;", "Lmd0/kf1;", "toGTNaturalKeyInput", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;Ljava/util/List;)Lma/w0;", "Lmd0/fy;", "convertToCarSearchCriteriaInput", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lmd0/fy;", "", "CAR_DEFAULT_HOUR", "I", "CAR_DEFAULT_MINUTE", "CAR_DEFAULT_SECOND", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageSearchParamsUtilsKt {
    private static final int CAR_DEFAULT_HOUR = 10;
    private static final int CAR_DEFAULT_MINUTE = 30;
    private static final int CAR_DEFAULT_SECOND = 0;

    public static final CarSearchCriteriaInput convertToCarSearchCriteriaInput(@NotNull PackageSearchParams packageSearchParams) {
        LocalDate endDate;
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        SuggestionV4.HierarchyInfo hierarchyInfo2;
        SuggestionV4.Airport airport2;
        Intrinsics.checkNotNullParameter(packageSearchParams, "<this>");
        LocalDate startDate = packageSearchParams.getStartDate();
        if (startDate == null || (endDate = packageSearchParams.getEndDate()) == null) {
            return null;
        }
        DateTimeInput dateTimeInput = new DateTimeInput(startDate.getDayOfMonth(), 10, 30, startDate.getMonthOfYear(), 0, startDate.getYear());
        DateTimeInput dateTimeInput2 = new DateTimeInput(endDate.getDayOfMonth(), 10, 30, endDate.getMonthOfYear(), 0, endDate.getYear());
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        SuggestionV4 destination = packageSearchParams.getDestination();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c((destination == null || (hierarchyInfo2 = destination.hierarchyInfo) == null || (airport2 = hierarchyInfo2.airport) == null) ? null : airport2.airportCode);
        SuggestionV4 destination2 = packageSearchParams.getDestination();
        CarRentalLocationInput carRentalLocationInput = new CarRentalLocationInput(abstractC46506w0M146519c, companion.m146517a(), companion.m146517a(), null, companion.m146519c(destination2 != null ? destination2.gaiaId : null), companion.m146517a(), 8, null);
        SuggestionV4 destination3 = packageSearchParams.getDestination();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c((destination3 == null || (hierarchyInfo = destination3.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) ? null : airport.airportCode);
        SuggestionV4 destination4 = packageSearchParams.getDestination();
        return new CarSearchCriteriaInput(new PrimaryCarCriteriaInput(dateTimeInput2, companion.m146519c(new CarRentalLocationInput(abstractC46506w0M146519c2, companion.m146517a(), companion.m146517a(), null, companion.m146519c(destination4 != null ? destination4.gaiaId : null), companion.m146517a(), 8, null)), dateTimeInput, carRentalLocationInput), null, 2, null);
    }

    @NotNull
    public static final HotelSearchParams getHotelSearchParams(@NotNull PackageSearchParams packageSearchParams, @NotNull CalendarRules calendarRules) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        return packageSearchParams.convertToHotelSearchParams(calendarRules.getMaxDuration(), calendarRules.getMaxRangeFromToday());
    }

    @NotNull
    public static final MultiItemSearchContextInput multiItemSearchContextInput(@NotNull PackageSearchParams packageSearchParams, @NotNull CalendarRules calendarRules, @NotNull PSRTelemetryLogger packagesTelemetryLogger, @NotNull TnLEvaluator tnLEvaluator) {
        List listM123518e;
        List listM123518e2;
        SuggestionV4.RegionNames regionNames;
        ud1 tripType;
        FlightSearchParams.TripType tripType2;
        Intrinsics.checkNotNullParameter(packageSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(packagesTelemetryLogger, "packagesTelemetryLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        List listM123518e3 = null;
        boolean zIsVariantOne$default = TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator, TnLMVTValue.PACKAGES_ANDROID_JOURNEYINFO_LOG, false, 2, null);
        FlightSearchParams flightSearchParamsConvertToFlightSearchParams = packageSearchParams.convertToFlightSearchParams();
        HotelSearchParams hotelSearchParams = getHotelSearchParams(packageSearchParams, calendarRules);
        LocalDate checkIn = hotelSearchParams.getCheckIn();
        LocalDate checkOut = hotelSearchParams.getCheckOut();
        PropertyDateRangeInput propertyDateRangeInput = (checkIn == null || checkOut == null) ? null : new PropertyDateRangeInput(new DateInput(checkIn.getDayOfMonth(), checkIn.getMonthOfYear(), checkIn.getYear()), new DateInput(checkOut.getDayOfMonth(), checkOut.getMonthOfYear(), checkOut.getYear()));
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (packageSearchParams.getPackageType().containsFlight()) {
            List<FlightsJourneyCriteriaInput> journeyCriteria = flightSearchParamsConvertToFlightSearchParams != null ? flightSearchParamsConvertToFlightSearchParams.getJourneyCriteria() : null;
            if (journeyCriteria == null) {
                journeyCriteria = C41063f.m123527n();
            }
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(flightSearchParamsConvertToFlightSearchParams != null ? flightSearchParamsConvertToFlightSearchParams.getSearchPreferences() : null);
            List<TravelerDetailsInput> travelerDetails = packageSearchParams.getTravelerDetails();
            if (flightSearchParamsConvertToFlightSearchParams == null || (tripType2 = flightSearchParamsConvertToFlightSearchParams.getTripType()) == null || (tripType = tripType2.getTripType()) == null) {
                tripType = ud1.f202151i;
            }
            listM123518e = C41062e.m123518e(new FlightSearchCriteriaInput(new PrimaryFlightCriteriaInput(journeyCriteria, abstractC46506w0M146519c, travelerDetails, tripType), null, 2, null));
        } else {
            listM123518e = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(listM123518e);
        if (packageSearchParams.getPackageType().containsHotel()) {
            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(propertyDateRangeInput);
            AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(packageSearchParams.getDestinationId());
            SuggestionV4 destination = packageSearchParams.getDestination();
            listM123518e2 = C41062e.m123518e(new PropertySearchCriteriaInput(new PrimaryPropertyCriteriaInput(abstractC46506w0M146519c3, new DestinationInput(null, null, null, null, null, abstractC46506w0M146519c4, companion.m146519c((destination == null || (regionNames = destination.regionNames) == null) ? null : regionNames.getRegionNameToDisplay()), 31, null), null, packageSearchParams.getRoomInput(), 4, null), companion.m146519c(hotelSearchParams.getFilterCriteria())));
        } else {
            listM123518e2 = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(listM123518e2);
        CarSearchCriteriaInput carSearchCriteriaInputConvertToCarSearchCriteriaInput = convertToCarSearchCriteriaInput(packageSearchParams);
        if (carSearchCriteriaInputConvertToCarSearchCriteriaInput != null && packageSearchParams.getPackageType().containsCar()) {
            listM123518e3 = C41062e.m123518e(carSearchCriteriaInputConvertToCarSearchCriteriaInput);
        }
        MultiItemSearchContextInput multiItemSearchContextInput = new MultiItemSearchContextInput(companion.m146519c(listM123518e3), abstractC46506w0M146519c2, abstractC46506w0M146519c5, companion.m146519c(hotelSearchParams.getFilterCriteria()));
        C19427e c19427eM53935c = new C19428f().m53937e(AbstractC46506w0.class, new OptionalTypeAdapter()).m53935c();
        if (zIsVariantOne$default) {
            PSRTelemetryLogger.DefaultImpls.log$default(packagesTelemetryLogger, new PackagesSearchParamsMultiItem(), C41077t.m123594n(new Pair(ReqResponseLog.KEY_REQUEST_MI_SEARCH_FLIGHTS, c19427eM53935c.m53917x(multiItemSearchContextInput.m154351b())), new Pair(ReqResponseLog.KEY_REQUEST_MI_SEARCH_PROPERTIES, c19427eM53935c.m53917x(multiItemSearchContextInput.m154352c())), new Pair(ReqResponseLog.KEY_REQUEST_MI_SEARCH_CARS, c19427eM53935c.m53917x(multiItemSearchContextInput.m154350a())), new Pair("SHARED_UI_PACKAGES_SEARCH_FORM", tnLEvaluator.evaluate(TnLMVTValue.SHARED_UI_PACKAGES_SEARCH_FORM.getExperimentId()).toString()), new Pair("SHARED_UI_PACKAGES_SEARCH_FORM_ROW", tnLEvaluator.evaluate(TnLMVTValue.SHARED_UI_PACKAGES_SEARCH_FORM_ROW.getExperimentId()).toString()), new Pair("PACKAGES_ENABLE_FC_NATIVE", tnLEvaluator.evaluate(TnLMVTValue.PACKAGES_ENABLE_FC_NATIVE.getExperimentId()).toString()), new Pair("PACKAGES_UDP_BACK_BUTTON", tnLEvaluator.evaluate(TnLMVTValue.PACKAGES_UDP_BACK_BUTTON.getExperimentId()).toString())), null, 4, null);
        }
        return multiItemSearchContextInput;
    }

    private static final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> toGTNaturalKeyInput(PackageSearchParams packageSearchParams, List<String> list) {
        ArrayList arrayList;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (list != null) {
            List<String> list2 = list;
            arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new GroundTransfersNaturalKeyInput((String) it.next()));
            }
        } else {
            arrayList = null;
        }
        return companion.m146519c(arrayList);
    }

    public static final ProductShoppingCriteriaInput toGTProductShoppingCriteriaInput(@NotNull PackageSearchParams packageSearchParams, @NotNull CalendarRules calendarRules, PaginationInput paginationInput, String str, List<String> list) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        return new ProductShoppingCriteriaInput(new PrimaryProductShoppingCriteriaInput(null, null, null, AbstractC46506w0.INSTANCE.m146519c(toPrimaryGTCriteriaInput(packageSearchParams, str, list)), null, 23, null), HotelSearchParamsGraphQLExtensionsKt.toSecondaryCriteria(getHotelSearchParams(packageSearchParams, calendarRules), paginationInput));
    }

    public static /* synthetic */ ProductShoppingCriteriaInput toGTProductShoppingCriteriaInput$default(PackageSearchParams packageSearchParams, CalendarRules calendarRules, PaginationInput paginationInput, String str, List list, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = null;
        }
        if ((i14 & 8) != 0) {
            list = null;
        }
        return toGTProductShoppingCriteriaInput(packageSearchParams, calendarRules, paginationInput, str, list);
    }

    public static final PrimaryGroundTransfersCriteriaInput toPrimaryGTCriteriaInput(@NotNull PackageSearchParams packageSearchParams, String str, List<String> list) {
        LocalDate startDate;
        LocalDate endDate;
        String str2;
        int i14;
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        Intrinsics.checkNotNullParameter(packageSearchParams, "<this>");
        FlightSearchParams flightSearchParamsConvertToFlightSearchParams = packageSearchParams.convertToFlightSearchParams();
        if (flightSearchParamsConvertToFlightSearchParams == null || (startDate = packageSearchParams.getStartDate()) == null || (endDate = packageSearchParams.getEndDate()) == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(null);
        SuggestionV4 destination = packageSearchParams.getDestination();
        GroundTransfersLocationInput groundTransfersLocationInput = new GroundTransfersLocationInput(abstractC46506w0M146519c, companion.m146519c((destination == null || (hierarchyInfo = destination.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) ? null : airport.airportCode), companion.m146519c(null), we1.f205387g);
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(null);
        if (str == null) {
            SuggestionV4 destination2 = packageSearchParams.getDestination();
            str2 = destination2 != null ? destination2.hotelId : null;
        } else {
            str2 = str;
        }
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(str2);
        SuggestionV4 destination3 = packageSearchParams.getDestination();
        GroundTransfersLocationInput groundTransfersLocationInput2 = new GroundTransfersLocationInput(abstractC46506w0M146519c2, abstractC46506w0M146519c3, companion.m146519c((destination3 == null || (regionNames = destination3.regionNames) == null) ? null : regionNames.fullName), we1.f205389i);
        LocalDate startDate2 = flightSearchParamsConvertToFlightSearchParams.getStartDate();
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(startDate2 != null ? LocalDateGraphQLExtensionKt.toDateTimeInput(startDate2) : null);
        LocalDate endDate2 = flightSearchParamsConvertToFlightSearchParams.getEndDate();
        OptionalDateTimeRangeInput optionalDateTimeRangeInput = new OptionalDateTimeRangeInput(companion.m146519c(endDate2 != null ? LocalDateGraphQLExtensionKt.toDateTimeInput(endDate2) : null), abstractC46506w0M146519c4);
        gf1 gf1Var = gf1.f191666h;
        AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(C41063f.m123530q(new GroundTransfersJourneyCriteriaInput(new DateTimeInput(startDate.getDayOfMonth(), 0, 0, startDate.getMonthOfYear(), 0, startDate.getYear()), groundTransfersLocationInput2, groundTransfersLocationInput), new GroundTransfersJourneyCriteriaInput(new DateTimeInput(endDate.getDayOfMonth(), 0, 0, endDate.getMonthOfYear(), 0, endDate.getYear()), groundTransfersLocationInput, groundTransfersLocationInput2)));
        List listM123527n = C41063f.m123527n();
        AbstractC46506w0 abstractC46506w0M146519c6 = companion.m146519c(jc3.f193601h);
        GroundTransfersTravelerDetailsInput groundTransfersTravelerDetailsInput = new GroundTransfersTravelerDetailsInput(flightSearchParamsConvertToFlightSearchParams.getAdults(), mf1.f195706g);
        List<Integer> children = flightSearchParamsConvertToFlightSearchParams.getChildren();
        int i15 = 0;
        if ((children instanceof Collection) && children.isEmpty()) {
            i14 = 0;
        } else {
            Iterator<T> it = children.iterator();
            i14 = 0;
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() > 1 && (i14 = i14 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        GroundTransfersTravelerDetailsInput groundTransfersTravelerDetailsInput2 = new GroundTransfersTravelerDetailsInput(i14, mf1.f195707h);
        List<Integer> children2 = flightSearchParamsConvertToFlightSearchParams.getChildren();
        if (!(children2 instanceof Collection) || !children2.isEmpty()) {
            Iterator<T> it4 = children2.iterator();
            while (it4.hasNext()) {
                if (((Number) it4.next()).intValue() <= 1 && (i15 = i15 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        List listM123530q = C41063f.m123530q(groundTransfersTravelerDetailsInput, groundTransfersTravelerDetailsInput2, new GroundTransfersTravelerDetailsInput(i15, mf1.f195708i));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM123530q) {
            if (((GroundTransfersTravelerDetailsInput) obj).getCount() > 0) {
                arrayList.add(obj);
            }
        }
        return new PrimaryGroundTransfersCriteriaInput(optionalDateTimeRangeInput, gf1Var, abstractC46506w0M146519c5, listM123527n, null, null, toGTNaturalKeyInput(packageSearchParams, list), abstractC46506w0M146519c6, arrayList, 48, null);
    }
}
