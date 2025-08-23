package com.expedia.bookings.androidcommon.cookiemanagement.util;

import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CookieExpiryGeneratorImpl_Factory implements InterfaceC86007c<CookieExpiryGeneratorImpl> {
    private final InterfaceC83974a<DateTimeSource> dateProvider;

    public CookieExpiryGeneratorImpl_Factory(InterfaceC83974a<DateTimeSource> interfaceC83974a) {
        this.dateProvider = interfaceC83974a;
    }

    public static CookieExpiryGeneratorImpl_Factory create(InterfaceC83974a<DateTimeSource> interfaceC83974a) {
        return new CookieExpiryGeneratorImpl_Factory(interfaceC83974a);
    }

    public static CookieExpiryGeneratorImpl newInstance(DateTimeSource dateTimeSource) {
        return new CookieExpiryGeneratorImpl(dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public CookieExpiryGeneratorImpl get() {
        return newInstance(this.dateProvider.get());
    }
}
