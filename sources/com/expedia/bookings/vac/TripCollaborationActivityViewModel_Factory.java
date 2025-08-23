package com.expedia.bookings.vac;

import android.content.SharedPreferences;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripCollaborationActivityViewModel_Factory implements InterfaceC86007c<TripCollaborationActivityViewModel> {
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<UserState> userStateManagerProvider;

    public TripCollaborationActivityViewModel_Factory(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a3) {
        this.sharedPreferencesProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.posInfoProvider = interfaceC83974a3;
    }

    public static TripCollaborationActivityViewModel_Factory create(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a3) {
        return new TripCollaborationActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripCollaborationActivityViewModel newInstance(SharedPreferences sharedPreferences, UserState userState) {
        return new TripCollaborationActivityViewModel(sharedPreferences, userState);
    }

    @Override // xt3.InterfaceC83974a
    public TripCollaborationActivityViewModel get() {
        TripCollaborationActivityViewModel tripCollaborationActivityViewModelNewInstance = newInstance(this.sharedPreferencesProvider.get(), this.userStateManagerProvider.get());
        TripCollaborationActivityViewModel_MembersInjector.injectPosInfoProvider(tripCollaborationActivityViewModelNewInstance, this.posInfoProvider.get());
        return tripCollaborationActivityViewModelNewInstance;
    }
}
