package com.expedia.productdetails.presentation.shareBanner;

import androidx.view.AbstractC4086d1;

/* loaded from: classes6.dex */
public final class ShareBannerViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(ShareBannerViewModel shareBannerViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private ShareBannerViewModel_HiltModules() {
    }
}
