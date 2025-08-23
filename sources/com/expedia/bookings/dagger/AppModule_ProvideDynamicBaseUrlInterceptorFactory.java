package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.retrofitPostCall.DynamicBaseUrlInterceptor;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDynamicBaseUrlInterceptorFactory implements InterfaceC86007c<DynamicBaseUrlInterceptor> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideDynamicBaseUrlInterceptorFactory INSTANCE = new AppModule_ProvideDynamicBaseUrlInterceptorFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideDynamicBaseUrlInterceptorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DynamicBaseUrlInterceptor provideDynamicBaseUrlInterceptor() {
        return (DynamicBaseUrlInterceptor) C86010f.m270122e(AppModule.INSTANCE.provideDynamicBaseUrlInterceptor());
    }

    @Override // xt3.InterfaceC83974a
    public DynamicBaseUrlInterceptor get() {
        return provideDynamicBaseUrlInterceptor();
    }
}
