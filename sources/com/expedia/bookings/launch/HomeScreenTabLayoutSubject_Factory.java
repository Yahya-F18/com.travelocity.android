package com.expedia.bookings.launch;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HomeScreenTabLayoutSubject_Factory implements InterfaceC86007c<HomeScreenTabLayoutSubject> {
    private final InterfaceC83974a<HomeScreenBottomNavHelper> bottomNavHelperProvider;
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public HomeScreenTabLayoutSubject_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<HomeScreenBottomNavHelper> interfaceC83974a2) {
        this.scopeProvider = interfaceC83974a;
        this.bottomNavHelperProvider = interfaceC83974a2;
    }

    public static HomeScreenTabLayoutSubject_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<HomeScreenBottomNavHelper> interfaceC83974a2) {
        return new HomeScreenTabLayoutSubject_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static HomeScreenTabLayoutSubject newInstance(InterfaceC84103o0 interfaceC84103o0, HomeScreenBottomNavHelper homeScreenBottomNavHelper) {
        return new HomeScreenTabLayoutSubject(interfaceC84103o0, homeScreenBottomNavHelper);
    }

    @Override // xt3.InterfaceC83974a
    public HomeScreenTabLayoutSubject get() {
        return newInstance(this.scopeProvider.get(), this.bottomNavHelperProvider.get());
    }
}
