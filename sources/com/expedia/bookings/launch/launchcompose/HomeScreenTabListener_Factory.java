package com.expedia.bookings.launch.launchcompose;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HomeScreenTabListener_Factory implements InterfaceC86007c<HomeScreenTabListener> {
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public HomeScreenTabListener_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        this.scopeProvider = interfaceC83974a;
    }

    public static HomeScreenTabListener_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        return new HomeScreenTabListener_Factory(interfaceC83974a);
    }

    public static HomeScreenTabListener newInstance(InterfaceC84103o0 interfaceC84103o0) {
        return new HomeScreenTabListener(interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public HomeScreenTabListener get() {
        return newInstance(this.scopeProvider.get());
    }
}
