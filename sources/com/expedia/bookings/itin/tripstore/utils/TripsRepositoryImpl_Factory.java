package com.expedia.bookings.itin.tripstore.utils;

import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsRepositoryImpl_Factory implements InterfaceC86007c<TripsRepositoryImpl> {
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<TripsHasher> hasherProvider;
    private final InterfaceC83974a<ITripsJsonFileUtils> tripDetailsJsonFileUtilsProvider;
    private final InterfaceC83974a<ITripsJsonFileUtils> tripFolderJsonFileUtilsProvider;

    public TripsRepositoryImpl_Factory(InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3, InterfaceC83974a<TripsHasher> interfaceC83974a4) {
        this.tripFolderJsonFileUtilsProvider = interfaceC83974a;
        this.tripDetailsJsonFileUtilsProvider = interfaceC83974a2;
        this.gsonProvider = interfaceC83974a3;
        this.hasherProvider = interfaceC83974a4;
    }

    public static TripsRepositoryImpl_Factory create(InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a, InterfaceC83974a<ITripsJsonFileUtils> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3, InterfaceC83974a<TripsHasher> interfaceC83974a4) {
        return new TripsRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsRepositoryImpl newInstance(ITripsJsonFileUtils iTripsJsonFileUtils, ITripsJsonFileUtils iTripsJsonFileUtils2, C19427e c19427e, TripsHasher tripsHasher) {
        return new TripsRepositoryImpl(iTripsJsonFileUtils, iTripsJsonFileUtils2, c19427e, tripsHasher);
    }

    @Override // xt3.InterfaceC83974a
    public TripsRepositoryImpl get() {
        return newInstance(this.tripFolderJsonFileUtilsProvider.get(), this.tripDetailsJsonFileUtilsProvider.get(), this.gsonProvider.get(), this.hasherProvider.get());
    }
}
