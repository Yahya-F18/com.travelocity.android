package com.expedia.bookings.sdui.triplist;

import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsObserverEvent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/TripsObserverEventImpl;", "Lcom/expedia/bookings/sdui/triplist/TripsObserverEvent;", "tripsDrawerActionObserver", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionObserver;", "<init>", "(Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerActionObserver;)V", "isObserveEvent", "", "action", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "emit", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsObserverEventImpl implements TripsObserverEvent {
    public static final int $stable = 8;

    @NotNull
    private final TripsDrawerActionObserver tripsDrawerActionObserver;

    public TripsObserverEventImpl(@NotNull TripsDrawerActionObserver tripsDrawerActionObserver) {
        Intrinsics.checkNotNullParameter(tripsDrawerActionObserver, "tripsDrawerActionObserver");
        this.tripsDrawerActionObserver = tripsDrawerActionObserver;
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsObserverEvent
    public void emit(@NotNull TripsAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof TripsAction.SaveTripItemAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.UnsaveTripItemAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.SendItineraryEmailAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.UpdateEditTripAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.TripsInviteAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.OpenCreateNewTripDrawerForItemAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.SaveNewTripAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.DismissDrawerAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.CreateTripFromItemAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.TripsMoveItemToTripAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.AcceptInviteAndNavigateToOverviewAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.ChangeItemDatesAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.DismissAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.TripsViewAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.PriceAlertAction) {
            this.tripsDrawerActionObserver.emit(action);
            return;
        }
        if (action instanceof TripsAction.TripsAddToWalletAction) {
            this.tripsDrawerActionObserver.emit(action);
        } else if (action instanceof TripsAction.TripsAddToCalendarAction) {
            this.tripsDrawerActionObserver.emit(action);
        } else if (action instanceof TripsAction.TripsOpenInviteTripItemDrawerAction) {
            this.tripsDrawerActionObserver.emit(action);
        }
    }

    @Override // com.expedia.bookings.sdui.triplist.TripsObserverEvent
    public boolean isObserveEvent(@NotNull TripsAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (action instanceof TripsAction.SaveTripItemAction) || (action instanceof TripsAction.UnsaveTripItemAction) || (action instanceof TripsAction.SendItineraryEmailAction) || (action instanceof TripsAction.UpdateEditTripAction) || (action instanceof TripsAction.TripsInviteAction) || (action instanceof TripsAction.OpenCreateNewTripDrawerForItemAction) || (action instanceof TripsAction.SaveNewTripAction) || (action instanceof TripsAction.DismissDrawerAction) || (action instanceof TripsAction.CreateTripFromItemAction) || (action instanceof TripsAction.TripsMoveItemToTripAction) || (action instanceof TripsAction.AcceptInviteAndNavigateToOverviewAction) || (action instanceof TripsAction.ChangeItemDatesAction) || (action instanceof TripsAction.DismissAction) || (action instanceof TripsAction.PriceAlertAction) || (action instanceof TripsAction.TripsAddToWalletAction) || (action instanceof TripsAction.TripsAddToCalendarAction) || (action instanceof TripsAction.TripsOpenInviteTripItemDrawerAction);
    }
}
