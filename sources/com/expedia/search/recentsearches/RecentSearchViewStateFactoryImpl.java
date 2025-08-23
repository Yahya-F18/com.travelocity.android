package com.expedia.search.recentsearches;

import com.expedia.bookings.androidcommon.action.RetryAction;
import com.expedia.bookings.androidcommon.sharedui.ButtonListItem;
import com.expedia.bookings.androidcommon.uilistitem.EmptyStateListItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.sdui.trips.SDUITripsActionList;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesError;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.search.C17832R;
import com.expedia.search.p141vo.RecentSearchViewState;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchViewStateFactory.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/search/recentsearches/RecentSearchViewStateFactoryImpl;", "Lcom/expedia/search/recentsearches/RecentSearchViewStateFactory;", "subsectionFactory", "Lcom/expedia/search/recentsearches/RecentSearchSubsectionFactory;", "emptyStateFactory", "Lcom/expedia/search/recentsearches/RecentSearchEmptyStateItemFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/search/recentsearches/RecentSearchSubsectionFactory;Lcom/expedia/search/recentsearches/RecentSearchEmptyStateItemFactory;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "createViewState", "Lcom/expedia/search/vo/RecentSearchViewState;", "loadStatus", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "recentSearches", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", IdentifiersLandingPage.TEST_TAG_LOADING, "Lcom/expedia/search/vo/RecentSearchViewState$Loading;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RecentSearchViewStateFactoryImpl implements RecentSearchViewStateFactory {
    public static final int $stable = 8;

    @NotNull
    private final RecentSearchEmptyStateItemFactory emptyStateFactory;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final RecentSearchSubsectionFactory subsectionFactory;

    public RecentSearchViewStateFactoryImpl(@NotNull RecentSearchSubsectionFactory subsectionFactory, @NotNull RecentSearchEmptyStateItemFactory emptyStateFactory, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(subsectionFactory, "subsectionFactory");
        Intrinsics.checkNotNullParameter(emptyStateFactory, "emptyStateFactory");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.subsectionFactory = subsectionFactory;
        this.emptyStateFactory = emptyStateFactory;
        this.stringSource = stringSource;
    }

    private final RecentSearchViewState.Loading loading() {
        return new RecentSearchViewState.Loading("recent_search_loading_state", null);
    }

    @Override // com.expedia.search.recentsearches.RecentSearchViewStateFactory
    @NotNull
    public RecentSearchViewState createViewState(@NotNull EGResult<? extends SDUITripsRecentSearches> loadStatus, SDUITripsRecentSearchesSuccess recentSearches) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        if (recentSearches == null) {
            if (loadStatus instanceof EGResult.Loading) {
                return loading();
            }
            if (loadStatus instanceof EGResult.Error) {
                return new RecentSearchViewState.Message("recent_search_section", this.stringSource.fetch(C17832R.string.recent_section_title), new EmptyStateListItem("recent_search_message", this.stringSource.fetch(C17832R.string.recent_search_error), "", new DrawableResource.ResIdHolder(C18515R.drawable.icon__search, null, false, 6, null), new ButtonListItem(this.stringSource.fetch(C17832R.string.recent_search_try_again_button), null, new RetryAction(new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null)))));
            }
            if (!(loadStatus instanceof EGResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            SDUITripsRecentSearches sDUITripsRecentSearches = (SDUITripsRecentSearches) ((EGResult.Success) loadStatus).getData();
            if (sDUITripsRecentSearches instanceof SDUITripsRecentSearchesError) {
                SDUITripsRecentSearchesError sDUITripsRecentSearchesError = (SDUITripsRecentSearchesError) sDUITripsRecentSearches;
                return new RecentSearchViewState.Message("recent_search_section", sDUITripsRecentSearchesError.getTitle(), this.emptyStateFactory.createEmptyStateItem(sDUITripsRecentSearchesError.getMessage()));
            }
            if (sDUITripsRecentSearches instanceof SDUITripsRecentSearchesSuccess) {
                return loading();
            }
            throw new NoWhenBranchMatchedException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String heading = recentSearches.getHeading();
        List<SDUITripsActionList> elements = recentSearches.getElements();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(elements, 10));
        for (SDUITripsActionList sDUITripsActionList : elements) {
            linkedHashMap.put(sDUITripsActionList.getHeading(), Integer.valueOf(((Number) linkedHashMap.getOrDefault(sDUITripsActionList.getHeading(), 0)).intValue() + 1));
            arrayList.add(this.subsectionFactory.createSubsection(sDUITripsActionList, sDUITripsActionList.getHeading() + "_" + C41077t.m123591k(linkedHashMap, sDUITripsActionList.getHeading())));
        }
        return new RecentSearchViewState.Items("recent_search_section", heading, arrayList);
    }
}
