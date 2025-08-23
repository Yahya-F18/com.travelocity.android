package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.factory.TripsModalDialogFactory;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDialogFragmentViewModelImpl_Factory implements InterfaceC86007c<TripsDialogFragmentViewModelImpl> {
    private final InterfaceC83974a<TripsDialogButtonActionProducer> actionProducerProvider;
    private final InterfaceC83974a<TripsModalDialogFactory> modalDialogFactoryProvider;
    private final InterfaceC83974a<EGNetworkStatusProvider> networkStatusProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripsActionFactory> tripsActionFactoryProvider;
    private final InterfaceC83974a<TripsDialogActionHandler> tripsDialogActionHandlerProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> tripsNavigationEventProducerProvider;
    private final InterfaceC83974a<SDUITripsViewRepo> tripsRepoProvider;

    public TripsDialogFragmentViewModelImpl_Factory(InterfaceC83974a<TripsModalDialogFactory> interfaceC83974a, InterfaceC83974a<TripsDialogButtonActionProducer> interfaceC83974a2, InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a5, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a6, InterfaceC83974a<TripsDialogActionHandler> interfaceC83974a7, InterfaceC83974a<TripsActionFactory> interfaceC83974a8) {
        this.modalDialogFactoryProvider = interfaceC83974a;
        this.actionProducerProvider = interfaceC83974a2;
        this.tripsRepoProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.networkStatusProvider = interfaceC83974a5;
        this.tripsNavigationEventProducerProvider = interfaceC83974a6;
        this.tripsDialogActionHandlerProvider = interfaceC83974a7;
        this.tripsActionFactoryProvider = interfaceC83974a8;
    }

    public static TripsDialogFragmentViewModelImpl_Factory create(InterfaceC83974a<TripsModalDialogFactory> interfaceC83974a, InterfaceC83974a<TripsDialogButtonActionProducer> interfaceC83974a2, InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a5, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a6, InterfaceC83974a<TripsDialogActionHandler> interfaceC83974a7, InterfaceC83974a<TripsActionFactory> interfaceC83974a8) {
        return new TripsDialogFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static TripsDialogFragmentViewModelImpl newInstance(TripsModalDialogFactory tripsModalDialogFactory, TripsDialogButtonActionProducer tripsDialogButtonActionProducer, SDUITripsViewRepo sDUITripsViewRepo, StringSource stringSource, EGNetworkStatusProvider eGNetworkStatusProvider, TripsNavigationEventProducer tripsNavigationEventProducer, TripsDialogActionHandler tripsDialogActionHandler, TripsActionFactory tripsActionFactory) {
        return new TripsDialogFragmentViewModelImpl(tripsModalDialogFactory, tripsDialogButtonActionProducer, sDUITripsViewRepo, stringSource, eGNetworkStatusProvider, tripsNavigationEventProducer, tripsDialogActionHandler, tripsActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDialogFragmentViewModelImpl get() {
        return newInstance(this.modalDialogFactoryProvider.get(), this.actionProducerProvider.get(), this.tripsRepoProvider.get(), this.stringSourceProvider.get(), this.networkStatusProvider.get(), this.tripsNavigationEventProducerProvider.get(), this.tripsDialogActionHandlerProvider.get(), this.tripsActionFactoryProvider.get());
    }
}
