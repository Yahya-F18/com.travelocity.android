package com.expedia.bookings.utils.navigation;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelNavUtils_Factory implements InterfaceC86007c<HotelNavUtils> {
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public HotelNavUtils_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        this.userStateManagerProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.endPointProvider = interfaceC83974a3;
    }

    public static HotelNavUtils_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        return new HotelNavUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelNavUtils newInstance(IUserStateManager iUserStateManager, TnLEvaluator tnLEvaluator, EndpointProviderInterface endpointProviderInterface) {
        return new HotelNavUtils(iUserStateManager, tnLEvaluator, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public HotelNavUtils get() {
        return newInstance(this.userStateManagerProvider.get(), this.tnLEvaluatorProvider.get(), this.endPointProvider.get());
    }
}
