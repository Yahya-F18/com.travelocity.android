package com.expedia.packages.common.udp.handler.flight;

import e52.InterfaceC24057e1;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ChangeFareInteractionHandlerImpl_Factory implements InterfaceC86007c<ChangeFareInteractionHandlerImpl> {
    private final InterfaceC83974a<C78332b<Boolean>> changeFareLoaderSubjectProvider;
    private final InterfaceC83974a<InterfaceC24057e1> flightsLinkLauncherProvider;

    public ChangeFareInteractionHandlerImpl_Factory(InterfaceC83974a<InterfaceC24057e1> interfaceC83974a, InterfaceC83974a<C78332b<Boolean>> interfaceC83974a2) {
        this.flightsLinkLauncherProvider = interfaceC83974a;
        this.changeFareLoaderSubjectProvider = interfaceC83974a2;
    }

    public static ChangeFareInteractionHandlerImpl_Factory create(InterfaceC83974a<InterfaceC24057e1> interfaceC83974a, InterfaceC83974a<C78332b<Boolean>> interfaceC83974a2) {
        return new ChangeFareInteractionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ChangeFareInteractionHandlerImpl newInstance(InterfaceC24057e1 interfaceC24057e1, C78332b<Boolean> c78332b) {
        return new ChangeFareInteractionHandlerImpl(interfaceC24057e1, c78332b);
    }

    @Override // xt3.InterfaceC83974a
    public ChangeFareInteractionHandlerImpl get() {
        return newInstance(this.flightsLinkLauncherProvider.get(), this.changeFareLoaderSubjectProvider.get());
    }
}
