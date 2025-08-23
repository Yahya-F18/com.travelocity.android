package com.expedia.bookings.http;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CaptchaWebViewActivityLauncher_Factory implements InterfaceC86007c<CaptchaWebViewActivityLauncher> {
    private final InterfaceC83974a<Context> contextProvider;

    public CaptchaWebViewActivityLauncher_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static CaptchaWebViewActivityLauncher_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new CaptchaWebViewActivityLauncher_Factory(interfaceC83974a);
    }

    public static CaptchaWebViewActivityLauncher newInstance(Context context) {
        return new CaptchaWebViewActivityLauncher(context);
    }

    @Override // xt3.InterfaceC83974a
    public CaptchaWebViewActivityLauncher get() {
        return newInstance(this.contextProvider.get());
    }
}
