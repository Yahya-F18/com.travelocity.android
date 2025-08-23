package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsContentListFactoryImpl_Factory implements InterfaceC86007c<TripsContentListFactoryImpl> {
    private final InterfaceC83974a<TripsViewContentLineItemFactory> contentLineItemFactoryProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripsContentListFactoryImpl_Factory(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsViewContentLineItemFactory> interfaceC83974a2) {
        this.typographyFactoryProvider = interfaceC83974a;
        this.contentLineItemFactoryProvider = interfaceC83974a2;
    }

    public static TripsContentListFactoryImpl_Factory create(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsViewContentLineItemFactory> interfaceC83974a2) {
        return new TripsContentListFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsContentListFactoryImpl newInstance(EGCTypographyItemFactory eGCTypographyItemFactory, TripsViewContentLineItemFactory tripsViewContentLineItemFactory) {
        return new TripsContentListFactoryImpl(eGCTypographyItemFactory, tripsViewContentLineItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsContentListFactoryImpl get() {
        return newInstance(this.typographyFactoryProvider.get(), this.contentLineItemFactoryProvider.get());
    }
}
