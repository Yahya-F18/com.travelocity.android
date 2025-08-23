package com.expedia.bookings.itin.tripstore.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MostRelevantUpcomingTripFinder_Factory implements InterfaceC86007c<MostRelevantUpcomingTripFinder> {
    private final InterfaceC83974a<TripFolderFilterUtil> folderFiltersProvider;

    public MostRelevantUpcomingTripFinder_Factory(InterfaceC83974a<TripFolderFilterUtil> interfaceC83974a) {
        this.folderFiltersProvider = interfaceC83974a;
    }

    public static MostRelevantUpcomingTripFinder_Factory create(InterfaceC83974a<TripFolderFilterUtil> interfaceC83974a) {
        return new MostRelevantUpcomingTripFinder_Factory(interfaceC83974a);
    }

    public static MostRelevantUpcomingTripFinder newInstance(TripFolderFilterUtil tripFolderFilterUtil) {
        return new MostRelevantUpcomingTripFinder(tripFolderFilterUtil);
    }

    @Override // xt3.InterfaceC83974a
    public MostRelevantUpcomingTripFinder get() {
        return newInstance(this.folderFiltersProvider.get());
    }
}
