package com.expedia.bookings.dagger;

import com.expedia.bookings.egTrueValue.EGTrueValueApi;
import com.expedia.bookings.egTrueValue.EGTrueValueService;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EGTrueValueModule_ProvideEGTrueValueServiceFactory implements InterfaceC86007c<EGTrueValueService> {
    private final InterfaceC83974a<EGTrueValueApi> egTrueValueApiProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public EGTrueValueModule_ProvideEGTrueValueServiceFactory(InterfaceC83974a<EGTrueValueApi> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.egTrueValueApiProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static EGTrueValueModule_ProvideEGTrueValueServiceFactory create(InterfaceC83974a<EGTrueValueApi> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new EGTrueValueModule_ProvideEGTrueValueServiceFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static EGTrueValueService provideEGTrueValueService(EGTrueValueApi eGTrueValueApi, TnLEvaluator tnLEvaluator) {
        return (EGTrueValueService) C86010f.m270122e(EGTrueValueModule.INSTANCE.provideEGTrueValueService(eGTrueValueApi, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public EGTrueValueService get() {
        return provideEGTrueValueService(this.egTrueValueApiProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
