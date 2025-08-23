package com.expedia.bookings.launch.sectionheader;

import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LobInfoProviderImpl_Factory implements InterfaceC86007c<LobInfoProviderImpl> {
    private final InterfaceC83974a<GlobalNavLobProvider> lobProvider;

    public LobInfoProviderImpl_Factory(InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a) {
        this.lobProvider = interfaceC83974a;
    }

    public static LobInfoProviderImpl_Factory create(InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a) {
        return new LobInfoProviderImpl_Factory(interfaceC83974a);
    }

    public static LobInfoProviderImpl newInstance(GlobalNavLobProvider globalNavLobProvider) {
        return new LobInfoProviderImpl(globalNavLobProvider);
    }

    @Override // xt3.InterfaceC83974a
    public LobInfoProviderImpl get() {
        return newInstance(this.lobProvider.get());
    }
}
