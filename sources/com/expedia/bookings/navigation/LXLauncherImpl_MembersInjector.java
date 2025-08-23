package com.expedia.bookings.navigation;

import com.expedia.p125lx.common.LXNavigator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class LXLauncherImpl_MembersInjector implements InterfaceC53110b<LXLauncherImpl> {
    private final InterfaceC83974a<LXNavigator> p0Provider;

    public LXLauncherImpl_MembersInjector(InterfaceC83974a<LXNavigator> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<LXLauncherImpl> create(InterfaceC83974a<LXNavigator> interfaceC83974a) {
        return new LXLauncherImpl_MembersInjector(interfaceC83974a);
    }

    public static void injectSetLxNavigator(LXLauncherImpl lXLauncherImpl, LXNavigator lXNavigator) {
        lXLauncherImpl.setLxNavigator(lXNavigator);
    }

    public void injectMembers(LXLauncherImpl lXLauncherImpl) {
        injectSetLxNavigator(lXLauncherImpl, this.p0Provider.get());
    }
}
