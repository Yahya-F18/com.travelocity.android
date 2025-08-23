package com.expedia.bookings.car.utils;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarsIntentProvider_Factory implements InterfaceC86007c<CarsIntentProvider> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CarsIntentProvider_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static CarsIntentProvider_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new CarsIntentProvider_Factory(interfaceC83974a);
    }

    public static CarsIntentProvider newInstance(TnLEvaluator tnLEvaluator) {
        return new CarsIntentProvider(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CarsIntentProvider get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
