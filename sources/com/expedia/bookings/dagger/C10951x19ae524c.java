package com.expedia.bookings.dagger;

import com.expedia.bookings.services.TripAssistanceConsentServiceApi;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideTripAssistanceApi$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10951x19ae524c implements InterfaceC86007c<TripAssistanceConsentServiceApi> {
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final ItinScreenModule module;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;
    private final InterfaceC83974a<Retrofit.Builder> retrofitBuilderProvider;

    public C10951x19ae524c(ItinScreenModule itinScreenModule, InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Retrofit.Builder> interfaceC83974a4) {
        this.module = itinScreenModule;
        this.endpointProvider = interfaceC83974a;
        this.okHttpClientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.retrofitBuilderProvider = interfaceC83974a4;
    }

    public static C10951x19ae524c create(ItinScreenModule itinScreenModule, InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Retrofit.Builder> interfaceC83974a4) {
        return new C10951x19ae524c(itinScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripAssistanceConsentServiceApi provideTripAssistanceApi$project_travelocityRelease(ItinScreenModule itinScreenModule, String str, OkHttpClient okHttpClient, Interceptor interceptor, Retrofit.Builder builder) {
        return (TripAssistanceConsentServiceApi) C86010f.m270122e(itinScreenModule.provideTripAssistanceApi$project_travelocityRelease(str, okHttpClient, interceptor, builder));
    }

    @Override // xt3.InterfaceC83974a
    public TripAssistanceConsentServiceApi get() {
        return provideTripAssistanceApi$project_travelocityRelease(this.module, this.endpointProvider.get(), this.okHttpClientProvider.get(), this.interceptorProvider.get(), this.retrofitBuilderProvider.get());
    }
}
