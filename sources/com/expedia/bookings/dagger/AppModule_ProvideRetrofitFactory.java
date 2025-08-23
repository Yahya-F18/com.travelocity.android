package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.retrofitPostCall.DynamicBaseUrlInterceptor;
import com.expedia.bookings.tnl.TnLEvaluator;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideRetrofitFactory implements InterfaceC86007c<Retrofit> {
    private final InterfaceC83974a<DynamicBaseUrlInterceptor> interceptorProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public AppModule_ProvideRetrofitFactory(InterfaceC83974a<DynamicBaseUrlInterceptor> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.interceptorProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
    }

    public static AppModule_ProvideRetrofitFactory create(InterfaceC83974a<DynamicBaseUrlInterceptor> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new AppModule_ProvideRetrofitFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static Retrofit provideRetrofit(DynamicBaseUrlInterceptor dynamicBaseUrlInterceptor, TnLEvaluator tnLEvaluator) {
        return (Retrofit) C86010f.m270122e(AppModule.INSTANCE.provideRetrofit(dynamicBaseUrlInterceptor, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public Retrofit get() {
        return provideRetrofit(this.interceptorProvider.get(), this.tnlEvaluatorProvider.get());
    }
}
