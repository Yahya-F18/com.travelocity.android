package com.expedia.bookings.dagger;

import com.expedia.account.AccountService;
import com.expedia.account.onetap.OneTapHelper;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.UserAgentStringProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideAccountServiceFactory implements InterfaceC86007c<AccountService> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final UserModule module;
    private final InterfaceC83974a<OneTapHelper> oneTapHelperProvider;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;
    private final InterfaceC83974a<UserAgentStringProvider> providerProvider;

    public UserModule_ProvideAccountServiceFactory(UserModule userModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OneTapHelper> interfaceC83974a3, InterfaceC83974a<UserAgentStringProvider> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5) {
        this.module = userModule;
        this.clientProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.oneTapHelperProvider = interfaceC83974a3;
        this.providerProvider = interfaceC83974a4;
        this.posSourceProvider = interfaceC83974a5;
    }

    public static UserModule_ProvideAccountServiceFactory create(UserModule userModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<OneTapHelper> interfaceC83974a3, InterfaceC83974a<UserAgentStringProvider> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5) {
        return new UserModule_ProvideAccountServiceFactory(userModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AccountService provideAccountService(UserModule userModule, OkHttpClient okHttpClient, EndpointProviderInterface endpointProviderInterface, OneTapHelper oneTapHelper, UserAgentStringProvider userAgentStringProvider, PointOfSaleSource pointOfSaleSource) {
        return (AccountService) C86010f.m270122e(userModule.provideAccountService(okHttpClient, endpointProviderInterface, oneTapHelper, userAgentStringProvider, pointOfSaleSource));
    }

    @Override // xt3.InterfaceC83974a
    public AccountService get() {
        return provideAccountService(this.module, this.clientProvider.get(), this.endpointProvider.get(), this.oneTapHelperProvider.get(), this.providerProvider.get(), this.posSourceProvider.get());
    }
}
