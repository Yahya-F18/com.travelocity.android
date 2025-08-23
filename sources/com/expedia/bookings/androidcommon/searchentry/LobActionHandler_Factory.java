package com.expedia.bookings.androidcommon.searchentry;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class LobActionHandler_Factory implements InterfaceC86007c<LobActionHandler> {
    private final InterfaceC83974a<GlobalNavActionHandler> globalNavActionHandlerProvider;

    public LobActionHandler_Factory(InterfaceC83974a<GlobalNavActionHandler> interfaceC83974a) {
        this.globalNavActionHandlerProvider = interfaceC83974a;
    }

    public static LobActionHandler_Factory create(InterfaceC83974a<GlobalNavActionHandler> interfaceC83974a) {
        return new LobActionHandler_Factory(interfaceC83974a);
    }

    public static LobActionHandler newInstance(GlobalNavActionHandler globalNavActionHandler) {
        return new LobActionHandler(globalNavActionHandler);
    }

    @Override // xt3.InterfaceC83974a
    public LobActionHandler get() {
        return newInstance(this.globalNavActionHandlerProvider.get());
    }
}
