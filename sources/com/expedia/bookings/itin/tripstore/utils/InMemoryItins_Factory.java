package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.androidcommon.itin.ItinFiltersSource;
import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.utils.DateTimeSource;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InMemoryItins_Factory implements InterfaceC86007c<InMemoryItins> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<AbstractC80857y> ioSchedulerProvider;
    private final InterfaceC83974a<ItinFiltersSource> itinFiltersProvider;
    private final InterfaceC83974a<ItinSource> jsonUtilsProvider;
    private final InterfaceC83974a<TripSyncStateModel> tripSyncStateModelProvider;

    public InMemoryItins_Factory(InterfaceC83974a<ItinSource> interfaceC83974a, InterfaceC83974a<TripSyncStateModel> interfaceC83974a2, InterfaceC83974a<ItinFiltersSource> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5) {
        this.jsonUtilsProvider = interfaceC83974a;
        this.tripSyncStateModelProvider = interfaceC83974a2;
        this.itinFiltersProvider = interfaceC83974a3;
        this.dateTimeSourceProvider = interfaceC83974a4;
        this.ioSchedulerProvider = interfaceC83974a5;
    }

    public static InMemoryItins_Factory create(InterfaceC83974a<ItinSource> interfaceC83974a, InterfaceC83974a<TripSyncStateModel> interfaceC83974a2, InterfaceC83974a<ItinFiltersSource> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5) {
        return new InMemoryItins_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static InMemoryItins newInstance(ItinSource itinSource, TripSyncStateModel tripSyncStateModel, ItinFiltersSource itinFiltersSource, DateTimeSource dateTimeSource, AbstractC80857y abstractC80857y) {
        return new InMemoryItins(itinSource, tripSyncStateModel, itinFiltersSource, dateTimeSource, abstractC80857y);
    }

    @Override // xt3.InterfaceC83974a
    public InMemoryItins get() {
        return newInstance(this.jsonUtilsProvider.get(), this.tripSyncStateModelProvider.get(), this.itinFiltersProvider.get(), this.dateTimeSourceProvider.get(), this.ioSchedulerProvider.get());
    }
}
