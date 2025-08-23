package com.expedia.bookings.dagger;

import com.expedia.profile.profilebase.TravelerInfoActionHandlerImpl;
import mr3.InterfaceC53110b;
import uw1.InterfaceC76718c;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class TravelerInfoModule_MembersInjector implements InterfaceC53110b<TravelerInfoModule> {
    private final InterfaceC83974a<TravelerInfoActionHandlerImpl> implProvider;

    public TravelerInfoModule_MembersInjector(InterfaceC83974a<TravelerInfoActionHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<TravelerInfoModule> create(InterfaceC83974a<TravelerInfoActionHandlerImpl> interfaceC83974a) {
        return new TravelerInfoModule_MembersInjector(interfaceC83974a);
    }

    public static InterfaceC76718c injectProvideTravelerInfoActionHandler(TravelerInfoModule travelerInfoModule, TravelerInfoActionHandlerImpl travelerInfoActionHandlerImpl) {
        return travelerInfoModule.provideTravelerInfoActionHandler(travelerInfoActionHandlerImpl);
    }

    public void injectMembers(TravelerInfoModule travelerInfoModule) {
        injectProvideTravelerInfoActionHandler(travelerInfoModule, this.implProvider.get());
    }
}
