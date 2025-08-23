package com.expedia.bookings.vac;

import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class TripCollaborationActivityViewModel_MembersInjector implements InterfaceC53110b<TripCollaborationActivityViewModel> {
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;

    public TripCollaborationActivityViewModel_MembersInjector(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a) {
        this.posInfoProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<TripCollaborationActivityViewModel> create(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a) {
        return new TripCollaborationActivityViewModel_MembersInjector(interfaceC83974a);
    }

    public static void injectPosInfoProvider(TripCollaborationActivityViewModel tripCollaborationActivityViewModel, IPOSInfoProvider iPOSInfoProvider) {
        tripCollaborationActivityViewModel.posInfoProvider = iPOSInfoProvider;
    }

    public void injectMembers(TripCollaborationActivityViewModel tripCollaborationActivityViewModel) {
        injectPosInfoProvider(tripCollaborationActivityViewModel, this.posInfoProvider.get());
    }
}
