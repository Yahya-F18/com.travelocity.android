package com.expedia.bookings.data.sdui;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIInlineNotificationQueryParamsFactoryImpl_Factory implements InterfaceC86007c<SDUIInlineNotificationQueryParamsFactoryImpl> {
    private final InterfaceC83974a<SDUIJourneyCriteriaFactory> journeyCriteriaFactoryProvider;

    public SDUIInlineNotificationQueryParamsFactoryImpl_Factory(InterfaceC83974a<SDUIJourneyCriteriaFactory> interfaceC83974a) {
        this.journeyCriteriaFactoryProvider = interfaceC83974a;
    }

    public static SDUIInlineNotificationQueryParamsFactoryImpl_Factory create(InterfaceC83974a<SDUIJourneyCriteriaFactory> interfaceC83974a) {
        return new SDUIInlineNotificationQueryParamsFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUIInlineNotificationQueryParamsFactoryImpl newInstance(SDUIJourneyCriteriaFactory sDUIJourneyCriteriaFactory) {
        return new SDUIInlineNotificationQueryParamsFactoryImpl(sDUIJourneyCriteriaFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIInlineNotificationQueryParamsFactoryImpl get() {
        return newInstance(this.journeyCriteriaFactoryProvider.get());
    }
}
