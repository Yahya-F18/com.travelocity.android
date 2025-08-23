package com.expedia.bookings.launch.widget;

import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class CruiseLinkOffDialogFragment_MembersInjector implements InterfaceC53110b<CruiseLinkOffDialogFragment> {
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;

    public CruiseLinkOffDialogFragment_MembersInjector(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a) {
        this.navUtilsWrapperProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<CruiseLinkOffDialogFragment> create(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a) {
        return new CruiseLinkOffDialogFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectNavUtilsWrapper(CruiseLinkOffDialogFragment cruiseLinkOffDialogFragment, NavUtilsWrapper navUtilsWrapper) {
        cruiseLinkOffDialogFragment.navUtilsWrapper = navUtilsWrapper;
    }

    public void injectMembers(CruiseLinkOffDialogFragment cruiseLinkOffDialogFragment) {
        injectNavUtilsWrapper(cruiseLinkOffDialogFragment, this.navUtilsWrapperProvider.get());
    }
}
