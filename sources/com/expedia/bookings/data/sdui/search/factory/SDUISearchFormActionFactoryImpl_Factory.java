package com.expedia.bookings.data.sdui.search.factory;

import com.expedia.bookings.data.sdui.factory.SDUIDatePickerFactory;
import com.expedia.bookings.data.sdui.factory.SDUITravelerSelectorFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUISearchFormActionFactoryImpl_Factory implements InterfaceC86007c<SDUISearchFormActionFactoryImpl> {
    private final InterfaceC83974a<SDUIDatePickerFactory> datePickerFactoryProvider;
    private final InterfaceC83974a<SDUITravelerSelectorFactory> travelerSelectorFactoryProvider;

    public SDUISearchFormActionFactoryImpl_Factory(InterfaceC83974a<SDUIDatePickerFactory> interfaceC83974a, InterfaceC83974a<SDUITravelerSelectorFactory> interfaceC83974a2) {
        this.datePickerFactoryProvider = interfaceC83974a;
        this.travelerSelectorFactoryProvider = interfaceC83974a2;
    }

    public static SDUISearchFormActionFactoryImpl_Factory create(InterfaceC83974a<SDUIDatePickerFactory> interfaceC83974a, InterfaceC83974a<SDUITravelerSelectorFactory> interfaceC83974a2) {
        return new SDUISearchFormActionFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUISearchFormActionFactoryImpl newInstance(SDUIDatePickerFactory sDUIDatePickerFactory, SDUITravelerSelectorFactory sDUITravelerSelectorFactory) {
        return new SDUISearchFormActionFactoryImpl(sDUIDatePickerFactory, sDUITravelerSelectorFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUISearchFormActionFactoryImpl get() {
        return newInstance(this.datePickerFactoryProvider.get(), this.travelerSelectorFactoryProvider.get());
    }
}
