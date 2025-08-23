package com.expedia.bookings.dagger;

import android.content.res.AssetManager;
import com.expedia.bookings.deeplink.PointOfSaleDateFormatSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterCommonModule_ProvidePointOfSaleDateFormatSourceFactory */
/* loaded from: classes4.dex */
public final class C10796xd698a024 implements InterfaceC86007c<PointOfSaleDateFormatSource> {
    private final InterfaceC83974a<AssetManager> assetManagerProvider;
    private final DeepLinkRouterCommonModule module;

    public C10796xd698a024(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<AssetManager> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.assetManagerProvider = interfaceC83974a;
    }

    public static C10796xd698a024 create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<AssetManager> interfaceC83974a) {
        return new C10796xd698a024(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static PointOfSaleDateFormatSource providePointOfSaleDateFormatSource(DeepLinkRouterCommonModule deepLinkRouterCommonModule, AssetManager assetManager) {
        return (PointOfSaleDateFormatSource) C86010f.m270122e(deepLinkRouterCommonModule.providePointOfSaleDateFormatSource(assetManager));
    }

    @Override // xt3.InterfaceC83974a
    public PointOfSaleDateFormatSource get() {
        return providePointOfSaleDateFormatSource(this.module, this.assetManagerProvider.get());
    }
}
