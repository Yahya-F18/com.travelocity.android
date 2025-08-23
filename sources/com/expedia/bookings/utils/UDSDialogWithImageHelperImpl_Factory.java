package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.squareup.picasso.C20383s;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UDSDialogWithImageHelperImpl_Factory implements InterfaceC86007c<UDSDialogWithImageHelperImpl> {
    private final InterfaceC83974a<C20383s> picassoProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public UDSDialogWithImageHelperImpl_Factory(InterfaceC83974a<C20383s> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2) {
        this.picassoProvider = interfaceC83974a;
        this.uriProvider = interfaceC83974a2;
    }

    public static UDSDialogWithImageHelperImpl_Factory create(InterfaceC83974a<C20383s> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2) {
        return new UDSDialogWithImageHelperImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static UDSDialogWithImageHelperImpl newInstance(C20383s c20383s, UriProvider uriProvider) {
        return new UDSDialogWithImageHelperImpl(c20383s, uriProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UDSDialogWithImageHelperImpl get() {
        return newInstance(this.picassoProvider.get(), this.uriProvider.get());
    }
}
