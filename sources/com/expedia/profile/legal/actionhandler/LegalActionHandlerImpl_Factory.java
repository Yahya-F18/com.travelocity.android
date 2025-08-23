package com.expedia.profile.legal.actionhandler;

import com.expedia.profile.common.UniversalProfileDefaultRouteHandler;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LegalActionHandlerImpl_Factory implements InterfaceC86007c<LegalActionHandlerImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;
    private final InterfaceC83974a<UniversalProfileDefaultRouteHandler> defaultRouteHandlerProvider;
    private final InterfaceC83974a<LegalLinksRouteHandler> legalLinksRouteHandlerProvider;

    public LegalActionHandlerImpl_Factory(InterfaceC83974a<LegalLinksRouteHandler> interfaceC83974a, InterfaceC83974a<UniversalProfileDefaultRouteHandler> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3) {
        this.legalLinksRouteHandlerProvider = interfaceC83974a;
        this.defaultRouteHandlerProvider = interfaceC83974a2;
        this.coroutineScopeProvider = interfaceC83974a3;
    }

    public static LegalActionHandlerImpl_Factory create(InterfaceC83974a<LegalLinksRouteHandler> interfaceC83974a, InterfaceC83974a<UniversalProfileDefaultRouteHandler> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3) {
        return new LegalActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LegalActionHandlerImpl newInstance(LegalLinksRouteHandler legalLinksRouteHandler, UniversalProfileDefaultRouteHandler universalProfileDefaultRouteHandler, InterfaceC84103o0 interfaceC84103o0) {
        return new LegalActionHandlerImpl(legalLinksRouteHandler, universalProfileDefaultRouteHandler, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public LegalActionHandlerImpl get() {
        return newInstance(this.legalLinksRouteHandlerProvider.get(), this.defaultRouteHandlerProvider.get(), this.coroutineScopeProvider.get());
    }
}
