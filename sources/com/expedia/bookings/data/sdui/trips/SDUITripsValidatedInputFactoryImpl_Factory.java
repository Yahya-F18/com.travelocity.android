package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.form.SDUIValidationFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsValidatedInputFactoryImpl_Factory implements InterfaceC86007c<SDUITripsValidatedInputFactoryImpl> {
    private final InterfaceC83974a<SDUIValidationFactory> validationFactoryProvider;

    public SDUITripsValidatedInputFactoryImpl_Factory(InterfaceC83974a<SDUIValidationFactory> interfaceC83974a) {
        this.validationFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsValidatedInputFactoryImpl_Factory create(InterfaceC83974a<SDUIValidationFactory> interfaceC83974a) {
        return new SDUITripsValidatedInputFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsValidatedInputFactoryImpl newInstance(SDUIValidationFactory sDUIValidationFactory) {
        return new SDUITripsValidatedInputFactoryImpl(sDUIValidationFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsValidatedInputFactoryImpl get() {
        return newInstance(this.validationFactoryProvider.get());
    }
}
