package com.expedia.bookings.dagger;

import com.expedia.bookings.egTrueValue.EGTrueValueApi;
import com.expedia.bookings.server.EndpointProviderInterface;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EGTrueValueModule_ProvideEGTrueValueApiFactory implements InterfaceC86007c<EGTrueValueApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;

    public EGTrueValueModule_ProvideEGTrueValueApiFactory(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Retrofit.Builder> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        this.clientProvider = interfaceC83974a;
        this.retrofitBuilderProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
    }

    public static EGTrueValueModule_ProvideEGTrueValueApiFactory create(InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<Retrofit.Builder> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3) {
        return new EGTrueValueModule_ProvideEGTrueValueApiFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static EGTrueValueApi provideEGTrueValueApi(OkHttpClient okHttpClient, Retrofit.Builder builder, EndpointProviderInterface endpointProviderInterface) {
        return (EGTrueValueApi) C86010f.m270122e(EGTrueValueModule.INSTANCE.provideEGTrueValueApi(okHttpClient, builder, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public EGTrueValueApi get() {
        return provideEGTrueValueApi(this.clientProvider.get(), this.retrofitBuilderProvider.get(), this.endpointProvider.get());
    }
}
