package com.expedia.bookings.launch.tripplanning;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.SearchedTrip;
import com.expedia.bookings.tripplanning.TripPlanningRouter;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningCardViewModelFactory.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/launch/tripplanning/TripPlanningCardViewModelFactoryImpl;", "Lcom/expedia/bookings/launch/tripplanning/TripPlanningCardViewModelFactory;", "tripPlanningRouter", "Lcom/expedia/bookings/tripplanning/TripPlanningRouter;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "tripPlanningTracking", "Lcom/expedia/bookings/launch/tripplanning/TripPlanningTracking;", "<init>", "(Lcom/expedia/bookings/tripplanning/TripPlanningRouter;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/launch/tripplanning/TripPlanningTracking;)V", "create", "Lcom/expedia/bookings/launch/tripplanning/TripPlanningCardViewModel;", "searchedTrip", "Lcom/expedia/bookings/sdui/SearchedTrip;", "getContentDescription", "", TextNodeElement.JSON_PROPERTY_TEXT, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripPlanningCardViewModelFactoryImpl implements TripPlanningCardViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripPlanningRouter tripPlanningRouter;

    @NotNull
    private final TripPlanningTracking tripPlanningTracking;

    public TripPlanningCardViewModelFactoryImpl(@NotNull TripPlanningRouter tripPlanningRouter, @NotNull StringSource stringSource, @NotNull TripPlanningTracking tripPlanningTracking) {
        Intrinsics.checkNotNullParameter(tripPlanningRouter, "tripPlanningRouter");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tripPlanningTracking, "tripPlanningTracking");
        this.tripPlanningRouter = tripPlanningRouter;
        this.stringSource = stringSource;
        this.tripPlanningTracking = tripPlanningTracking;
    }

    private final String getContentDescription(String text) {
        return this.stringSource.template(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE).put("button_label", text).format().toString();
    }

    @Override // com.expedia.bookings.launch.tripplanning.TripPlanningCardViewModelFactory
    @NotNull
    public TripPlanningCardViewModel create(@NotNull SearchedTrip searchedTrip) {
        Intrinsics.checkNotNullParameter(searchedTrip, "searchedTrip");
        String dateRange = SearchedTripExtensionsKt.getDateRange(searchedTrip, this.stringSource);
        String dateRangeContDesc = SearchedTripExtensionsKt.getDateRangeContDesc(searchedTrip, this.stringSource);
        return new TripPlanningCardViewModel(searchedTrip.getTripName(), dateRange, SearchedTripExtensionsKt.getDrawableProvider(searchedTrip), getContentDescription(searchedTrip.getTripName() + ", " + dateRangeContDesc), SearchedTripExtensionsKt.getSearchHistoryFilter(searchedTrip), this.tripPlanningTracking, this.tripPlanningRouter, searchedTrip.getTripName());
    }
}
