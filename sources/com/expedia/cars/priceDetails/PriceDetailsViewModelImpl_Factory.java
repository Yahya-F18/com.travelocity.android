package com.expedia.cars.priceDetails;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.detail.CarsRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceDetailsViewModelImpl_Factory implements InterfaceC86007c<PriceDetailsViewModelImpl> {
    private final InterfaceC83974a<CarsRepository> carsRepositoryProvider;
    private final InterfaceC83974a<CarsTracking> carsTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public PriceDetailsViewModelImpl_Factory(InterfaceC83974a<CarsRepository> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3) {
        this.carsRepositoryProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
        this.carsTrackingProvider = interfaceC83974a3;
    }

    public static PriceDetailsViewModelImpl_Factory create(InterfaceC83974a<CarsRepository> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<CarsTracking> interfaceC83974a3) {
        return new PriceDetailsViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PriceDetailsViewModelImpl newInstance(CarsRepository carsRepository, TnLEvaluator tnLEvaluator, CarsTracking carsTracking) {
        return new PriceDetailsViewModelImpl(carsRepository, tnLEvaluator, carsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public PriceDetailsViewModelImpl get() {
        return newInstance(this.carsRepositoryProvider.get(), this.tnlEvaluatorProvider.get(), this.carsTrackingProvider.get());
    }
}
