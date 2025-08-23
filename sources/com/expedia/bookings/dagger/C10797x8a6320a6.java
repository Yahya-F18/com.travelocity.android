package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.VrboDeepLinkParserHelper;
import com.expedia.bookings.deeplink.VrboTripsDeepLinkParserHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterCommonModule_ProvideVrboDeepLinkParserHelperFactory */
/* loaded from: classes4.dex */
public final class C10797x8a6320a6 implements InterfaceC86007c<VrboDeepLinkParserHelper> {
    private final InterfaceC83974a<VrboTripsDeepLinkParserHelperImpl> implProvider;
    private final DeepLinkRouterCommonModule module;

    public C10797x8a6320a6(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<VrboTripsDeepLinkParserHelperImpl> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10797x8a6320a6 create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<VrboTripsDeepLinkParserHelperImpl> interfaceC83974a) {
        return new C10797x8a6320a6(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static VrboDeepLinkParserHelper provideVrboDeepLinkParserHelper(DeepLinkRouterCommonModule deepLinkRouterCommonModule, VrboTripsDeepLinkParserHelperImpl vrboTripsDeepLinkParserHelperImpl) {
        return (VrboDeepLinkParserHelper) C86010f.m270122e(deepLinkRouterCommonModule.provideVrboDeepLinkParserHelper(vrboTripsDeepLinkParserHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public VrboDeepLinkParserHelper get() {
        return provideVrboDeepLinkParserHelper(this.module, this.implProvider.get());
    }
}
