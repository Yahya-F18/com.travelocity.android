package com.expedia.cars.search.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.bookings.androidcommon.utils.suggestion.SuggestionTrackingData;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.utils.StringExtKt;
import com.expedia.cars.analytics.ActionLocation;
import com.expedia.cars.analytics.Analytics;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.analytics.EventName;
import com.expedia.cars.analytics.EventType;
import com.expedia.cars.analytics.LinkName;
import com.expedia.cars.utils.Navigation;
import com.expedia.util.SystemTimeSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FareFinderTracking.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/cars/search/tracking/FareFinderTrackingImpl;", "Lcom/expedia/cars/search/tracking/FareFinderTracking;", "carsTracking", "Lcom/expedia/cars/analytics/CarsTracking;", "systemTimeProvider", "Lcom/expedia/util/SystemTimeSource;", "<init>", "(Lcom/expedia/cars/analytics/CarsTracking;Lcom/expedia/util/SystemTimeSource;)V", "trackSuggestionSelected", "", "trackingData", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "suggestionV4", "Lcom/expedia/bookings/data/SuggestionV4;", Navigation.NAV_IS_DEST_KEY, "", "isFromNativeStoreFront", "trackSuggestionScreenLoad", "query", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FareFinderTrackingImpl implements FareFinderTracking {
    public static final int $stable = 8;

    @NotNull
    private final CarsTracking carsTracking;

    @NotNull
    private final SystemTimeSource systemTimeProvider;

    public FareFinderTrackingImpl(@NotNull CarsTracking carsTracking, @NotNull SystemTimeSource systemTimeProvider) {
        Intrinsics.checkNotNullParameter(carsTracking, "carsTracking");
        Intrinsics.checkNotNullParameter(systemTimeProvider, "systemTimeProvider");
        this.carsTracking = carsTracking;
        this.systemTimeProvider = systemTimeProvider;
    }

    @Override // com.expedia.cars.search.tracking.FareFinderTracking
    public void trackSuggestionScreenLoad(boolean isDest, @NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        CarsTracking.DefaultImpls.trackCustomEvents$default(this.carsTracking, C41063f.m123530q(new UISPrimeData.UISPrimeCarFareFinder(new UISPrimeData.UISPrimeEvents(EventName.TYPEHEAD_FOCUSED, EventType.TYPEHEAD_INTERACTION), null, 0, new UISPrimeData.UISPrimePage(isDest ? ActionLocation.DROP_OFF_LOC_DIALOG_INPUT : ActionLocation.PICKUP_LOC_DIALOG_INPUT, Analytics.CARS_LOB, Analytics.SEARCH_PAGE), null, isDest ? "Destination" : "Origin", query, null, null, null, null, new UISPrimeData.UISPrimeTimestamp(this.systemTimeProvider.currentTimeMillis()), 1938, null), new UISPrimeData.UISPrimeReferrer("CAR|CoreWzd|CARS|C|en_US|1|TAStart", LinkName.TYPEHEAD_FOCUSED, EventType.Click.INSTANCE.getType())), false, 2, null);
    }

    @Override // com.expedia.cars.search.tracking.FareFinderTracking
    public void trackSuggestionSelected(@NotNull SuggestionTrackingData trackingData, @NotNull SuggestionV4 suggestionV4, boolean isDest, boolean isFromNativeStoreFront) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(trackingData, "trackingData");
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        UISPrimeData.UISPrimeEvents uISPrimeEvents = new UISPrimeData.UISPrimeEvents(EventName.TYPEHEAD_SUGGESTION_SELECTED, com.expedia.cars.analytics.EventType.TYPEHEAD_INTERACTION);
        Integer numValueOf = Integer.valueOf(trackingData.getSuggestionsShownCount());
        UISPrimeData.UISPrimePage uISPrimePage = new UISPrimeData.UISPrimePage(isDest ? ActionLocation.DROP_OFF_LOC_DIALOG_INPUT : ActionLocation.PICKUP_LOC_DIALOG_INPUT, Analytics.CARS_LOB, isFromNativeStoreFront ? Analytics.STORE_FRONT : Analytics.SEARCH_PAGE);
        String fullName = suggestionV4.regionNames.fullName;
        Intrinsics.checkNotNullExpressionValue(fullName, "fullName");
        String gaiaId = suggestionV4.gaiaId;
        String str = "gaiaId";
        Intrinsics.checkNotNullExpressionValue(gaiaId, "gaiaId");
        String shortName = suggestionV4.regionNames.shortName;
        Intrinsics.checkNotNullExpressionValue(shortName, "shortName");
        SuggestionV4.EssId essId = suggestionV4.essId;
        String str2 = essId != null ? essId.sourceName : null;
        String str3 = str2 == null ? "" : str2;
        String type = suggestionV4.type;
        Intrinsics.checkNotNullExpressionValue(type, "type");
        UISPrimeData.UISPrimeSearchDestination uISPrimeSearchDestination = new UISPrimeData.UISPrimeSearchDestination(fullName, gaiaId, shortName, str3, type);
        String str4 = isDest ? "Destination" : "Origin";
        String queryString = trackingData.getQueryString();
        Integer numValueOf2 = Integer.valueOf(trackingData.getSelectedSuggestionPosition());
        String strNullIfBlank = StringExtKt.nullIfBlank(trackingData.getRequestId());
        List<SuggestionV4> suggestions = trackingData.getSuggestions();
        if (suggestions != null) {
            List<SuggestionV4> list = suggestions;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SuggestionV4 suggestionV42 = (SuggestionV4) it.next();
                Iterator it4 = it;
                String str5 = suggestionV42.gaiaId;
                Intrinsics.checkNotNullExpressionValue(str5, str);
                String str6 = str;
                SuggestionV4.EssId essId2 = suggestionV42.essId;
                String str7 = essId2 != null ? essId2.sourceName : null;
                if (str7 == null) {
                    str7 = "";
                }
                String type2 = suggestionV42.type;
                Intrinsics.checkNotNullExpressionValue(type2, "type");
                arrayList2.add(new UISPrimeData.UISPrimeSearchSuggestion(str5, str7, type2));
                it = it4;
                str = str6;
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        UISPrimeData.UISPrimeCarFareFinder uISPrimeCarFareFinder = new UISPrimeData.UISPrimeCarFareFinder(uISPrimeEvents, numValueOf, 0, uISPrimePage, uISPrimeSearchDestination, str4, queryString, numValueOf2, strNullIfBlank, arrayList, trackingData.getSuggestionType(), new UISPrimeData.UISPrimeTimestamp(this.systemTimeProvider.currentTimeMillis()));
        UISPrimeData.UISPrimeReferrer uISPrimeReferrer = new UISPrimeData.UISPrimeReferrer("CAR|CoreWzd|CARS|C|en_US|1|TAStart", LinkName.TYPEHEAD_SELECT, EventType.Click.INSTANCE.getType());
        this.carsTracking.trackCustomEvents(isFromNativeStoreFront ? C41063f.m123530q(new UISPrimeData.PageIdentity(10, "C", Analytics.STORE_FRONT), uISPrimeCarFareFinder, uISPrimeReferrer) : C41063f.m123530q(uISPrimeCarFareFinder, uISPrimeReferrer), !isFromNativeStoreFront);
    }
}
