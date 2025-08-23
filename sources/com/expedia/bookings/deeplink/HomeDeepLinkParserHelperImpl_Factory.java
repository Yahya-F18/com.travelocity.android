package com.expedia.bookings.deeplink;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HomeDeepLinkParserHelperImpl_Factory implements InterfaceC86007c<HomeDeepLinkParserHelperImpl> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public HomeDeepLinkParserHelperImpl_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
    }

    public static HomeDeepLinkParserHelperImpl_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a) {
        return new HomeDeepLinkParserHelperImpl_Factory(interfaceC83974a);
    }

    public static HomeDeepLinkParserHelperImpl newInstance(PointOfSaleSource pointOfSaleSource) {
        return new HomeDeepLinkParserHelperImpl(pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public HomeDeepLinkParserHelperImpl get() {
        return newInstance(this.pointOfSaleSourceProvider.get());
    }
}
