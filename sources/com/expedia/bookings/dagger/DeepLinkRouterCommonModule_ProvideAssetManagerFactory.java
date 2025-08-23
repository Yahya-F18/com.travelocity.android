package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.res.AssetManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideAssetManagerFactory implements InterfaceC86007c<AssetManager> {
    private final InterfaceC83974a<Context> contextProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvideAssetManagerFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.contextProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvideAssetManagerFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvideAssetManagerFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static AssetManager provideAssetManager(DeepLinkRouterCommonModule deepLinkRouterCommonModule, Context context) {
        return (AssetManager) C86010f.m270122e(deepLinkRouterCommonModule.provideAssetManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public AssetManager get() {
        return provideAssetManager(this.module, this.contextProvider.get());
    }
}
