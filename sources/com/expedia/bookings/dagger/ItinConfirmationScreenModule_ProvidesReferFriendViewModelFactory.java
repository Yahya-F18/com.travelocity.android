package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationScreenModule_ProvidesReferFriendViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<ItinConfirmationBannersViewModel> implProvider;
    private final ItinConfirmationScreenModule module;

    public ItinConfirmationScreenModule_ProvidesReferFriendViewModelFactory(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationBannersViewModel> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static ItinConfirmationScreenModule_ProvidesReferFriendViewModelFactory create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationBannersViewModel> interfaceC83974a) {
        return new ItinConfirmationScreenModule_ProvidesReferFriendViewModelFactory(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static AbstractC4086d1 providesReferFriendViewModel(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationBannersViewModel itinConfirmationBannersViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(itinConfirmationScreenModule.providesReferFriendViewModel(itinConfirmationBannersViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return providesReferFriendViewModel(this.module, this.implProvider.get());
    }
}
