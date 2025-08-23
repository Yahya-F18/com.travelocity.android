package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsModalDialogFactoryImpl_Factory implements InterfaceC86007c<TripsModalDialogFactoryImpl> {
    private final InterfaceC83974a<TripsDialogButtonFactory> buttonFactoryProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<TripsEmbeddedContentListFactory> tripsEmbeddedContentListFactoryProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripsModalDialogFactoryImpl_Factory(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsEmbeddedContentListFactory> interfaceC83974a2, InterfaceC83974a<TripsDialogButtonFactory> interfaceC83974a3, InterfaceC83974a<IFetchResources> interfaceC83974a4) {
        this.typographyFactoryProvider = interfaceC83974a;
        this.tripsEmbeddedContentListFactoryProvider = interfaceC83974a2;
        this.buttonFactoryProvider = interfaceC83974a3;
        this.fetchResourcesProvider = interfaceC83974a4;
    }

    public static TripsModalDialogFactoryImpl_Factory create(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsEmbeddedContentListFactory> interfaceC83974a2, InterfaceC83974a<TripsDialogButtonFactory> interfaceC83974a3, InterfaceC83974a<IFetchResources> interfaceC83974a4) {
        return new TripsModalDialogFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsModalDialogFactoryImpl newInstance(EGCTypographyItemFactory eGCTypographyItemFactory, TripsEmbeddedContentListFactory tripsEmbeddedContentListFactory, TripsDialogButtonFactory tripsDialogButtonFactory, IFetchResources iFetchResources) {
        return new TripsModalDialogFactoryImpl(eGCTypographyItemFactory, tripsEmbeddedContentListFactory, tripsDialogButtonFactory, iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public TripsModalDialogFactoryImpl get() {
        return newInstance(this.typographyFactoryProvider.get(), this.tripsEmbeddedContentListFactoryProvider.get(), this.buttonFactoryProvider.get(), this.fetchResourcesProvider.get());
    }
}
