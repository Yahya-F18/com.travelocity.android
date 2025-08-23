package com.expedia.bookings.storefront.trips;

import android.content.Context;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.action.NavigateToFilteredTripsAction;
import com.expedia.bookings.androidcommon.action.NavigateToTripOverviewAction;
import com.expedia.bookings.androidcommon.action.NavigateToTripOverviewFromHomeCarouselAction;
import com.expedia.bookings.androidcommon.action.NavigateToTripPlanningAction;
import com.expedia.bookings.androidcommon.action.NavigateToTripsScreenAction;
import com.expedia.bookings.androidcommon.action.NavigateToUpcomingAndPotentialTripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.sharedui.TripsFullBleedImageCardItem;
import com.expedia.bookings.extensions.MiscExtensionsKt;
import com.expedia.bookings.p090vo.SearchHistoryFilter;
import com.expedia.bookings.sdui.SearchedTrip;
import com.expedia.bookings.sdui.SearchedTripKt;
import com.expedia.bookings.tripplanning.TripPlanningRouter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.zy4;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToTripsScreenHandlerImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandlerImpl;", "Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;", "analyticsLogger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "navEventProducer", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripPlanningRouter", "Lcom/expedia/bookings/tripplanning/TripPlanningRouter;", "<init>", "(Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/tripplanning/TripPlanningRouter;)V", "handleTripsAction", "", "action", "Lcom/expedia/bookings/androidcommon/action/NavigateToTripsScreenAction;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class NavigateToTripsScreenHandlerImpl implements NavigateToTripsScreenHandler {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final TripsNavigationEventProducer navEventProducer;

    @NotNull
    private final TripPlanningRouter tripPlanningRouter;

    public NavigateToTripsScreenHandlerImpl(@NotNull AnalyticsLogger analyticsLogger, @NotNull TripsNavigationEventProducer navEventProducer, @NotNull TripPlanningRouter tripPlanningRouter) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(navEventProducer, "navEventProducer");
        Intrinsics.checkNotNullParameter(tripPlanningRouter, "tripPlanningRouter");
        this.analyticsLogger = analyticsLogger;
        this.navEventProducer = navEventProducer;
        this.tripPlanningRouter = tripPlanningRouter;
    }

    @Override // com.expedia.bookings.storefront.trips.NavigateToTripsScreenHandler
    public void handleTripsAction(@NotNull NavigateToTripsScreenAction action, @NotNull Context context) {
        TripsViewArgs potential;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, action.getAnalytics(), null, 2, null);
        if (action instanceof NavigateToFilteredTripsAction) {
            this.navEventProducer.navigate(new TripsAction.DeepLinkAction(new TripsViewArgs.Filtered(((NavigateToFilteredTripsAction) action).getFilter())));
        } else if (action instanceof NavigateToTripOverviewAction) {
            this.navEventProducer.launchTripOverview(((NavigateToTripOverviewAction) action).getTripViewId());
        } else if (action instanceof NavigateToTripPlanningAction) {
            NavigateToTripPlanningAction navigateToTripPlanningAction = (NavigateToTripPlanningAction) action;
            this.tripPlanningRouter.launchTripPlanningOverview(context, new SearchHistoryFilter(navigateToTripPlanningAction.getGaiaId(), navigateToTripPlanningAction.getStartDate(), navigateToTripPlanningAction.getEndDate(), navigateToTripPlanningAction.getRegionType()), navigateToTripPlanningAction.getTripName());
        } else if (action instanceof NavigateToUpcomingAndPotentialTripsAction) {
            NavigateToUpcomingAndPotentialTripsAction navigateToUpcomingAndPotentialTripsAction = (NavigateToUpcomingAndPotentialTripsAction) action;
            List<TripsFullBleedImageCardItem> searchedTrips = navigateToUpcomingAndPotentialTripsAction.getSearchedTrips();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(searchedTrips, 10));
            for (TripsFullBleedImageCardItem tripsFullBleedImageCardItem : searchedTrips) {
                NavigateToTripsScreenAction action2 = tripsFullBleedImageCardItem.getAction();
                Intrinsics.m123813h(action2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.action.NavigateToTripPlanningAction");
                NavigateToTripPlanningAction navigateToTripPlanningAction2 = (NavigateToTripPlanningAction) action2;
                arrayList.add(new SearchedTrip(navigateToTripPlanningAction2.getTripName(), tripsFullBleedImageCardItem.getSubtitle1(), tripsFullBleedImageCardItem.getImageUrl(), null, navigateToTripPlanningAction2.getStartDate(), navigateToTripPlanningAction2.getEndDate(), navigateToTripPlanningAction2.getGaiaId(), navigateToTripPlanningAction2.getRegionType()));
            }
            if (navigateToUpcomingAndPotentialTripsAction.getHasBookedTrip()) {
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(SearchedTripKt.toSharedSearchedTrip((SearchedTrip) it.next()));
                }
                potential = new TripsViewArgs.UpcomingAndPotential(arrayList2);
            } else {
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList, 10));
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(SearchedTripKt.toSharedSearchedTrip((SearchedTrip) it4.next()));
                }
                potential = new TripsViewArgs.Potential(arrayList3);
            }
            this.navEventProducer.navigate(new TripsAction.DeepLinkAction(potential));
        } else {
            if (!(action instanceof NavigateToTripOverviewFromHomeCarouselAction)) {
                throw new NoWhenBranchMatchedException();
            }
            boolean z14 = false;
            this.navEventProducer.navigate(new TripsAction.TripsViewAction(new TripsViewArgs.Overview(((NavigateToTripOverviewFromHomeCarouselAction) action).getTripViewId(), (String) null, (List) null, true, (Map) null, 22, (DefaultConstructorMarker) null), new ArrayList(), z14, (zy4) null, 12, (DefaultConstructorMarker) null));
        }
        MiscExtensionsKt.getExhaustive(Unit.f159932a);
    }
}
