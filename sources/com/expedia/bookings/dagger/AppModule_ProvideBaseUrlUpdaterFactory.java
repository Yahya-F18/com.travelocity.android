package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.retrofitPostCall.BaseUrlUpdater;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.DynamicBaseUrlInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideBaseUrlUpdaterFactory implements InterfaceC86007c<BaseUrlUpdater> {
    private final InterfaceC83974a<DynamicBaseUrlInterceptor> interceptorProvider;

    public AppModule_ProvideBaseUrlUpdaterFactory(InterfaceC83974a<DynamicBaseUrlInterceptor> interfaceC83974a) {
        this.interceptorProvider = interfaceC83974a;
    }

    public static AppModule_ProvideBaseUrlUpdaterFactory create(InterfaceC83974a<DynamicBaseUrlInterceptor> interfaceC83974a) {
        return new AppModule_ProvideBaseUrlUpdaterFactory(interfaceC83974a);
    }

    public static BaseUrlUpdater provideBaseUrlUpdater(DynamicBaseUrlInterceptor dynamicBaseUrlInterceptor) {
        return (BaseUrlUpdater) C86010f.m270122e(AppModule.INSTANCE.provideBaseUrlUpdater(dynamicBaseUrlInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public BaseUrlUpdater get() {
        return provideBaseUrlUpdater(this.interceptorProvider.get());
    }
}
