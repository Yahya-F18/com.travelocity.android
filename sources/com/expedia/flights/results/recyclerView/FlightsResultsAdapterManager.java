package com.expedia.flights.results.recyclerView;

import aw3.InterfaceC5597e0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.data.FlightsBRLResultState;
import com.expedia.flights.search.params.FlightSCIndexMapper;
import com.expedia.flights.search.params.FlightsSearch;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import j62.NearbyAirportsCardData;
import java.util.List;
import k62.NearbyAirportsSheetData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p43.StepIndicatorData;
import p714wr.FlightsStandardOffer;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: FlightsResultsAdapterManager.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0011H&¢\u0006\u0004\b\u0018\u0010\u0013J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0011H&¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\u0011H&¢\u0006\u0004\b\u001d\u0010\u0013J\u001d\u0010 \u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001eH&¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0019H&¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010,H&¢\u0006\u0004\b-\u0010.J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010/\u001a\u00020,H&¢\u0006\u0004\b*\u00100J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u000201H&¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0011H&¢\u0006\u0004\b5\u0010\u0013J\u001f\u00108\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\bH&¢\u0006\u0004\b8\u00109J\u001b\u0010<\u001a\u00020\u00112\n\u0010;\u001a\u00060\u0002j\u0002`:H&¢\u0006\u0004\b<\u0010\u0016R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020>0=8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B0=8&X¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010@R,\u0010J\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020H0F0B0=8&X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010@R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K0=8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010@R\u001c\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0N8&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR$\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bW\u0010X\"\u0004\bY\u0010!¨\u0006Z"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapterManager;", "", "", "position", "getDataForIndex", "(I)Ljava/lang/Object;", "", "offerId", "", "isBargainFare", "getDataForOfferId", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getViewType", "(I)I", "getSectionPosition", "getTotalCount", "()I", "", "setupPriceAlertStatusSubscription", "()V", "numberOfListItemsNeeded", "setupOneKeyLoyaltyCardCount", "(I)V", "setupPriceInsightsCardCount", "setupBookingServicingCard", "", "getDataViewTypeList", "()Ljava/util/List;", "removeFlexSearchComponent", "dispose", "Lkotlin/Function0;", "onQuickFilterLoaded", "setupQuickFilter", "(Lkotlin/jvm/functions/Function0;)V", "shouldShowQualtricsSurvey", "(I)Z", "Lcom/expedia/flights/data/FlightsBRLResultState;", "data", "setFlightsBRLResultData", "(Lcom/expedia/flights/data/FlightsBRLResultState;)V", "Lwr/cf$x;", "onViewedAnalyticsList", "sendImpression", "(Ljava/util/List;)V", "Llq/q2;", "getBestSortDisplayedAnalyticsData", "()Llq/q2;", "flightsAnalytics", "(Llq/q2;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setFlightsNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "addFlexSearchComponent", Element.JSON_PROPERTY_KEY, "isExpanded", "toggleExpandElements", "(Ljava/lang/String;Z)V", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "setLegNumber", "Lvt3/b;", "Lcom/expedia/flights/search/params/FlightsSearch;", "getDataSubject", "()Lvt3/b;", "dataSubject", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lp43/c;", "getStepIndicatorDataSubject", "stepIndicatorDataSubject", "Lkotlin/Pair;", "Lj62/a;", "Lk62/b;", "getPackagesNearbyAirportsDataSubject", "packagesNearbyAirportsDataSubject", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "getCustomerNotificationDataSubject", "customerNotificationDataSubject", "Law3/e0;", "Lcom/expedia/flights/search/params/FlightSCIndexMapper;", "getSponsoredContentFlightsBRLPlacement", "()Law3/e0;", "sponsoredContentFlightsBRLPlacement", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "getOnQuickFilterLoaded", "()Lkotlin/jvm/functions/Function0;", "setOnQuickFilterLoaded", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsResultsAdapterManager {
    void addFlexSearchComponent();

    void dispose();

    FlightsAnalytics getBestSortDisplayedAnalyticsData();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    C78332b<CustomerNotificationsData> getCustomerNotificationDataSubject();

    @NotNull
    Object getDataForIndex(int position);

    Object getDataForOfferId(@NotNull String str, boolean z14, @NotNull Continuation<Object> continuation);

    @NotNull
    C78332b<FlightsSearch> getDataSubject();

    @NotNull
    List<Integer> getDataViewTypeList();

    Function0<Unit> getOnQuickFilterLoaded();

    @NotNull
    C78332b<EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>>> getPackagesNearbyAirportsDataSubject();

    int getSectionPosition(int position);

    @NotNull
    InterfaceC5597e0<FlightSCIndexMapper> getSponsoredContentFlightsBRLPlacement();

    @NotNull
    C78332b<EGResult<StepIndicatorData>> getStepIndicatorDataSubject();

    int getTotalCount();

    int getViewType(int position);

    void removeFlexSearchComponent();

    void sendImpression(@NotNull List<FlightsStandardOffer.OnViewedAnalyticsList> onViewedAnalyticsList);

    void sendImpression(@NotNull FlightsAnalytics flightsAnalytics);

    void setFlightsBRLResultData(@NotNull FlightsBRLResultState data);

    void setFlightsNavigationSource(@NotNull FlightsNavigationSource navigationSource);

    void setLegNumber(int legNumber);

    void setOnQuickFilterLoaded(Function0<Unit> function0);

    void setupBookingServicingCard();

    void setupOneKeyLoyaltyCardCount(int numberOfListItemsNeeded);

    void setupPriceAlertStatusSubscription();

    void setupPriceInsightsCardCount(int numberOfListItemsNeeded);

    void setupQuickFilter(@NotNull Function0<Unit> onQuickFilterLoaded);

    boolean shouldShowQualtricsSurvey(int position);

    void toggleExpandElements(@NotNull String key, boolean isExpanded);
}
