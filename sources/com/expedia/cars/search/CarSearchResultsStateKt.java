package com.expedia.cars.search;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.cars.C13193R;
import com.expedia.cars.analytics.NoResultsView;
import com.expedia.cars.utils.AnalyticsExtensionsKt;
import ke.ClientSideAnalytics;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import tl.CarAnalytics;

/* compiled from: CarSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lrl/f$j;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/cars/search/CarsErrorContent;", "error", "(Lrl/f$j;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Lcom/expedia/cars/search/CarsErrorContent;", "defaultError", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Lcom/expedia/cars/search/CarsErrorContent;", "Lke/w3;", "Lcom/expedia/cars/search/Action;", "resetButtonAction", "(Lke/w3;)Lcom/expedia/cars/search/Action;", "defaultAction", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Lcom/expedia/cars/search/Action;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarSearchResultsStateKt {
    @NotNull
    public static final Action defaultAction(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new Action(stringSource.fetch(C13193R.string.car_fare_finder_change_search_button), stringSource.fetch(C13193R.string.car_fare_finder_change_search_button), new CarAnalytics("", NoResultsView.ACTION_LINK_NAME, NoResultsView.ACTION_REFERRER_ID));
    }

    @NotNull
    public static final CarsErrorContent defaultError(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new CarsErrorContent(stringSource.fetch(C10001R.string.st_error_state_title_call_failure), stringSource.fetch(C10001R.string.st_error_state_message), new C65668f.Icon("", new Icon(ClickstreamConstants.SEARCH_CATEGORY, ClickstreamConstants.SEARCH_CATEGORY, null, "icon__search", null, null, null)), new Action(stringSource.fetch(C10001R.string.retry), stringSource.fetch(C10001R.string.retry), null), null, null, CarsErrorType.UNKNOWN, null, 176, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019a  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.cars.search.CarsErrorContent error(@org.jetbrains.annotations.NotNull p579rl.C65668f.CarsErrorContent r20, @org.jetbrains.annotations.NotNull com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r21) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.CarSearchResultsStateKt.error(rl.f$j, com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource):com.expedia.cars.search.CarsErrorContent");
    }

    @NotNull
    public static final Action resetButtonAction(@NotNull UiPrimaryButton uiPrimaryButton) {
        UiPrimaryButton.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(uiPrimaryButton, "<this>");
        String primary = uiPrimaryButton.getPrimary();
        if (primary == null) {
            primary = "";
        }
        String accessibility = uiPrimaryButton.getAccessibility();
        UiPrimaryButton.Action action = uiPrimaryButton.getAction();
        return new Action(primary, accessibility, (action == null || (analytics = action.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) ? null : AnalyticsExtensionsKt.toCarAnalytics(clientSideAnalytics));
    }
}
