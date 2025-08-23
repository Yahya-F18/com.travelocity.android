package com.expedia.trips.provider;

import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.template.TemplateRepo;
import com.expedia.bookings.tnl.TnLSdkAdapter;
import com.expedia.offline.util.OfflineNetworkUtil;
import xj0.C83042e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsTemplateProviderViewModel_Factory implements InterfaceC86007c<TripsTemplateProviderViewModel> {
    private final InterfaceC83974a<C83042e> coreTemplateRepoProvider;
    private final InterfaceC83974a<OfflineNetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<TemplateRepo> templateRepoProvider;
    private final InterfaceC83974a<TnLSdkAdapter> tnlAdapterProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public TripsTemplateProviderViewModel_Factory(InterfaceC83974a<TemplateRepo> interfaceC83974a, InterfaceC83974a<C83042e> interfaceC83974a2, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a3, InterfaceC83974a<TnLSdkAdapter> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5) {
        this.templateRepoProvider = interfaceC83974a;
        this.coreTemplateRepoProvider = interfaceC83974a2;
        this.networkUtilProvider = interfaceC83974a3;
        this.tnlAdapterProvider = interfaceC83974a4;
        this.userLoginStateChangeListenerProvider = interfaceC83974a5;
    }

    public static TripsTemplateProviderViewModel_Factory create(InterfaceC83974a<TemplateRepo> interfaceC83974a, InterfaceC83974a<C83042e> interfaceC83974a2, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a3, InterfaceC83974a<TnLSdkAdapter> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5) {
        return new TripsTemplateProviderViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TripsTemplateProviderViewModel newInstance(TemplateRepo templateRepo, C83042e c83042e, OfflineNetworkUtil offlineNetworkUtil, TnLSdkAdapter tnLSdkAdapter, UserLoginStateChangeListener userLoginStateChangeListener) {
        return new TripsTemplateProviderViewModel(templateRepo, c83042e, offlineNetworkUtil, tnLSdkAdapter, userLoginStateChangeListener);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTemplateProviderViewModel get() {
        return newInstance(this.templateRepoProvider.get(), this.coreTemplateRepoProvider.get(), this.networkUtilProvider.get(), this.tnlAdapterProvider.get(), this.userLoginStateChangeListenerProvider.get());
    }
}
