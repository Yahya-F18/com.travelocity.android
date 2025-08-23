package com.expedia.productdetails.presentation.shareBanner;

import com.expedia.productdetails.presentation.shareBanner.ShareBannerViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ShareBannerViewModel_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final ShareBannerViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new ShareBannerViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static ShareBannerViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ShareBannerViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
