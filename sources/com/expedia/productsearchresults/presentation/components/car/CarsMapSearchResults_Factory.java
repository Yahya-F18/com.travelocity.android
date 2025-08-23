package com.expedia.productsearchresults.presentation.components.car;

import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CarsMapSearchResults_Factory implements InterfaceC86007c<CarsMapSearchResults> {
    private final InterfaceC83974a<EGMapMemoryLogger> egMapMemoryLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public CarsMapSearchResults_Factory(InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.egMapMemoryLoggerProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
    }

    public static CarsMapSearchResults_Factory create(InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new CarsMapSearchResults_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CarsMapSearchResults newInstance(EGMapMemoryLogger eGMapMemoryLogger, TnLEvaluator tnLEvaluator) {
        return new CarsMapSearchResults(eGMapMemoryLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CarsMapSearchResults get() {
        return newInstance(this.egMapMemoryLoggerProvider.get(), this.tnlEvaluatorProvider.get());
    }
}
