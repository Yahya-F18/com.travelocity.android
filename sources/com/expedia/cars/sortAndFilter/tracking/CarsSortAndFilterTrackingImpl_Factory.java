package com.expedia.cars.sortAndFilter.tracking;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.common.CarsPageIdentityProvider;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsSortAndFilterTrackingImpl_Factory implements InterfaceC86007c<CarsSortAndFilterTrackingImpl> {
    private final InterfaceC83974a<CarsPageIdentityProvider> carsPageIdentityProvider;
    private final InterfaceC83974a<InterfaceC74590v> clickstreamTrackingProvider;
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public CarsSortAndFilterTrackingImpl_Factory(InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3, InterfaceC83974a<InterfaceC74590v> interfaceC83974a4, InterfaceC83974a<CarsPageIdentityProvider> interfaceC83974a5) {
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.parentViewProvider = interfaceC83974a2;
        this.extensionProvider = interfaceC83974a3;
        this.clickstreamTrackingProvider = interfaceC83974a4;
        this.carsPageIdentityProvider = interfaceC83974a5;
    }

    public static CarsSortAndFilterTrackingImpl_Factory create(InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3, InterfaceC83974a<InterfaceC74590v> interfaceC83974a4, InterfaceC83974a<CarsPageIdentityProvider> interfaceC83974a5) {
        return new CarsSortAndFilterTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CarsSortAndFilterTrackingImpl newInstance(UISPrimeTracking uISPrimeTracking, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider, InterfaceC74590v interfaceC74590v, CarsPageIdentityProvider carsPageIdentityProvider) {
        return new CarsSortAndFilterTrackingImpl(uISPrimeTracking, parentViewProvider, extensionProvider, interfaceC74590v, carsPageIdentityProvider);
    }

    @Override // xt3.InterfaceC83974a
    public CarsSortAndFilterTrackingImpl get() {
        return newInstance(this.uisPrimeTrackingProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get(), this.clickstreamTrackingProvider.get(), this.carsPageIdentityProvider.get());
    }
}
