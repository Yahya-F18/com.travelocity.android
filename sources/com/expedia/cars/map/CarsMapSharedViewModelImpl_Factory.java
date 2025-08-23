package com.expedia.cars.map;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CarsMapSharedViewModelImpl_Factory implements InterfaceC86007c<CarsMapSharedViewModelImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CarsMapSharedViewModelImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static CarsMapSharedViewModelImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new CarsMapSharedViewModelImpl_Factory(interfaceC83974a);
    }

    public static CarsMapSharedViewModelImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new CarsMapSharedViewModelImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CarsMapSharedViewModelImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
