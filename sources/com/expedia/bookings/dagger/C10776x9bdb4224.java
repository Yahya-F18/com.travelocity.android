package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvideDeepLinkActionLauncher$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10776x9bdb4224 implements InterfaceC86007c<DeepLinkActionHandler> {
    private final InterfaceC83974a<DeepLinkActionHandlerImpl> implProvider;

    public C10776x9bdb4224(InterfaceC83974a<DeepLinkActionHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10776x9bdb4224 create(InterfaceC83974a<DeepLinkActionHandlerImpl> interfaceC83974a) {
        return new C10776x9bdb4224(interfaceC83974a);
    }

    public static DeepLinkActionHandler provideDeepLinkActionLauncher$project_travelocityRelease(DeepLinkActionHandlerImpl deepLinkActionHandlerImpl) {
        return (DeepLinkActionHandler) C86010f.m270122e(AppModule.INSTANCE.provideDeepLinkActionLauncher$project_travelocityRelease(deepLinkActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkActionHandler get() {
        return provideDeepLinkActionLauncher$project_travelocityRelease(this.implProvider.get());
    }
}
