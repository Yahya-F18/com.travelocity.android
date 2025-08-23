package com.expedia.bookings.vac;

import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class VacActivityViewModel_Factory implements InterfaceC86007c<VacActivityViewModel> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public VacActivityViewModel_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.endpointProviderInterfaceProvider = interfaceC83974a;
        this.posInfoProvider = interfaceC83974a2;
        this.tnlEvaluatorProvider = interfaceC83974a3;
    }

    public static VacActivityViewModel_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new VacActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static VacActivityViewModel newInstance(EndpointProviderInterface endpointProviderInterface) {
        return new VacActivityViewModel(endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public VacActivityViewModel get() {
        VacActivityViewModel vacActivityViewModelNewInstance = newInstance(this.endpointProviderInterfaceProvider.get());
        VacActivityViewModel_MembersInjector.injectPosInfoProvider(vacActivityViewModelNewInstance, this.posInfoProvider.get());
        VacActivityViewModel_MembersInjector.injectTnlEvaluator(vacActivityViewModelNewInstance, this.tnlEvaluatorProvider.get());
        return vacActivityViewModelNewInstance;
    }
}
