package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.sdui.TripsFormInputHolder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsValidatedInputFactoryImpl_Factory implements InterfaceC86007c<TripsValidatedInputFactoryImpl> {
    private final InterfaceC83974a<TripsFormInputHolder> inputHolderProvider;
    private final InterfaceC83974a<TripsValidationAdapter> validationAdapterProvider;

    public TripsValidatedInputFactoryImpl_Factory(InterfaceC83974a<TripsFormInputHolder> interfaceC83974a, InterfaceC83974a<TripsValidationAdapter> interfaceC83974a2) {
        this.inputHolderProvider = interfaceC83974a;
        this.validationAdapterProvider = interfaceC83974a2;
    }

    public static TripsValidatedInputFactoryImpl_Factory create(InterfaceC83974a<TripsFormInputHolder> interfaceC83974a, InterfaceC83974a<TripsValidationAdapter> interfaceC83974a2) {
        return new TripsValidatedInputFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsValidatedInputFactoryImpl newInstance(TripsFormInputHolder tripsFormInputHolder, TripsValidationAdapter tripsValidationAdapter) {
        return new TripsValidatedInputFactoryImpl(tripsFormInputHolder, tripsValidationAdapter);
    }

    @Override // xt3.InterfaceC83974a
    public TripsValidatedInputFactoryImpl get() {
        return newInstance(this.inputHolderProvider.get(), this.validationAdapterProvider.get());
    }
}
