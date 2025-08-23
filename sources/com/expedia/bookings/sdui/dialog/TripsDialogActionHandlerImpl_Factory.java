package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.sdui.signal.TripsEmitSignalHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDialogActionHandlerImpl_Factory implements InterfaceC86007c<TripsDialogActionHandlerImpl> {
    private final InterfaceC83974a<TripsDialogDismissObserver> dialogDismissObserverProvider;
    private final InterfaceC83974a<TripsEmitSignalHandler> handleEmitSignalsProvider;
    private final InterfaceC83974a<SDUITripsViewRepo> tripsRepoProvider;

    public TripsDialogActionHandlerImpl_Factory(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<TripsEmitSignalHandler> interfaceC83974a2, InterfaceC83974a<TripsDialogDismissObserver> interfaceC83974a3) {
        this.tripsRepoProvider = interfaceC83974a;
        this.handleEmitSignalsProvider = interfaceC83974a2;
        this.dialogDismissObserverProvider = interfaceC83974a3;
    }

    public static TripsDialogActionHandlerImpl_Factory create(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<TripsEmitSignalHandler> interfaceC83974a2, InterfaceC83974a<TripsDialogDismissObserver> interfaceC83974a3) {
        return new TripsDialogActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsDialogActionHandlerImpl newInstance(SDUITripsViewRepo sDUITripsViewRepo, TripsEmitSignalHandler tripsEmitSignalHandler, TripsDialogDismissObserver tripsDialogDismissObserver) {
        return new TripsDialogActionHandlerImpl(sDUITripsViewRepo, tripsEmitSignalHandler, tripsDialogDismissObserver);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDialogActionHandlerImpl get() {
        return newInstance(this.tripsRepoProvider.get(), this.handleEmitSignalsProvider.get(), this.dialogDismissObserverProvider.get());
    }
}
