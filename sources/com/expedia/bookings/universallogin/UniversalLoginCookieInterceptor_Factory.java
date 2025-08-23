package com.expedia.bookings.universallogin;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.CookieParser;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UniversalLoginCookieInterceptor_Factory implements InterfaceC86007c<UniversalLoginCookieInterceptor> {
    private final InterfaceC83974a<CookieParser> cookieParserProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ULCookiesProvider> ulCookiesProvider;

    public UniversalLoginCookieInterceptor_Factory(InterfaceC83974a<CookieParser> interfaceC83974a, InterfaceC83974a<ULCookiesProvider> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.cookieParserProvider = interfaceC83974a;
        this.ulCookiesProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static UniversalLoginCookieInterceptor_Factory create(InterfaceC83974a<CookieParser> interfaceC83974a, InterfaceC83974a<ULCookiesProvider> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new UniversalLoginCookieInterceptor_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static UniversalLoginCookieInterceptor newInstance(CookieParser cookieParser, ULCookiesProvider uLCookiesProvider, InterfaceC53109a<TnLEvaluator> interfaceC53109a) {
        return new UniversalLoginCookieInterceptor(cookieParser, uLCookiesProvider, interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginCookieInterceptor get() {
        return newInstance(this.cookieParserProvider.get(), this.ulCookiesProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider));
    }
}
