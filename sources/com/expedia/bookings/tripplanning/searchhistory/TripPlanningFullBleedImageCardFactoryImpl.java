package com.expedia.bookings.tripplanning.searchhistory;

import android.content.Context;
import com.expedia.android.design.component.UDSImageMissingDrawable;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.trip.TripLaunchTracking;
import com.expedia.bookings.launch.tripplanning.SearchedTripExtensionsKt;
import com.expedia.bookings.sdui.SearchedTrip;
import com.expedia.bookings.sdui.factory.TripPlanningFullBleedImageCardFactory;
import com.expedia.bookings.tripplanning.TripPlanningFullBleedImageViewModel;
import com.expedia.bookings.tripplanning.TripPlanningRouter;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningFullBleedImageCardFactoryImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/searchhistory/TripPlanningFullBleedImageCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripPlanningFullBleedImageCardFactory;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tripplanning/TripPlanningRouter;", "router", "Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "tripLaunchTracking", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tripplanning/TripPlanningRouter;Lcom/expedia/bookings/launch/trip/TripLaunchTracking;)V", "Lcom/expedia/bookings/sdui/SearchedTrip;", UrlParamsAndKeys.tripParam, "", "position", "Lj23/d$e0;", "create", "(Lcom/expedia/bookings/sdui/SearchedTrip;I)Lj23/d$e0;", "Landroid/content/Context;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/tripplanning/TripPlanningRouter;", "Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripPlanningFullBleedImageCardFactoryImpl implements TripPlanningFullBleedImageCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final TripPlanningRouter router;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripLaunchTracking tripLaunchTracking;

    public TripPlanningFullBleedImageCardFactoryImpl(@NotNull Context context, @NotNull StringSource stringSource, @NotNull TripPlanningRouter router, @NotNull TripLaunchTracking tripLaunchTracking) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(tripLaunchTracking, "tripLaunchTracking");
        this.context = context;
        this.stringSource = stringSource;
        this.router = router;
        this.tripLaunchTracking = tripLaunchTracking;
    }

    @Override // com.expedia.bookings.sdui.factory.TripPlanningFullBleedImageCardFactory
    @NotNull
    public AbstractC36062d.FullBleedImage create(@NotNull SearchedTrip trip, int position) {
        Intrinsics.checkNotNullParameter(trip, "trip");
        String imageUrl = trip.getImageUrl();
        TripPlanningFullBleedImageViewModel tripPlanningFullBleedImageViewModel = new TripPlanningFullBleedImageViewModel(imageUrl != null ? new DrawableResource.UrlHolder(imageUrl, null, false, 4, null) : new DrawableResource.DrawableHolder(new UDSImageMissingDrawable(this.context), null, 2, null), trip.getTripName(), SearchedTripExtensionsKt.getDateRange(trip, this.stringSource), trip.getTripName(), SearchedTripExtensionsKt.getSearchHistoryFilter(trip), this.router, this.tripLaunchTracking, null, 128, null);
        tripPlanningFullBleedImageViewModel.setPosition(position);
        return new AbstractC36062d.FullBleedImage(tripPlanningFullBleedImageViewModel);
    }
}
