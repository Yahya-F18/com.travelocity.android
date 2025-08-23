package com.expedia.profile.account;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class VrbexProfileViewModel_Factory implements InterfaceC86007c<VrbexProfileViewModel> {
    private final InterfaceC83974a<EndpointProviderInterface> providerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> webViewHeaderProvider;

    public VrbexProfileViewModel_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3) {
        this.providerProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.webViewHeaderProvider = interfaceC83974a3;
    }

    public static VrbexProfileViewModel_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3) {
        return new VrbexProfileViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static VrbexProfileViewModel newInstance(EndpointProviderInterface endpointProviderInterface, IUserStateManager iUserStateManager, WebViewHeaderProvider webViewHeaderProvider) {
        return new VrbexProfileViewModel(endpointProviderInterface, iUserStateManager, webViewHeaderProvider);
    }

    @Override // xt3.InterfaceC83974a
    public VrbexProfileViewModel get() {
        return newInstance(this.providerProvider.get(), this.userStateManagerProvider.get(), this.webViewHeaderProvider.get());
    }
}
