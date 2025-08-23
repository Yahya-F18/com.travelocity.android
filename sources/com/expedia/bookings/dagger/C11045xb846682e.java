package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.itin.tripstore.utils.TripsHasher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.TripRepositoryModule_ProvideTripFoldersJsonFileUtils$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C11045xb846682e implements InterfaceC86007c<ITripsJsonFileUtils> {
    private final InterfaceC83974a<Context> contextProvider;
    private final TripRepositoryModule module;
    private final InterfaceC83974a<TripsHasher> tripsHasherProvider;

    public C11045xb846682e(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<TripsHasher> interfaceC83974a2) {
        this.module = tripRepositoryModule;
        this.contextProvider = interfaceC83974a;
        this.tripsHasherProvider = interfaceC83974a2;
    }

    public static C11045xb846682e create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<TripsHasher> interfaceC83974a2) {
        return new C11045xb846682e(tripRepositoryModule, interfaceC83974a, interfaceC83974a2);
    }

    public static ITripsJsonFileUtils provideTripFoldersJsonFileUtils$trips_release(TripRepositoryModule tripRepositoryModule, Context context, TripsHasher tripsHasher) {
        return (ITripsJsonFileUtils) C86010f.m270122e(tripRepositoryModule.provideTripFoldersJsonFileUtils$trips_release(context, tripsHasher));
    }

    @Override // xt3.InterfaceC83974a
    public ITripsJsonFileUtils get() {
        return provideTripFoldersJsonFileUtils$trips_release(this.module, this.contextProvider.get(), this.tripsHasherProvider.get());
    }
}
