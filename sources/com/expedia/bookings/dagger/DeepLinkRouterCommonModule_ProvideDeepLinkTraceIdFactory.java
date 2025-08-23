package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProvider;
import com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideDeepLinkTraceIdFactory implements InterfaceC86007c<DeeplinkTraceIdProvider> {
    private final InterfaceC83974a<DeeplinkTraceIdProviderImpl> implProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvideDeepLinkTraceIdFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<DeeplinkTraceIdProviderImpl> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvideDeepLinkTraceIdFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<DeeplinkTraceIdProviderImpl> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvideDeepLinkTraceIdFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static DeeplinkTraceIdProvider provideDeepLinkTraceId(DeepLinkRouterCommonModule deepLinkRouterCommonModule, DeeplinkTraceIdProviderImpl deeplinkTraceIdProviderImpl) {
        return (DeeplinkTraceIdProvider) C86010f.m270122e(deepLinkRouterCommonModule.provideDeepLinkTraceId(deeplinkTraceIdProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DeeplinkTraceIdProvider get() {
        return provideDeepLinkTraceId(this.module, this.implProvider.get());
    }
}
