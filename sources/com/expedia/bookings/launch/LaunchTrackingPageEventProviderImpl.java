package com.expedia.bookings.launch;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.utils.BookedTripFilter;
import com.expedia.bookings.launch.widget.LaunchListLogic;
import com.expedia.bookings.storefront.airattach.AirAttachCardFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchTrackingPageEventProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/launch/LaunchTrackingPageEventProviderImpl;", "Lcom/expedia/bookings/launch/LaunchTrackingPageEventProvider;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "bookedTripFilter", "Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;", "launchListLogic", "Lcom/expedia/bookings/launch/widget/LaunchListLogic;", "attachCardFactory", "Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;Lcom/expedia/bookings/launch/widget/LaunchListLogic;Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;)V", "getLaunchTrackingEvents", "", "Lcom/expedia/bookings/launch/PageEvent;", "tripFolders", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "hasSearchedTrips", "", "couponCardDisplayed", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchTrackingPageEventProviderImpl implements LaunchTrackingPageEventProvider {
    public static final int $stable = 8;

    @NotNull
    private final AirAttachCardFactory attachCardFactory;

    @NotNull
    private final BookedTripFilter bookedTripFilter;

    @NotNull
    private final LaunchListLogic launchListLogic;

    @NotNull
    private final IUserStateManager userStateManager;

    public LaunchTrackingPageEventProviderImpl(@NotNull IUserStateManager userStateManager, @NotNull BookedTripFilter bookedTripFilter, @NotNull LaunchListLogic launchListLogic, @NotNull AirAttachCardFactory attachCardFactory) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(bookedTripFilter, "bookedTripFilter");
        Intrinsics.checkNotNullParameter(launchListLogic, "launchListLogic");
        Intrinsics.checkNotNullParameter(attachCardFactory, "attachCardFactory");
        this.userStateManager = userStateManager;
        this.bookedTripFilter = bookedTripFilter;
        this.launchListLogic = launchListLogic;
        this.attachCardFactory = attachCardFactory;
    }

    @Override // com.expedia.bookings.launch.LaunchTrackingPageEventProvider
    @NotNull
    public List<PageEvent> getLaunchTrackingEvents(@NotNull List<TripFolder> tripFolders, boolean hasSearchedTrips, boolean couponCardDisplayed) {
        Intrinsics.checkNotNullParameter(tripFolders, "tripFolders");
        ArrayList arrayList = new ArrayList();
        arrayList.add(PageEvent.LAUNCHSCREEN_GLOBAL_NAV);
        arrayList.add(PageEvent.LAUNCHSCREEN_LOB_BUTTONS);
        boolean zIsEmpty = this.bookedTripFilter.filterCurrentOrUpcomingTripFolders(tripFolders).isEmpty();
        boolean zIsUserAuthenticated = this.userStateManager.isUserAuthenticated();
        boolean z14 = !zIsEmpty && zIsUserAuthenticated;
        if (!zIsUserAuthenticated) {
            arrayList.add(PageEvent.LAUNCHSCREEN_SIGN_IN_CARD);
        }
        if (z14) {
            arrayList.add(PageEvent.LAUNCHSCREEN_ACTIVE_ITINERARY);
            arrayList.add(PageEvent.LAUNCHSCREEN_UPCOMING_TRIP_CARD);
        }
        if (this.attachCardFactory.airAttachCard(tripFolders) != null) {
            arrayList.add(PageEvent.LAUNCHSCREEN_AIR_ATTACH);
        }
        if (this.launchListLogic.showJoinRewardsCard()) {
            arrayList.add(PageEvent.LAUNCHSCREEN_JOIN_REWARDS);
        }
        if (this.launchListLogic.shouldShowMerchandising()) {
            arrayList.add(PageEvent.LAUNCHSCREEN_MERCHANDISING);
        }
        if (couponCardDisplayed) {
            arrayList.add(PageEvent.LAUNCHSCREEN_COUPON_CARD);
        }
        if (hasSearchedTrips) {
            arrayList.add(PageEvent.LAUNCHSCREEN_POSSIBLE_TRIP_CARD);
        }
        return arrayList;
    }
}
