package com.expedia.bookings.dagger;

import android.content.res.AssetManager;
import com.expedia.bookings.platformfeatures.pos.AssetSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideAssetSource$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10906xd4df52da implements InterfaceC86007c<AssetSource> {
    private final InterfaceC83974a<AssetManager> assetManagerProvider;
    private final ItinScreenModule module;

    public C10906xd4df52da(ItinScreenModule itinScreenModule, InterfaceC83974a<AssetManager> interfaceC83974a) {
        this.module = itinScreenModule;
        this.assetManagerProvider = interfaceC83974a;
    }

    public static C10906xd4df52da create(ItinScreenModule itinScreenModule, InterfaceC83974a<AssetManager> interfaceC83974a) {
        return new C10906xd4df52da(itinScreenModule, interfaceC83974a);
    }

    public static AssetSource provideAssetSource$project_travelocityRelease(ItinScreenModule itinScreenModule, AssetManager assetManager) {
        return (AssetSource) C86010f.m270122e(itinScreenModule.provideAssetSource$project_travelocityRelease(assetManager));
    }

    @Override // xt3.InterfaceC83974a
    public AssetSource get() {
        return provideAssetSource$project_travelocityRelease(this.module, this.assetManagerProvider.get());
    }
}
