package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PersonalInfoModule_ProvideRecyclerViewSpacingFactory implements InterfaceC86007c<Integer> {
    private final PersonalInfoModule module;
    private final InterfaceC83974a<IFetchResources> resourcesSourceProvider;

    public PersonalInfoModule_ProvideRecyclerViewSpacingFactory(PersonalInfoModule personalInfoModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.module = personalInfoModule;
        this.resourcesSourceProvider = interfaceC83974a;
    }

    public static PersonalInfoModule_ProvideRecyclerViewSpacingFactory create(PersonalInfoModule personalInfoModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new PersonalInfoModule_ProvideRecyclerViewSpacingFactory(personalInfoModule, interfaceC83974a);
    }

    public static int provideRecyclerViewSpacing(PersonalInfoModule personalInfoModule, IFetchResources iFetchResources) {
        return personalInfoModule.provideRecyclerViewSpacing(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideRecyclerViewSpacing(this.module, this.resourcesSourceProvider.get()));
    }
}
