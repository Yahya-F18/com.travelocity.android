package com.expedia.flights.network.extensions;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.flights.network.data.FlightsResultsBanner;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import md0.l41;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p415lq.FlightsAnalytics;
import p415lq.FlightsPlacard;
import p587rx.APIClientAnalytics;
import p587rx.APIClientSideErrorRepresentationDialog;
import p714wr.FlightsClientSideAnalyticsFragment;
import p714wr.FlightsFlexibleSearchResultCell;
import p714wr.FlightsNextJourneyCriteriaValues;
import ro.AndroidFlightsResultsFlightsSearchQuery;

/* compiled from: FlightsSearchGraphQLExtensions.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000f*\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000f*\u00020\u0014¢\u0006\u0004\b\u0012\u0010\u0015\u001a#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000f*\u00020\u0016¢\u0006\u0004\b\u0012\u0010\u0017\u001a#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000f*\u00020\u0018¢\u0006\u0004\b\u0012\u0010\u0019\u001a#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000f*\u00020\u001a¢\u0006\u0004\b\u0012\u0010\u001b\u001a#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000f*\u00020\u001c¢\u0006\u0004\b\u0012\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lro/c$a;", "Lcom/expedia/flights/network/data/FlightsResultsBanner;", "toFlightsResultsBanner", "(Lro/c$a;)Lcom/expedia/flights/network/data/FlightsResultsBanner;", "Lwr/m8;", "", "isSelected", "(Lwr/m8;)Z", "isCheapestResult", "isPriceUnavailable", "Lwr/xa$a;", "Lorg/joda/time/LocalDate;", "toLocalDate", "(Lwr/xa$a;)Lorg/joda/time/LocalDate;", "Llq/q2;", "", "Lkotlin/Pair;", "", "toAnalytics", "(Llq/q2;)Ljava/util/List;", "Lke/l;", "(Lke/l;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)Ljava/util/List;", "Lwr/m5;", "(Lwr/m5;)Ljava/util/List;", "Lrx/c;", "(Lrx/c;)Ljava/util/List;", "Lrx/e$c;", "(Lrx/e$c;)Ljava/util/List;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSearchGraphQLExtensionsKt {

    /* compiled from: FlightsSearchGraphQLExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[l41.values().length];
            try {
                iArr[l41.f194800i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l41.f194803l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l41.f194801j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l41.f194804m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean isCheapestResult(@NotNull FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexibleSearchResultCell, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[flightsFlexibleSearchResultCell.getTheme().ordinal()];
        return i14 == 1 || i14 == 2;
    }

    public static final boolean isPriceUnavailable(@NotNull FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexibleSearchResultCell, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[flightsFlexibleSearchResultCell.getTheme().ordinal()];
        return i14 == 3 || i14 == 4;
    }

    public static final boolean isSelected(@NotNull FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell) {
        Intrinsics.checkNotNullParameter(flightsFlexibleSearchResultCell, "<this>");
        return flightsFlexibleSearchResultCell.getTheme() == l41.f194802k || flightsFlexibleSearchResultCell.getTheme() == l41.f194805n || flightsFlexibleSearchResultCell.getTheme() == l41.f194804m || flightsFlexibleSearchResultCell.getTheme() == l41.f194803l;
    }

    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull FlightsAnalytics flightsAnalytics) {
        Intrinsics.checkNotNullParameter(flightsAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(flightsAnalytics.getReferrerId(), flightsAnalytics.getLinkName()));
    }

    @NotNull
    public static final FlightsResultsBanner toFlightsResultsBanner(@NotNull AndroidFlightsResultsFlightsSearchQuery.Banner banner) {
        String id4;
        FlightsPlacard.Icon icon;
        Intrinsics.checkNotNullParameter(banner, "<this>");
        FlightsPlacard.OnFlightsIconPlacard onFlightsIconPlacard = banner.getFlightsPlacard().getOnFlightsIconPlacard();
        String message = banner.getFlightsPlacard().getFlightsPlacardFields().getMessage();
        if (onFlightsIconPlacard == null || (icon = onFlightsIconPlacard.getIcon()) == null || (id4 = icon.getId()) == null) {
            id4 = "";
        }
        return new FlightsResultsBanner(message, id4);
    }

    @NotNull
    public static final LocalDate toLocalDate(@NotNull FlightsNextJourneyCriteriaValues.DepartureDate departureDate) {
        Intrinsics.checkNotNullParameter(departureDate, "<this>");
        return new LocalDate(departureDate.getYear(), departureDate.getMonth(), departureDate.getDay());
    }

    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName()));
    }

    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull FilterAnalytics filterAnalytics) {
        Intrinsics.checkNotNullParameter(filterAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(filterAnalytics.getReferrerId(), filterAnalytics.getLinkName()));
    }

    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull FlightsClientSideAnalyticsFragment flightsClientSideAnalyticsFragment) {
        Intrinsics.checkNotNullParameter(flightsClientSideAnalyticsFragment, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(flightsClientSideAnalyticsFragment.getReferrerId(), flightsClientSideAnalyticsFragment.getLinkName()));
    }

    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull APIClientAnalytics aPIClientAnalytics) {
        Intrinsics.checkNotNullParameter(aPIClientAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(aPIClientAnalytics.getReferrerId(), aPIClientAnalytics.getLinkName()));
    }

    @NotNull
    public static final List<Pair<String, String>> toAnalytics(@NotNull APIClientSideErrorRepresentationDialog.DisplayAnalytics displayAnalytics) {
        Intrinsics.checkNotNullParameter(displayAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(displayAnalytics.getReferrerId(), displayAnalytics.getEvent()));
    }
}
