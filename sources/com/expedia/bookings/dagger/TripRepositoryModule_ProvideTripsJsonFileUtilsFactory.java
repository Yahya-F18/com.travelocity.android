package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.itin.tripstore.utils.TripsHasher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripRepositoryModule_ProvideTripsJsonFileUtilsFactory implements InterfaceC86007c<ITripsJsonFileUtils> {
    private final InterfaceC83974a<Context> contextProvider;
    private final TripRepositoryModule module;
    private final InterfaceC83974a<TripsHasher> tripsHasherProvider;

    public TripRepositoryModule_ProvideTripsJsonFileUtilsFactory(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<TripsHasher> interfaceC83974a2) {
        this.module = tripRepositoryModule;
        this.contextProvider = interfaceC83974a;
        this.tripsHasherProvider = interfaceC83974a2;
    }

    public static TripRepositoryModule_ProvideTripsJsonFileUtilsFactory create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<TripsHasher> interfaceC83974a2) {
        return new TripRepositoryModule_ProvideTripsJsonFileUtilsFactory(tripRepositoryModule, interfaceC83974a, interfaceC83974a2);
    }

    public static ITripsJsonFileUtils provideTripsJsonFileUtils(TripRepositoryModule tripRepositoryModule, Context context, TripsHasher tripsHasher) {
        return (ITripsJsonFileUtils) C86010f.m270122e(tripRepositoryModule.provideTripsJsonFileUtils(context, tripsHasher));
    }

    @Override // xt3.InterfaceC83974a
    public ITripsJsonFileUtils get() {
        return provideTripsJsonFileUtils(this.module, this.contextProvider.get(), this.tripsHasherProvider.get());
    }
}
