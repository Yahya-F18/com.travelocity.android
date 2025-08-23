package com.expedia.bookings.car.activity;

import com.expedia.bookings.car.p072vm.CarWebViewActivityViewModel;
import com.expedia.bookings.server.EndpointProviderInterface;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class CarWebViewActivity_MembersInjector implements InterfaceC53110b<CarWebViewActivity> {
    private final InterfaceC83974a<CarWebViewActivityViewModel> p0Provider;
    private final InterfaceC83974a<EndpointProviderInterface> p0Provider2;

    public CarWebViewActivity_MembersInjector(InterfaceC83974a<CarWebViewActivityViewModel> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        this.p0Provider = interfaceC83974a;
        this.p0Provider2 = interfaceC83974a2;
    }

    public static InterfaceC53110b<CarWebViewActivity> create(InterfaceC83974a<CarWebViewActivityViewModel> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2) {
        return new CarWebViewActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectSetCarWebViewActivityViewModel(CarWebViewActivity carWebViewActivity, CarWebViewActivityViewModel carWebViewActivityViewModel) {
        carWebViewActivity.setCarWebViewActivityViewModel(carWebViewActivityViewModel);
    }

    public static void injectSetEndpointProvider(CarWebViewActivity carWebViewActivity, EndpointProviderInterface endpointProviderInterface) {
        carWebViewActivity.setEndpointProvider(endpointProviderInterface);
    }

    public void injectMembers(CarWebViewActivity carWebViewActivity) {
        injectSetCarWebViewActivityViewModel(carWebViewActivity, this.p0Provider.get());
        injectSetEndpointProvider(carWebViewActivity, this.p0Provider2.get());
    }
}
