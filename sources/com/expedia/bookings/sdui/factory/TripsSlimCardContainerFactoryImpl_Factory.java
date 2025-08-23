package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsSlimCardContainerFactoryImpl_Factory implements InterfaceC86007c<TripsSlimCardContainerFactoryImpl> {
    private final InterfaceC83974a<TripsSlimCardFactory> slimCardFactoryProvider;
    private final InterfaceC83974a<TripsTextFactory> tripsTextFactoryProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripsSlimCardContainerFactoryImpl_Factory(InterfaceC83974a<TripsSlimCardFactory> interfaceC83974a, InterfaceC83974a<TripsTextFactory> interfaceC83974a2, InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a3) {
        this.slimCardFactoryProvider = interfaceC83974a;
        this.tripsTextFactoryProvider = interfaceC83974a2;
        this.typographyFactoryProvider = interfaceC83974a3;
    }

    public static TripsSlimCardContainerFactoryImpl_Factory create(InterfaceC83974a<TripsSlimCardFactory> interfaceC83974a, InterfaceC83974a<TripsTextFactory> interfaceC83974a2, InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a3) {
        return new TripsSlimCardContainerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsSlimCardContainerFactoryImpl newInstance(TripsSlimCardFactory tripsSlimCardFactory, TripsTextFactory tripsTextFactory, EGCTypographyItemFactory eGCTypographyItemFactory) {
        return new TripsSlimCardContainerFactoryImpl(tripsSlimCardFactory, tripsTextFactory, eGCTypographyItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsSlimCardContainerFactoryImpl get() {
        return newInstance(this.slimCardFactoryProvider.get(), this.tripsTextFactoryProvider.get(), this.typographyFactoryProvider.get());
    }
}
