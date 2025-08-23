package com.expedia.flights.rateDetails.insurtechshopping;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class InsurtechShoppingUseCase_Factory implements InterfaceC86007c<InsurtechShoppingUseCase> {
    private final InterfaceC83974a<BexApiContextInputProvider> bexApiContextInputProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public InsurtechShoppingUseCase_Factory(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.flightsSharedViewModelProvider = interfaceC83974a;
        this.bexApiContextInputProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static InsurtechShoppingUseCase_Factory create(InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new InsurtechShoppingUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static InsurtechShoppingUseCase newInstance(FlightsSharedViewModel flightsSharedViewModel, BexApiContextInputProvider bexApiContextInputProvider, TnLEvaluator tnLEvaluator) {
        return new InsurtechShoppingUseCase(flightsSharedViewModel, bexApiContextInputProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public InsurtechShoppingUseCase get() {
        return newInstance(this.flightsSharedViewModelProvider.get(), this.bexApiContextInputProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
