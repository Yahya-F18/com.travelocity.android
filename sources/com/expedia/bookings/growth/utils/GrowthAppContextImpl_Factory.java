package com.expedia.bookings.growth.utils;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GrowthAppContextImpl_Factory implements InterfaceC86007c<GrowthAppContextImpl> {
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public GrowthAppContextImpl_Factory(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.posInfoProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
    }

    public static GrowthAppContextImpl_Factory create(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new GrowthAppContextImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GrowthAppContextImpl newInstance(IPOSInfoProvider iPOSInfoProvider, String str, StringSource stringSource) {
        return new GrowthAppContextImpl(iPOSInfoProvider, str, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public GrowthAppContextImpl get() {
        return newInstance(this.posInfoProvider.get(), this.endpointProvider.get(), this.stringSourceProvider.get());
    }
}
