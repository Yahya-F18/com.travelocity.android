package com.expedia.bookings.sdui.dialog;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.sdui.signal.TripsEmitSignalHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.TripItemInput;
import md0.TripsCancellationAttributesInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogActionHandler.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsDialogActionHandlerImpl;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogActionHandler;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "tripsRepo", "Lcom/expedia/bookings/sdui/signal/TripsEmitSignalHandler;", "handleEmitSignals", "Lcom/expedia/bookings/sdui/dialog/TripsDialogDismissObserver;", "dialogDismissObserver", "<init>", "(Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;Lcom/expedia/bookings/sdui/signal/TripsEmitSignalHandler;Lcom/expedia/bookings/sdui/dialog/TripsDialogDismissObserver;)V", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "action", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "handleObserved", "(Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;)Law3/i;", "", "handleDismiss", "(Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;)V", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "Lcom/expedia/bookings/sdui/signal/TripsEmitSignalHandler;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogDismissObserver;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsDialogActionHandlerImpl implements TripsDialogActionHandler {
    public static final int $stable = 0;

    @NotNull
    private final TripsDialogDismissObserver dialogDismissObserver;

    @NotNull
    private final TripsEmitSignalHandler handleEmitSignals;

    @NotNull
    private final SDUITripsViewRepo tripsRepo;

    public TripsDialogActionHandlerImpl(@NotNull SDUITripsViewRepo tripsRepo, @NotNull TripsEmitSignalHandler handleEmitSignals, @NotNull TripsDialogDismissObserver dialogDismissObserver) {
        Intrinsics.checkNotNullParameter(tripsRepo, "tripsRepo");
        Intrinsics.checkNotNullParameter(handleEmitSignals, "handleEmitSignals");
        Intrinsics.checkNotNullParameter(dialogDismissObserver, "dialogDismissObserver");
        this.tripsRepo = tripsRepo;
        this.handleEmitSignals = handleEmitSignals;
        this.dialogDismissObserver = dialogDismissObserver;
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsDialogActionHandler
    public void handleDismiss(@NotNull TripsDialogButtonAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof UnsaveTripItemAction) {
            this.handleEmitSignals.emit(((UnsaveTripItemAction) action).getEmitSignals());
            this.dialogDismissObserver.emit(action);
        } else if (action instanceof TripsCancellationAction) {
            this.dialogDismissObserver.emit(action);
        }
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsDialogActionHandler
    @NotNull
    public InterfaceC5604i<EGResult<?>> handleObserved(@NotNull TripsDialogButtonAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof UnsaveTripItemAction) {
            UnsaveTripItemAction unsaveTripItemAction = (UnsaveTripItemAction) action;
            return this.tripsRepo.unsaveItemFromTrip(unsaveTripItemAction.getTripEntity(), new TripItemInput(AbstractC46506w0.INSTANCE.m146519c(unsaveTripItemAction.getFilter()), null, null, unsaveTripItemAction.getTripItemId(), unsaveTripItemAction.getTripViewId(), null, 38, null));
        }
        if (!(action instanceof TripsCancellationAction)) {
            return C5608k.m25650A();
        }
        SDUITripsViewRepo sDUITripsViewRepo = this.tripsRepo;
        TripsCancellationAction tripsCancellationAction = (TripsCancellationAction) action;
        String cancellationType = tripsCancellationAction.getCancellationType();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return sDUITripsViewRepo.cancelTripItem(cancellationType, new TripItemInput(companion.m146519c(tripsCancellationAction.getItem().getFilter()), null, null, tripsCancellationAction.getItem().getItemId(), tripsCancellationAction.getItem().getViewId(), null, 38, null), new TripsCancellationAttributesInput(companion.m146519c(tripsCancellationAction.getCancellationAttributes().getOrderLineNumbers()), companion.m146519c(tripsCancellationAction.getCancellationAttributes().getOrderNumber()), companion.m146519c(tripsCancellationAction.getCancellationAttributes().getPenaltyAmount()), companion.m146519c(tripsCancellationAction.getCancellationAttributes().getRefundAmount()), null, null, 48, null));
    }
}
