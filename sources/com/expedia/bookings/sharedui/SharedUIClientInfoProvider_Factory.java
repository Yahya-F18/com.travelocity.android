package com.expedia.bookings.sharedui;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SharedUIClientInfoProvider_Factory implements InterfaceC86007c<SharedUIClientInfoProvider> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SharedUIClientInfoProvider_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static SharedUIClientInfoProvider_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new SharedUIClientInfoProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SharedUIClientInfoProvider newInstance(PointOfSaleSource pointOfSaleSource, StringSource stringSource) {
        return new SharedUIClientInfoProvider(pointOfSaleSource, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public SharedUIClientInfoProvider get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.stringSourceProvider.get());
    }
}
