package com.expedia.bookings.androidcommon.cookiemanagement.webview;

import android.content.Context;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieManagementLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGWebViewFeature_Factory implements InterfaceC86007c<EGWebViewFeature> {
    private final InterfaceC83974a<Context> appContextProvider;
    private final InterfaceC83974a<EGCookieManagementLogger> loggerProvider;

    public EGWebViewFeature_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a2) {
        this.appContextProvider = interfaceC83974a;
        this.loggerProvider = interfaceC83974a2;
    }

    public static EGWebViewFeature_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a2) {
        return new EGWebViewFeature_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static EGWebViewFeature newInstance(Context context, EGCookieManagementLogger eGCookieManagementLogger) {
        return new EGWebViewFeature(context, eGCookieManagementLogger);
    }

    @Override // xt3.InterfaceC83974a
    public EGWebViewFeature get() {
        return newInstance(this.appContextProvider.get(), this.loggerProvider.get());
    }
}
