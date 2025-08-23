package com.expedia.bookings.tracking;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AuthenticationTrackingImpl_Factory implements InterfaceC86007c<AuthenticationTrackingImpl> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public AuthenticationTrackingImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static AuthenticationTrackingImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new AuthenticationTrackingImpl_Factory(interfaceC83974a);
    }

    public static AuthenticationTrackingImpl newInstance(StringSource stringSource) {
        return new AuthenticationTrackingImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public AuthenticationTrackingImpl get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
