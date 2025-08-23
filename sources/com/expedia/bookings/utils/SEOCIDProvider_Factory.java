package com.expedia.bookings.utils;

import com.expedia.bookings.services.HTMLServices;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SEOCIDProvider_Factory implements InterfaceC86007c<SEOCIDProvider> {
    private final InterfaceC83974a<HTMLServices> htmlServicesProvider;
    private final InterfaceC83974a<HttpUrlParser> httpUrlParserProvider;

    public SEOCIDProvider_Factory(InterfaceC83974a<HTMLServices> interfaceC83974a, InterfaceC83974a<HttpUrlParser> interfaceC83974a2) {
        this.htmlServicesProvider = interfaceC83974a;
        this.httpUrlParserProvider = interfaceC83974a2;
    }

    public static SEOCIDProvider_Factory create(InterfaceC83974a<HTMLServices> interfaceC83974a, InterfaceC83974a<HttpUrlParser> interfaceC83974a2) {
        return new SEOCIDProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SEOCIDProvider newInstance(HTMLServices hTMLServices, HttpUrlParser httpUrlParser) {
        return new SEOCIDProvider(hTMLServices, httpUrlParser);
    }

    @Override // xt3.InterfaceC83974a
    public SEOCIDProvider get() {
        return newInstance(this.htmlServicesProvider.get(), this.httpUrlParserProvider.get());
    }
}
