package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.data.sdui.text.SDUITextFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AdditionInformationFactoryImpl_Factory implements InterfaceC86007c<AdditionInformationFactoryImpl> {
    private final InterfaceC83974a<SDUITextFactory> sduiTextFactoryProvider;

    public AdditionInformationFactoryImpl_Factory(InterfaceC83974a<SDUITextFactory> interfaceC83974a) {
        this.sduiTextFactoryProvider = interfaceC83974a;
    }

    public static AdditionInformationFactoryImpl_Factory create(InterfaceC83974a<SDUITextFactory> interfaceC83974a) {
        return new AdditionInformationFactoryImpl_Factory(interfaceC83974a);
    }

    public static AdditionInformationFactoryImpl newInstance(SDUITextFactory sDUITextFactory) {
        return new AdditionInformationFactoryImpl(sDUITextFactory);
    }

    @Override // xt3.InterfaceC83974a
    public AdditionInformationFactoryImpl get() {
        return newInstance(this.sduiTextFactoryProvider.get());
    }
}
