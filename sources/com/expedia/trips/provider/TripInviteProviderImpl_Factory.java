package com.expedia.trips.provider;

import com.expedia.bookings.itin.tripstore.utils.TripsShareableLink;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripInviteProviderImpl_Factory implements InterfaceC86007c<TripInviteProviderImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;
    private final InterfaceC83974a<SDUITripsViewRepo> repoProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TripsShareableLink> tripsShareableLinkProvider;

    public TripInviteProviderImpl_Factory(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2, InterfaceC83974a<TripsShareableLink> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        this.repoProvider = interfaceC83974a;
        this.coroutineScopeProvider = interfaceC83974a2;
        this.tripsShareableLinkProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
    }

    public static TripInviteProviderImpl_Factory create(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a2, InterfaceC83974a<TripsShareableLink> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        return new TripInviteProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripInviteProviderImpl newInstance(SDUITripsViewRepo sDUITripsViewRepo, InterfaceC84103o0 interfaceC84103o0, TripsShareableLink tripsShareableLink, SystemEventLogger systemEventLogger) {
        return new TripInviteProviderImpl(sDUITripsViewRepo, interfaceC84103o0, tripsShareableLink, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public TripInviteProviderImpl get() {
        return newInstance(this.repoProvider.get(), this.coroutineScopeProvider.get(), this.tripsShareableLinkProvider.get(), this.systemEventLoggerProvider.get());
    }
}
