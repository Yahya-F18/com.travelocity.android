package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.utils.GuestAndSharedHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideGuestAndSharedHelperFactory implements InterfaceC86007c<GuestAndSharedHelper> {
    private final InterfaceC83974a<GuestAndSharedHelperImpl> implProvider;
    private final TripModule module;

    public TripModule_ProvideGuestAndSharedHelperFactory(TripModule tripModule, InterfaceC83974a<GuestAndSharedHelperImpl> interfaceC83974a) {
        this.module = tripModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripModule_ProvideGuestAndSharedHelperFactory create(TripModule tripModule, InterfaceC83974a<GuestAndSharedHelperImpl> interfaceC83974a) {
        return new TripModule_ProvideGuestAndSharedHelperFactory(tripModule, interfaceC83974a);
    }

    public static GuestAndSharedHelper provideGuestAndSharedHelper(TripModule tripModule, GuestAndSharedHelperImpl guestAndSharedHelperImpl) {
        return (GuestAndSharedHelper) C86010f.m270122e(tripModule.provideGuestAndSharedHelper(guestAndSharedHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GuestAndSharedHelper get() {
        return provideGuestAndSharedHelper(this.module, this.implProvider.get());
    }
}
