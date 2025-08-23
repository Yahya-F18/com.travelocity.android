package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import com.expedia.packages.psr.common.interceptors.PackagesNetworkLoggingInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.InterceptorModule_ProvidePackagesNetworkCallLoggerInterceptorFactory */
/* loaded from: classes4.dex */
public final class C10821xbea5f761 implements InterfaceC86007c<InterfaceC6282a> {
    private final InterfaceC83974a<PackagesNetworkLoggingInterceptor> implProvider;

    public C10821xbea5f761(InterfaceC83974a<PackagesNetworkLoggingInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10821xbea5f761 create(InterfaceC83974a<PackagesNetworkLoggingInterceptor> interfaceC83974a) {
        return new C10821xbea5f761(interfaceC83974a);
    }

    public static InterfaceC6282a providePackagesNetworkCallLoggerInterceptor(PackagesNetworkLoggingInterceptor packagesNetworkLoggingInterceptor) {
        return (InterfaceC6282a) C86010f.m270122e(InterceptorModule.INSTANCE.providePackagesNetworkCallLoggerInterceptor(packagesNetworkLoggingInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC6282a get() {
        return providePackagesNetworkCallLoggerInterceptor(this.implProvider.get());
    }
}
