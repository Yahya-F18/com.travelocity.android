package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningItemsUseCase_Factory implements InterfaceC86007c<TripPlanningItemsUseCase> {
    private final InterfaceC83974a<TripPlanningFoldersTracking> tripPlanningFoldersTrackingProvider;

    public TripPlanningItemsUseCase_Factory(InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a) {
        this.tripPlanningFoldersTrackingProvider = interfaceC83974a;
    }

    public static TripPlanningItemsUseCase_Factory create(InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a) {
        return new TripPlanningItemsUseCase_Factory(interfaceC83974a);
    }

    public static TripPlanningItemsUseCase newInstance(TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        return new TripPlanningItemsUseCase(tripPlanningFoldersTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningItemsUseCase get() {
        return newInstance(this.tripPlanningFoldersTrackingProvider.get());
    }
}
