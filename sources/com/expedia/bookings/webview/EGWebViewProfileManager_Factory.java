package com.expedia.bookings.webview;

import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieManagementLogger;
import com.expedia.bookings.androidcommon.cookiemanagement.webview.WebkitProfileStoreInstanceWrapper;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EGWebViewProfileManager_Factory implements InterfaceC86007c<EGWebViewProfileManager> {
    private final InterfaceC83974a<EGCookieManagementLogger> cookieLoggerProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<WebkitProfileStoreInstanceWrapper> profileStoreProvider;

    public EGWebViewProfileManager_Factory(InterfaceC83974a<WebkitProfileStoreInstanceWrapper> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a4) {
        this.profileStoreProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
        this.ioScopeProvider = interfaceC83974a3;
        this.cookieLoggerProvider = interfaceC83974a4;
    }

    public static EGWebViewProfileManager_Factory create(InterfaceC83974a<WebkitProfileStoreInstanceWrapper> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<EGCookieManagementLogger> interfaceC83974a4) {
        return new EGWebViewProfileManager_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static EGWebViewProfileManager newInstance(WebkitProfileStoreInstanceWrapper webkitProfileStoreInstanceWrapper, DateTimeSource dateTimeSource, InterfaceC84103o0 interfaceC84103o0, EGCookieManagementLogger eGCookieManagementLogger) {
        return new EGWebViewProfileManager(webkitProfileStoreInstanceWrapper, dateTimeSource, interfaceC84103o0, eGCookieManagementLogger);
    }

    @Override // xt3.InterfaceC83974a
    public EGWebViewProfileManager get() {
        return newInstance(this.profileStoreProvider.get(), this.dateTimeSourceProvider.get(), this.ioScopeProvider.get(), this.cookieLoggerProvider.get());
    }
}
