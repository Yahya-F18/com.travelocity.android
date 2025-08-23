package com.expedia.bookings.captcha;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CaptchaWebViewViewModel_Factory implements InterfaceC86007c<CaptchaWebViewViewModel> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public CaptchaWebViewViewModel_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static CaptchaWebViewViewModel_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new CaptchaWebViewViewModel_Factory(interfaceC83974a);
    }

    public static CaptchaWebViewViewModel newInstance(InterfaceC53109a<SystemEventLogger> interfaceC53109a) {
        return new CaptchaWebViewViewModel(interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public CaptchaWebViewViewModel get() {
        return newInstance(C86006b.m270108a(this.systemEventLoggerProvider));
    }
}
