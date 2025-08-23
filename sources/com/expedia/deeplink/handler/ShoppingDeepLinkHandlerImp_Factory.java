package com.expedia.deeplink.handler;

import com.expedia.bookings.deeplink.RootDeepLinkParser;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShoppingDeepLinkHandlerImp_Factory implements InterfaceC86007c<ShoppingDeepLinkHandlerImp> {
    private final InterfaceC83974a<RootDeepLinkParser> deepLinkParserProvider;
    private final InterfaceC83974a<Map<LineOfBusiness, LobDeepLinkHandler>> lobDeepLinkHandlersMapProvider;

    public ShoppingDeepLinkHandlerImp_Factory(InterfaceC83974a<RootDeepLinkParser> interfaceC83974a, InterfaceC83974a<Map<LineOfBusiness, LobDeepLinkHandler>> interfaceC83974a2) {
        this.deepLinkParserProvider = interfaceC83974a;
        this.lobDeepLinkHandlersMapProvider = interfaceC83974a2;
    }

    public static ShoppingDeepLinkHandlerImp_Factory create(InterfaceC83974a<RootDeepLinkParser> interfaceC83974a, InterfaceC83974a<Map<LineOfBusiness, LobDeepLinkHandler>> interfaceC83974a2) {
        return new ShoppingDeepLinkHandlerImp_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ShoppingDeepLinkHandlerImp newInstance(RootDeepLinkParser rootDeepLinkParser, Map<LineOfBusiness, LobDeepLinkHandler> map) {
        return new ShoppingDeepLinkHandlerImp(rootDeepLinkParser, map);
    }

    @Override // xt3.InterfaceC83974a
    public ShoppingDeepLinkHandlerImp get() {
        return newInstance(this.deepLinkParserProvider.get(), this.lobDeepLinkHandlersMapProvider.get());
    }
}
