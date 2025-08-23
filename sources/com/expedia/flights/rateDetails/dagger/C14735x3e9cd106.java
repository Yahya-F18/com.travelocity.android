package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.insurtechshopping.InsurtechShoppingUseCase;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideInsurtechShoppingDataHandlerFactory */
/* loaded from: classes5.dex */
public final class C14735x3e9cd106 implements InterfaceC86007c<InsurtechShoppingUseCase> {
    private final InterfaceC83974a<InsurtechShoppingUseCase> insurtechShoppingUseCaseProvider;
    private final FlightsRateDetailsModule module;

    public C14735x3e9cd106(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<InsurtechShoppingUseCase> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.insurtechShoppingUseCaseProvider = interfaceC83974a;
    }

    public static C14735x3e9cd106 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<InsurtechShoppingUseCase> interfaceC83974a) {
        return new C14735x3e9cd106(flightsRateDetailsModule, interfaceC83974a);
    }

    public static InsurtechShoppingUseCase provideInsurtechShoppingDataHandler(FlightsRateDetailsModule flightsRateDetailsModule, InsurtechShoppingUseCase insurtechShoppingUseCase) {
        return (InsurtechShoppingUseCase) C86010f.m270122e(flightsRateDetailsModule.provideInsurtechShoppingDataHandler(insurtechShoppingUseCase));
    }

    @Override // xt3.InterfaceC83974a
    public InsurtechShoppingUseCase get() {
        return provideInsurtechShoppingDataHandler(this.module, this.insurtechShoppingUseCaseProvider.get());
    }
}
