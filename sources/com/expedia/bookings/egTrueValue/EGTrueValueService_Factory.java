package com.expedia.bookings.egTrueValue;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EGTrueValueService_Factory implements InterfaceC86007c<EGTrueValueService> {
    private final InterfaceC83974a<EGTrueValueApi> egTrueValueApiProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public EGTrueValueService_Factory(InterfaceC83974a<EGTrueValueApi> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.egTrueValueApiProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static EGTrueValueService_Factory create(InterfaceC83974a<EGTrueValueApi> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new EGTrueValueService_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static EGTrueValueService newInstance(EGTrueValueApi eGTrueValueApi, TnLEvaluator tnLEvaluator) {
        return new EGTrueValueService(eGTrueValueApi, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public EGTrueValueService get() {
        return newInstance(this.egTrueValueApiProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
