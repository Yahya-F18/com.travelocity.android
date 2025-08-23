package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterCommonModule_ProvideDeepLinkLogger$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10792x25eff57 implements InterfaceC86007c<DeepLinkLogger> {
    private final DeepLinkRouterCommonModule module;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public C10792x25eff57(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static C10792x25eff57 create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new C10792x25eff57(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static DeepLinkLogger provideDeepLinkLogger$project_travelocityRelease(DeepLinkRouterCommonModule deepLinkRouterCommonModule, SystemEventLogger systemEventLogger) {
        return (DeepLinkLogger) C86010f.m270122e(deepLinkRouterCommonModule.provideDeepLinkLogger$project_travelocityRelease(systemEventLogger));
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkLogger get() {
        return provideDeepLinkLogger$project_travelocityRelease(this.module, this.systemEventLoggerProvider.get());
    }
}
