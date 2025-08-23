package com.expedia.bookings.p076di;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.AccountSignInApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.di.ExpediaBookingsNetworkServiceModule_ProvideAccountSignInApiFactory */
/* loaded from: classes4.dex */
public final class C11164xde1a779c implements InterfaceC86007c<AccountSignInApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;

    public C11164xde1a779c(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Retrofit.Builder> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        this.clientProvider = interfaceC83974a;
        this.interceptorProvider = interfaceC83974a2;
        this.retrofitBuilderProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
    }

    public static C11164xde1a779c create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Interceptor> interfaceC83974a2, InterfaceC83974a<Retrofit.Builder> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        return new C11164xde1a779c(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AccountSignInApi provideAccountSignInApi(OkHttpClient okHttpClient, Interceptor interceptor, Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface) {
        return (AccountSignInApi) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideAccountSignInApi(okHttpClient, interceptor, builder, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public AccountSignInApi get() {
        return provideAccountSignInApi(this.clientProvider.get(), this.interceptorProvider.get(), this.retrofitBuilderProvider.get(), this.endpointProvider.get());
    }
}
