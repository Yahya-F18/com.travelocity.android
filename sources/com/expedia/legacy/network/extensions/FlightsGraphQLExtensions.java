package com.expedia.legacy.network.extensions;

import com.expedia.legacy.data.FlexibleSearchResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p517pq.ChangeFlightDialogFragment;
import p517pq.FlightsStandardFareFragment;
import p573rf.AndroidFlightsFlexOWFlightsSearchQuery;
import p714wr.FlightsFlexibleSearchResultCell;
import p714wr.FlightsNextJourneyCriteriaValues;

/* compiled from: FlightsGraphQLExtensions.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\b\u001a2\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0005j\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007`\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u0006*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010'\u001a\u00020&*\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010+\u001a\u00020**\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010'\u001a\u00020.*\u00020-H\u0002¢\u0006\u0004\b'\u0010/J\u0011\u00102\u001a\u000201*\u000200¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\u0004\u0018\u000105*\u0004\u0018\u000104¢\u0006\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lcom/expedia/legacy/network/extensions/FlightsGraphQLExtensions;", "", "<init>", "()V", "Lrf/a$g;", "Ljava/util/ArrayList;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult;", "Lkotlin/collections/ArrayList;", "toResultsGrid", "(Lrf/a$g;)Ljava/util/ArrayList;", "Lrf/a$d;", "toFlexCellResult", "(Lrf/a$d;)Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult;", "Lwr/m8$e;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues;", "toNextJourneyCriteriaValues", "(Lwr/m8$e;)Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues;", "Lwr/xa$b;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria;", "toNextJourneyCriteria", "(Lwr/xa$b;)Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria;", "Lwr/xa$a;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria$DepartureDate;", "toDepartureDate", "(Lwr/xa$a;)Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$FlightsNextJourneyCriteriaValues$JourneyCriteria$DepartureDate;", "Lwr/m8$d;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain;", "toDomain", "(Lwr/m8$d;)Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain;", "Lwr/m8$f;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price;", "toPrice", "(Lwr/m8$f;)Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price;", "Lwr/m8$c;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price$CurrencyInfo;", "toCurrencyInfo", "(Lwr/m8$c;)Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Domain$Price$CurrencyInfo;", "Lwr/m8$b;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Analytics;", "toAnalytics", "(Lwr/m8$b;)Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Analytics;", "Lwr/m8$a;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Accessibility;", "toAccessibility", "(Lwr/m8$a;)Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult$Accessibility;", "Lrf/a$a;", "Lcom/expedia/legacy/data/FlexibleSearchResponse$Analytics;", "(Lrf/a$a;)Lcom/expedia/legacy/data/FlexibleSearchResponse$Analytics;", "Lrf/a$e;", "Lcom/expedia/legacy/data/FlexibleSearchResponse;", "toFlexibleSearchResponse", "(Lrf/a$e;)Lcom/expedia/legacy/data/FlexibleSearchResponse;", "Lpq/e;", "Lpq/e0$c;", "toDialogData", "(Lpq/e;)Lpq/e0$c;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsGraphQLExtensions {
    public static final int $stable = 0;

    @NotNull
    public static final FlightsGraphQLExtensions INSTANCE = new FlightsGraphQLExtensions();

    private FlightsGraphQLExtensions() {
    }

    private final FlexibleSearchResponse.FlexCellResult.Accessibility toAccessibility(FlightsFlexibleSearchResultCell.Accessibility aVar) {
        FlexibleSearchResponse.FlexCellResult.Accessibility accessibility = new FlexibleSearchResponse.FlexCellResult.Accessibility();
        accessibility.setDepartureDate(aVar.getDepartureDate());
        accessibility.setPrice(aVar.getPrice());
        return accessibility;
    }

    private final FlexibleSearchResponse.FlexCellResult.Analytics toAnalytics(FlightsFlexibleSearchResultCell.Analytics bVar) {
        FlexibleSearchResponse.FlexCellResult.Analytics analytics = new FlexibleSearchResponse.FlexCellResult.Analytics();
        analytics.setDepartureDateDifferential(bVar.getDepartureDateDifferential());
        analytics.setPriceDifferential(bVar.getPriceDifferential());
        return analytics;
    }

    private final FlexibleSearchResponse.FlexCellResult.Domain.Price.CurrencyInfo toCurrencyInfo(FlightsFlexibleSearchResultCell.CurrencyInfo cVar) {
        FlexibleSearchResponse.FlexCellResult.Domain.Price.CurrencyInfo currencyInfo = new FlexibleSearchResponse.FlexCellResult.Domain.Price.CurrencyInfo();
        currencyInfo.setSymbol(cVar.getSymbol());
        currencyInfo.setCode(cVar.getCode());
        return currencyInfo;
    }

    private final FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues.JourneyCriteria.DepartureDate toDepartureDate(FlightsNextJourneyCriteriaValues.DepartureDate departureDate) {
        FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues.JourneyCriteria.DepartureDate departureDate2 = new FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues.JourneyCriteria.DepartureDate();
        departureDate2.setDay(departureDate.getDay());
        departureDate2.setMonth(departureDate.getMonth());
        departureDate2.setYear(departureDate.getYear());
        return departureDate2;
    }

    private final FlexibleSearchResponse.FlexCellResult.Domain toDomain(FlightsFlexibleSearchResultCell.Domain dVar) {
        FlexibleSearchResponse.FlexCellResult.Domain domain = new FlexibleSearchResponse.FlexCellResult.Domain();
        domain.setPrice(INSTANCE.toPrice(dVar.getPrice()));
        return domain;
    }

    private final FlexibleSearchResponse.FlexCellResult toFlexCellResult(AndroidFlightsFlexOWFlightsSearchQuery.FlexCellResult flexCellResult) {
        FlightsFlexibleSearchResultCell.NextSearchCriteria eVarM254676e;
        FlightsFlexibleSearchResultCell.Domain dVarM254674c;
        FlightsFlexibleSearchResultCell.Analytics bVarM254673b;
        FlightsFlexibleSearchResultCell.Accessibility aVarM254672a;
        FlexibleSearchResponse.FlexCellResult flexCellResult2 = new FlexibleSearchResponse.FlexCellResult();
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell = flexCellResult.getFlightsFlexibleSearchResultCell();
        FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues nextJourneyCriteriaValues = null;
        flexCellResult2.setValueText(flightsFlexibleSearchResultCell != null ? flightsFlexibleSearchResultCell.getValueText() : null);
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell2 = flexCellResult.getFlightsFlexibleSearchResultCell();
        flexCellResult2.setLabelText(flightsFlexibleSearchResultCell2 != null ? flightsFlexibleSearchResultCell2.getLabelText() : null);
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell3 = flexCellResult.getFlightsFlexibleSearchResultCell();
        flexCellResult2.setTheme(flightsFlexibleSearchResultCell3 != null ? flightsFlexibleSearchResultCell3.getTheme() : null);
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell4 = flexCellResult.getFlightsFlexibleSearchResultCell();
        flexCellResult2.setAccessibility((flightsFlexibleSearchResultCell4 == null || (aVarM254672a = flightsFlexibleSearchResultCell4.getAccessibility()) == null) ? null : INSTANCE.toAccessibility(aVarM254672a));
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell5 = flexCellResult.getFlightsFlexibleSearchResultCell();
        flexCellResult2.setAnalytics((flightsFlexibleSearchResultCell5 == null || (bVarM254673b = flightsFlexibleSearchResultCell5.getAnalytics()) == null) ? null : INSTANCE.toAnalytics(bVarM254673b));
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell6 = flexCellResult.getFlightsFlexibleSearchResultCell();
        flexCellResult2.setDomain((flightsFlexibleSearchResultCell6 == null || (dVarM254674c = flightsFlexibleSearchResultCell6.getDomain()) == null) ? null : INSTANCE.toDomain(dVarM254674c));
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell7 = flexCellResult.getFlightsFlexibleSearchResultCell();
        if (flightsFlexibleSearchResultCell7 != null && (eVarM254676e = flightsFlexibleSearchResultCell7.getNextSearchCriteria()) != null) {
            nextJourneyCriteriaValues = INSTANCE.toNextJourneyCriteriaValues(eVarM254676e);
        }
        flexCellResult2.setNextJourneyCriteriaValues(nextJourneyCriteriaValues);
        return flexCellResult2;
    }

    private final FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues.JourneyCriteria toNextJourneyCriteria(FlightsNextJourneyCriteriaValues.JourneyCriterium journeyCriterium) {
        FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues.JourneyCriteria journeyCriteria = new FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues.JourneyCriteria();
        journeyCriteria.setDestination(journeyCriterium.getDestination());
        journeyCriteria.setDepartureDate(INSTANCE.toDepartureDate(journeyCriterium.getDepartureDate()));
        journeyCriteria.setOrigin(journeyCriterium.getOrigin());
        return journeyCriteria;
    }

    private final FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues toNextJourneyCriteriaValues(FlightsFlexibleSearchResultCell.NextSearchCriteria eVar) {
        List<FlightsNextJourneyCriteriaValues.JourneyCriterium> listM255497a;
        FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues.JourneyCriteria nextJourneyCriteria;
        FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues flightsNextJourneyCriteriaValues = new FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues();
        ArrayList<FlexibleSearchResponse.FlexCellResult.FlightsNextJourneyCriteriaValues.JourneyCriteria> arrayList = new ArrayList<>();
        FlightsNextJourneyCriteriaValues flightsNextJourneyCriteriaValuesM254687a = eVar.getFlightsNextJourneyCriteriaValues();
        if (flightsNextJourneyCriteriaValuesM254687a != null && (listM255497a = flightsNextJourneyCriteriaValuesM254687a.m255497a()) != null) {
            for (FlightsNextJourneyCriteriaValues.JourneyCriterium journeyCriterium : listM255497a) {
                if (journeyCriterium != null && (nextJourneyCriteria = INSTANCE.toNextJourneyCriteria(journeyCriterium)) != null) {
                    arrayList.add(nextJourneyCriteria);
                }
            }
        }
        flightsNextJourneyCriteriaValues.setJourneyCriteria(arrayList);
        return flightsNextJourneyCriteriaValues;
    }

    private final FlexibleSearchResponse.FlexCellResult.Domain.Price toPrice(FlightsFlexibleSearchResultCell.Price fVar) {
        FlexibleSearchResponse.FlexCellResult.Domain.Price price = new FlexibleSearchResponse.FlexCellResult.Domain.Price();
        price.setAmount(Double.valueOf(fVar.getAmount()));
        FlightsFlexibleSearchResultCell.CurrencyInfo cVarM254690b = fVar.getCurrencyInfo();
        price.setCurrencyInfo(cVarM254690b != null ? INSTANCE.toCurrencyInfo(cVarM254690b) : null);
        return price;
    }

    private final ArrayList<ArrayList<FlexibleSearchResponse.FlexCellResult>> toResultsGrid(AndroidFlightsFlexOWFlightsSearchQuery.ResultsGrid resultsGrid) {
        ArrayList<ArrayList<FlexibleSearchResponse.FlexCellResult>> arrayList = new ArrayList<>();
        int i14 = 0;
        for (Object obj : resultsGrid.m204394a()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(new ArrayList<>());
            int i16 = 0;
            for (Object obj2 : (List) obj) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                arrayList.get(i14).add(i16, INSTANCE.toFlexCellResult((AndroidFlightsFlexOWFlightsSearchQuery.FlexCellResult) obj2));
                i16 = i17;
            }
            i14 = i15;
        }
        return arrayList;
    }

    public final FlightsStandardFareFragment.ChangeFlightDialog toDialogData(ChangeFlightDialogFragment changeFlightDialogFragment) {
        String linkName;
        String referrerId;
        String str;
        FlightsAnalytics flightsAnalytics;
        FlightsAnalytics flightsAnalytics2;
        if (changeFlightDialogFragment == null) {
            return null;
        }
        String message = changeFlightDialogFragment.getMessage();
        String title = changeFlightDialogFragment.getTitle();
        ChangeFlightDialogFragment.DisplayedAnalytics displayedAnalytics = changeFlightDialogFragment.getDisplayedAnalytics();
        String str2 = "";
        if (displayedAnalytics == null || (flightsAnalytics2 = displayedAnalytics.getFlightsAnalytics()) == null || (linkName = flightsAnalytics2.getLinkName()) == null) {
            linkName = "";
        }
        ChangeFlightDialogFragment.DisplayedAnalytics displayedAnalytics2 = changeFlightDialogFragment.getDisplayedAnalytics();
        if (displayedAnalytics2 == null || (flightsAnalytics = displayedAnalytics2.getFlightsAnalytics()) == null || (referrerId = flightsAnalytics.getReferrerId()) == null) {
            referrerId = "";
        }
        FlightsAnalytics flightsAnalytics3 = new FlightsAnalytics(referrerId, linkName);
        ChangeFlightDialogFragment.DisplayedAnalytics displayedAnalytics3 = changeFlightDialogFragment.getDisplayedAnalytics();
        if (displayedAnalytics3 != null && (str = displayedAnalytics3.get__typename()) != null) {
            str2 = str;
        }
        ChangeFlightDialogFragment.DisplayedAnalytics displayedAnalytics4 = new ChangeFlightDialogFragment.DisplayedAnalytics(str2, flightsAnalytics3);
        List<ChangeFlightDialogFragment.Action> listM190020a = changeFlightDialogFragment.m190020a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM190020a, 10));
        for (ChangeFlightDialogFragment.Action action : listM190020a) {
            arrayList.add(new ChangeFlightDialogFragment.Action(action.get__typename(), action.getFlightsAction()));
        }
        return new FlightsStandardFareFragment.ChangeFlightDialog("ChangeFlightDialog", new ChangeFlightDialogFragment(title, message, changeFlightDialogFragment.getAnimation(), displayedAnalytics4, arrayList));
    }

    @NotNull
    public final FlexibleSearchResponse toFlexibleSearchResponse(@NotNull AndroidFlightsFlexOWFlightsSearchQuery.FlexibleSearchResponse flexibleSearchResponse) {
        Intrinsics.checkNotNullParameter(flexibleSearchResponse, "<this>");
        FlexibleSearchResponse flexibleSearchResponse2 = new FlexibleSearchResponse();
        flexibleSearchResponse2.setTitle(flexibleSearchResponse.getTitle());
        flexibleSearchResponse2.setTitleAccessibility(flexibleSearchResponse.getTitleAccessibility());
        FlightsGraphQLExtensions flightsGraphQLExtensions = INSTANCE;
        flexibleSearchResponse2.setAnalytics(flightsGraphQLExtensions.toAnalytics(flexibleSearchResponse.getAnalytics()));
        flexibleSearchResponse2.setResultsGrid(flightsGraphQLExtensions.toResultsGrid(flexibleSearchResponse.getResultsGrid()));
        return flexibleSearchResponse2;
    }

    private final FlexibleSearchResponse.Analytics toAnalytics(AndroidFlightsFlexOWFlightsSearchQuery.Analytics analytics) {
        FlexibleSearchResponse.Analytics analytics2 = new FlexibleSearchResponse.Analytics();
        analytics2.setPriceFillRate(analytics.getPriceFillRate());
        return analytics2;
    }
}
