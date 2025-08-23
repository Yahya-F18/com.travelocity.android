package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.data.sdui.text.SDUITextFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AdditionalInformationDialogFactoryImpl_Factory implements InterfaceC86007c<AdditionalInformationDialogFactoryImpl> {
    private final InterfaceC83974a<SDUITextFactory> sduiTextFactoryProvider;

    public AdditionalInformationDialogFactoryImpl_Factory(InterfaceC83974a<SDUITextFactory> interfaceC83974a) {
        this.sduiTextFactoryProvider = interfaceC83974a;
    }

    public static AdditionalInformationDialogFactoryImpl_Factory create(InterfaceC83974a<SDUITextFactory> interfaceC83974a) {
        return new AdditionalInformationDialogFactoryImpl_Factory(interfaceC83974a);
    }

    public static AdditionalInformationDialogFactoryImpl newInstance(SDUITextFactory sDUITextFactory) {
        return new AdditionalInformationDialogFactoryImpl(sDUITextFactory);
    }

    @Override // xt3.InterfaceC83974a
    public AdditionalInformationDialogFactoryImpl get() {
        return newInstance(this.sduiTextFactoryProvider.get());
    }
}
