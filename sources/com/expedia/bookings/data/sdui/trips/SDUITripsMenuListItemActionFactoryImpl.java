package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsAddToCalendarAction;
import s30.TripsAddToWalletAction;
import s30.TripsLinkAction;
import s30.TripsMenuListItemAction;
import s30.TripsNavigateToViewAction;
import s30.TripsOpenChangeDatesDatePickerAction;
import s30.TripsOpenDialogAction;
import s30.TripsOpenEditTripDrawerAction;
import s30.TripsOpenEmailDrawerAction;
import s30.TripsOpenInviteTripItemDrawerAction;
import s30.TripsOpenMoveTripItemDrawerAction;
import s30.TripsOpenSaveToTripDrawerAction;
import s30.TripsSaveItemToTripAction;
import s30.TripsVirtualAgentInitAction;

/* compiled from: SDUITripsMenuListItemActionFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuListItemActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuListItemActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsLinkActionFactory;", "linkActionFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDialogActionFactory;", "openDialogActionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsLinkActionFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDialogActionFactory;)V", "Ls30/ef;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "create", "(Ls30/ef;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsLinkActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDialogActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsMenuListItemActionFactoryImpl implements SDUITripsMenuListItemActionFactory {

    @NotNull
    private final SDUITripsLinkActionFactory linkActionFactory;

    @NotNull
    private final SDUITripsOpenDialogActionFactory openDialogActionFactory;

    public SDUITripsMenuListItemActionFactoryImpl(@NotNull SDUITripsLinkActionFactory linkActionFactory, @NotNull SDUITripsOpenDialogActionFactory openDialogActionFactory) {
        Intrinsics.checkNotNullParameter(linkActionFactory, "linkActionFactory");
        Intrinsics.checkNotNullParameter(openDialogActionFactory, "openDialogActionFactory");
        this.linkActionFactory = linkActionFactory;
        this.openDialogActionFactory = openDialogActionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsMenuListItemActionFactory
    public SDUITripsAction create(@NotNull TripsMenuListItemAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        SDUIAnalytics sDUIAnalytics$default = SDUIAnalyticsExtensionsKt.toSDUIAnalytics$default(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics(), null, 1, null);
        boolean enabledForOfflineView = action.getTripsActionFields().getEnabledForOfflineView();
        TripsLinkAction tripsLinkAction = action.getTripsLinkAction();
        TripsOpenDialogAction tripsOpenDialogAction = action.getTripsOpenDialogAction();
        TripsNavigateToViewAction tripsNavigateToViewAction = action.getTripsNavigateToViewAction();
        TripsSaveItemToTripAction tripsSaveItemToTripAction = action.getTripsSaveItemToTripAction();
        TripsOpenEmailDrawerAction tripsOpenEmailDrawerAction = action.getTripsOpenEmailDrawerAction();
        TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction = action.getTripsOpenEditTripDrawerAction();
        TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction = action.getTripsOpenMoveTripItemDrawerAction();
        TripsOpenSaveToTripDrawerAction tripsOpenSaveToTripDrawerAction = action.getTripsOpenSaveToTripDrawerAction();
        TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerAction = action.getTripsOpenChangeDatesDatePickerAction();
        TripsVirtualAgentInitAction tripsVirtualAgentInitAction = action.getTripsVirtualAgentInitAction();
        TripsAddToWalletAction tripsAddToWalletAction = action.getTripsAddToWalletAction();
        TripsAddToCalendarAction tripsAddToCalendarAction = action.getTripsAddToCalendarAction();
        TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction = action.getTripsOpenInviteTripItemDrawerAction();
        if (tripsLinkAction != null) {
            return this.linkActionFactory.create(tripsLinkAction);
        }
        if (tripsOpenDialogAction != null) {
            return this.openDialogActionFactory.create(tripsOpenDialogAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsNavigateToViewAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsNavigateToViewAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsSaveItemToTripAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsSaveItemToTripAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenEmailDrawerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenEmailDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenEditTripDrawerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenEditTripDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenMoveTripItemDrawerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenMoveTripItemDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenSaveToTripDrawerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenSaveToTripDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenChangeDatesDatePickerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenChangeDatesDatePickerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsVirtualAgentInitAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsVirtualAgentInitAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsAddToWalletAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsAddToWalletAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsAddToCalendarAction != null) {
            return SDUITripsAddToCalendarActionExtensionKt.toSDUITripsAction(tripsAddToCalendarAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        if (tripsOpenInviteTripItemDrawerAction != null) {
            return SDUITripsActionExtensionsKt.toSDUITripsAction(tripsOpenInviteTripItemDrawerAction, sDUIAnalytics$default, enabledForOfflineView);
        }
        return null;
    }
}
