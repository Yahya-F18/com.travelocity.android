package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.flight.FlightProductTitleViewModelImpl;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideFlightProductTitleViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10845x115d3e2c implements InterfaceC86007c<ProductTitleViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<FlightProductTitleViewModelImpl> viewModelProvider;

    public C10845x115d3e2c(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<FlightProductTitleViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10845x115d3e2c create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<FlightProductTitleViewModelImpl> interfaceC83974a) {
        return new C10845x115d3e2c(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ProductTitleViewModel provideFlightProductTitleViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, FlightProductTitleViewModelImpl flightProductTitleViewModelImpl) {
        return (ProductTitleViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideFlightProductTitleViewModel$trips_release(flightProductTitleViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ProductTitleViewModel get() {
        return provideFlightProductTitleViewModel$trips_release(this.module, this.viewModelProvider.get());
    }
}
