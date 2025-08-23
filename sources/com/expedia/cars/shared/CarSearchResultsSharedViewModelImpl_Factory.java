package com.expedia.cars.shared;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarSearchResultsSharedViewModelImpl_Factory implements InterfaceC86007c<CarSearchResultsSharedViewModelImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CarSearchResultsSharedViewModelImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static CarSearchResultsSharedViewModelImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new CarSearchResultsSharedViewModelImpl_Factory(interfaceC83974a);
    }

    public static CarSearchResultsSharedViewModelImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new CarSearchResultsSharedViewModelImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CarSearchResultsSharedViewModelImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
