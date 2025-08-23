package com.expedia.bookings.captcha;

import com.expedia.bookings.captcha.CaptchaWebViewViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CaptchaWebViewViewModel_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final CaptchaWebViewViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new CaptchaWebViewViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static CaptchaWebViewViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CaptchaWebViewViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
