package com.expedia.bookings.itin.confirmation.common;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class ItinConfirmationRouterActivity_MembersInjector implements InterfaceC53110b<ItinConfirmationRouterActivity> {
    private final InterfaceC83974a<ItinConfirmationRouterActivityViewModel> p0Provider;

    public ItinConfirmationRouterActivity_MembersInjector(InterfaceC83974a<ItinConfirmationRouterActivityViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<ItinConfirmationRouterActivity> create(InterfaceC83974a<ItinConfirmationRouterActivityViewModel> interfaceC83974a) {
        return new ItinConfirmationRouterActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectSetViewModel(ItinConfirmationRouterActivity itinConfirmationRouterActivity, ItinConfirmationRouterActivityViewModel itinConfirmationRouterActivityViewModel) {
        itinConfirmationRouterActivity.setViewModel(itinConfirmationRouterActivityViewModel);
    }

    public void injectMembers(ItinConfirmationRouterActivity itinConfirmationRouterActivity) {
        injectSetViewModel(itinConfirmationRouterActivity, this.p0Provider.get());
    }
}
