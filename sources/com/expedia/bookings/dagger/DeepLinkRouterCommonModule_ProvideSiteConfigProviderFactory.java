package com.expedia.bookings.dagger;

import android.content.Context;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideSiteConfigProviderFactory implements InterfaceC86007c<Set<String>> {
    private final InterfaceC83974a<Context> contextProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvideSiteConfigProviderFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.contextProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvideSiteConfigProviderFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvideSiteConfigProviderFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static Set<String> provideSiteConfigProvider(DeepLinkRouterCommonModule deepLinkRouterCommonModule, Context context) {
        return (Set) C86010f.m270122e(deepLinkRouterCommonModule.provideSiteConfigProvider(context));
    }

    @Override // xt3.InterfaceC83974a
    public Set<String> get() {
        return provideSiteConfigProvider(this.module, this.contextProvider.get());
    }
}
