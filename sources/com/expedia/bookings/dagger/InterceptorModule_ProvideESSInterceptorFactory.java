package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideESSInterceptorFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaIdProvider;

    public InterceptorModule_ProvideESSInterceptorFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.duaIdProvider = interfaceC83974a2;
    }

    public static InterceptorModule_ProvideESSInterceptorFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2) {
        return new InterceptorModule_ProvideESSInterceptorFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static Interceptor provideESSInterceptor(Context context, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideESSInterceptor(context, deviceUserAgentIdProvider));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideESSInterceptor(this.contextProvider.get(), this.duaIdProvider.get());
    }
}
