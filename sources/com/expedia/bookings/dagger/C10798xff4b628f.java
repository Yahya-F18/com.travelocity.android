package com.expedia.bookings.dagger;

import com.expedia.communications.deeplink.CommunicationCenterDeeplinkHandler;
import com.expedia.communications.deeplink.CommunicationCenterDeeplinkHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterModule_ProvideCommunicationCenterDeeplinkHandler$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10798xff4b628f implements InterfaceC86007c<CommunicationCenterDeeplinkHandler> {
    private final InterfaceC83974a<CommunicationCenterDeeplinkHandlerImpl> implProvider;
    private final DeepLinkRouterModule module;

    public C10798xff4b628f(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<CommunicationCenterDeeplinkHandlerImpl> interfaceC83974a) {
        this.module = deepLinkRouterModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10798xff4b628f create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<CommunicationCenterDeeplinkHandlerImpl> interfaceC83974a) {
        return new C10798xff4b628f(deepLinkRouterModule, interfaceC83974a);
    }

    /* renamed from: provideCommunicationCenterDeeplinkHandler$project_travelocityRelease */
    public static CommunicationCenterDeeplinkHandler m40702x8005e177(DeepLinkRouterModule deepLinkRouterModule, CommunicationCenterDeeplinkHandlerImpl communicationCenterDeeplinkHandlerImpl) {
        return (CommunicationCenterDeeplinkHandler) C86010f.m270122e(deepLinkRouterModule.m40701x8005e177(communicationCenterDeeplinkHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterDeeplinkHandler get() {
        return m40702x8005e177(this.module, this.implProvider.get());
    }
}
