package com.expedia.bookings.deeplink.hob;

import com.expedia.bookings.deeplink.LandingDeepLinkParserHelper;
import com.expedia.bookings.services.blacksmith.BlacksmithService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HobDeeplinkParser_Factory implements InterfaceC86007c<HobDeeplinkParser> {
    private final InterfaceC83974a<BlacksmithService> blacksmithServiceProvider;
    private final InterfaceC83974a<LandingDeepLinkParserHelper> landingDeepLinkParserHelperProvider;

    public HobDeeplinkParser_Factory(InterfaceC83974a<BlacksmithService> interfaceC83974a, InterfaceC83974a<LandingDeepLinkParserHelper> interfaceC83974a2) {
        this.blacksmithServiceProvider = interfaceC83974a;
        this.landingDeepLinkParserHelperProvider = interfaceC83974a2;
    }

    public static HobDeeplinkParser_Factory create(InterfaceC83974a<BlacksmithService> interfaceC83974a, InterfaceC83974a<LandingDeepLinkParserHelper> interfaceC83974a2) {
        return new HobDeeplinkParser_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static HobDeeplinkParser newInstance(BlacksmithService blacksmithService, LandingDeepLinkParserHelper landingDeepLinkParserHelper) {
        return new HobDeeplinkParser(blacksmithService, landingDeepLinkParserHelper);
    }

    @Override // xt3.InterfaceC83974a
    public HobDeeplinkParser get() {
        return newInstance(this.blacksmithServiceProvider.get(), this.landingDeepLinkParserHelperProvider.get());
    }
}
