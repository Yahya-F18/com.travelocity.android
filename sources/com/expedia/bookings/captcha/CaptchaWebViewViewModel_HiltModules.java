package com.expedia.bookings.captcha;

import androidx.view.AbstractC4086d1;

/* loaded from: classes4.dex */
public final class CaptchaWebViewViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract AbstractC4086d1 binds(CaptchaWebViewViewModel captchaWebViewViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private CaptchaWebViewViewModel_HiltModules() {
    }
}
