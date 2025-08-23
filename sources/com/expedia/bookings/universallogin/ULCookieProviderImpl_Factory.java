package com.expedia.bookings.universallogin;

import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ULCookieProviderImpl_Factory implements InterfaceC86007c<ULCookieProviderImpl> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;

    public ULCookieProviderImpl_Factory(InterfaceC83974a<DateTimeSource> interfaceC83974a) {
        this.dateTimeSourceProvider = interfaceC83974a;
    }

    public static ULCookieProviderImpl_Factory create(InterfaceC83974a<DateTimeSource> interfaceC83974a) {
        return new ULCookieProviderImpl_Factory(interfaceC83974a);
    }

    public static ULCookieProviderImpl newInstance(DateTimeSource dateTimeSource) {
        return new ULCookieProviderImpl(dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public ULCookieProviderImpl get() {
        return newInstance(this.dateTimeSourceProvider.get());
    }
}
