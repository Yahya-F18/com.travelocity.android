package com.expedia.profile.utils;

import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UrlUtil_Factory implements InterfaceC86007c<UrlUtil> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public UrlUtil_Factory(InterfaceC83974a<UriProvider> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        this.uriProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
    }

    public static UrlUtil_Factory create(InterfaceC83974a<UriProvider> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        return new UrlUtil_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static UrlUtil newInstance(UriProvider uriProvider, BuildConfigProvider buildConfigProvider) {
        return new UrlUtil(uriProvider, buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UrlUtil get() {
        return newInstance(this.uriProvider.get(), this.buildConfigProvider.get());
    }
}
