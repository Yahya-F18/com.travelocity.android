package com.expedia.bookings.sdui.bottomSheet;

import com.expedia.bookings.sdui.TripsFormInputHolder;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.sdui.signal.TripsEmitSignalHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDrawerActionHandlerImpl_Factory implements InterfaceC86007c<TripsDrawerActionHandlerImpl> {
    private final InterfaceC83974a<TripsDrawerDismissObserver> drawerDismissObserverProvider;
    private final InterfaceC83974a<TripsFormInputHolder> formInputHolderProvider;
    private final InterfaceC83974a<TripsEmitSignalHandler> handleEmitSignalsProvider;
    private final InterfaceC83974a<SDUITripsViewRepo> tripsRepoProvider;

    public TripsDrawerActionHandlerImpl_Factory(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<TripsFormInputHolder> interfaceC83974a2, InterfaceC83974a<TripsEmitSignalHandler> interfaceC83974a3, InterfaceC83974a<TripsDrawerDismissObserver> interfaceC83974a4) {
        this.tripsRepoProvider = interfaceC83974a;
        this.formInputHolderProvider = interfaceC83974a2;
        this.handleEmitSignalsProvider = interfaceC83974a3;
        this.drawerDismissObserverProvider = interfaceC83974a4;
    }

    public static TripsDrawerActionHandlerImpl_Factory create(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<TripsFormInputHolder> interfaceC83974a2, InterfaceC83974a<TripsEmitSignalHandler> interfaceC83974a3, InterfaceC83974a<TripsDrawerDismissObserver> interfaceC83974a4) {
        return new TripsDrawerActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsDrawerActionHandlerImpl newInstance(SDUITripsViewRepo sDUITripsViewRepo, TripsFormInputHolder tripsFormInputHolder, TripsEmitSignalHandler tripsEmitSignalHandler, TripsDrawerDismissObserver tripsDrawerDismissObserver) {
        return new TripsDrawerActionHandlerImpl(sDUITripsViewRepo, tripsFormInputHolder, tripsEmitSignalHandler, tripsDrawerDismissObserver);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDrawerActionHandlerImpl get() {
        return newInstance(this.tripsRepoProvider.get(), this.formInputHolderProvider.get(), this.handleEmitSignalsProvider.get(), this.drawerDismissObserverProvider.get());
    }
}
