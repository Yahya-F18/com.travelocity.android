package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripRepositoryModule_ProvideReadJsonUtilFactory implements InterfaceC86007c<ItinSource> {
    private final TripRepositoryModule module;
    private final InterfaceC83974a<ITripsJsonFileUtils> tripsJsonFileUtilsProvider;

    public TripRepositoryModule_ProvideReadJsonUtilFactory(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a) {
        this.module = tripRepositoryModule;
        this.tripsJsonFileUtilsProvider = interfaceC83974a;
    }

    public static TripRepositoryModule_ProvideReadJsonUtilFactory create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a) {
        return new TripRepositoryModule_ProvideReadJsonUtilFactory(tripRepositoryModule, interfaceC83974a);
    }

    public static ItinSource provideReadJsonUtil(TripRepositoryModule tripRepositoryModule, ITripsJsonFileUtils iTripsJsonFileUtils) {
        return (ItinSource) C86010f.m270122e(tripRepositoryModule.provideReadJsonUtil(iTripsJsonFileUtils));
    }

    @Override // xt3.InterfaceC83974a
    public ItinSource get() {
        return provideReadJsonUtil(this.module, this.tripsJsonFileUtilsProvider.get());
    }
}
