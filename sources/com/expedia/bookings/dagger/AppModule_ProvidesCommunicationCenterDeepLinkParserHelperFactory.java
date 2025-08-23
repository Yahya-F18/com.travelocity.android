package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelper;
import com.expedia.bookings.deeplink.CommunicationCenterDeepLinkParserHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesCommunicationCenterDeepLinkParserHelperFactory implements InterfaceC86007c<CommunicationCenterDeepLinkParserHelper> {
    private final InterfaceC83974a<CommunicationCenterDeepLinkParserHelperImpl> implProvider;

    public AppModule_ProvidesCommunicationCenterDeepLinkParserHelperFactory(InterfaceC83974a<CommunicationCenterDeepLinkParserHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesCommunicationCenterDeepLinkParserHelperFactory create(InterfaceC83974a<CommunicationCenterDeepLinkParserHelperImpl> interfaceC83974a) {
        return new AppModule_ProvidesCommunicationCenterDeepLinkParserHelperFactory(interfaceC83974a);
    }

    public static CommunicationCenterDeepLinkParserHelper providesCommunicationCenterDeepLinkParserHelper(CommunicationCenterDeepLinkParserHelperImpl communicationCenterDeepLinkParserHelperImpl) {
        return (CommunicationCenterDeepLinkParserHelper) C86010f.m270122e(AppModule.INSTANCE.providesCommunicationCenterDeepLinkParserHelper(communicationCenterDeepLinkParserHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterDeepLinkParserHelper get() {
        return providesCommunicationCenterDeepLinkParserHelper(this.implProvider.get());
    }
}
