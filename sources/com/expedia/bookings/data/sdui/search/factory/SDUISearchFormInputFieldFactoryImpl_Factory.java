package com.expedia.bookings.data.sdui.search.factory;

import com.expedia.bookings.data.sdui.form.SDUIValidationFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUISearchFormInputFieldFactoryImpl_Factory implements InterfaceC86007c<SDUISearchFormInputFieldFactoryImpl> {
    private final InterfaceC83974a<SDUISearchFormActionFactory> actionFactoryProvider;
    private final InterfaceC83974a<SDUIValidationFactory> validationFactoryProvider;

    public SDUISearchFormInputFieldFactoryImpl_Factory(InterfaceC83974a<SDUISearchFormActionFactory> interfaceC83974a, InterfaceC83974a<SDUIValidationFactory> interfaceC83974a2) {
        this.actionFactoryProvider = interfaceC83974a;
        this.validationFactoryProvider = interfaceC83974a2;
    }

    public static SDUISearchFormInputFieldFactoryImpl_Factory create(InterfaceC83974a<SDUISearchFormActionFactory> interfaceC83974a, InterfaceC83974a<SDUIValidationFactory> interfaceC83974a2) {
        return new SDUISearchFormInputFieldFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUISearchFormInputFieldFactoryImpl newInstance(SDUISearchFormActionFactory sDUISearchFormActionFactory, SDUIValidationFactory sDUIValidationFactory) {
        return new SDUISearchFormInputFieldFactoryImpl(sDUISearchFormActionFactory, sDUIValidationFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUISearchFormInputFieldFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get(), this.validationFactoryProvider.get());
    }
}
