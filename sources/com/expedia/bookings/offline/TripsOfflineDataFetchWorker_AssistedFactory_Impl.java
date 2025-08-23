package com.expedia.bookings.offline;

import android.content.Context;
import androidx.work.WorkerParameters;
import xt3.InterfaceC83974a;
import yr3.C86008d;
import yr3.InterfaceC86011g;

/* loaded from: classes4.dex */
public final class TripsOfflineDataFetchWorker_AssistedFactory_Impl implements TripsOfflineDataFetchWorker_AssistedFactory {
    private final TripsOfflineDataFetchWorker_Factory delegateFactory;

    public TripsOfflineDataFetchWorker_AssistedFactory_Impl(TripsOfflineDataFetchWorker_Factory tripsOfflineDataFetchWorker_Factory) {
        this.delegateFactory = tripsOfflineDataFetchWorker_Factory;
    }

    public static InterfaceC86011g<TripsOfflineDataFetchWorker_AssistedFactory> createFactoryProvider(TripsOfflineDataFetchWorker_Factory tripsOfflineDataFetchWorker_Factory) {
        return C86008d.m270113a(new TripsOfflineDataFetchWorker_AssistedFactory_Impl(tripsOfflineDataFetchWorker_Factory));
    }

    @Override // com.expedia.bookings.offline.TripsOfflineDataFetchWorker_AssistedFactory, p610t4.InterfaceC71610b
    public TripsOfflineDataFetchWorker create(Context context, WorkerParameters workerParameters) {
        return this.delegateFactory.get(context, workerParameters);
    }

    public static InterfaceC83974a<TripsOfflineDataFetchWorker_AssistedFactory> create(TripsOfflineDataFetchWorker_Factory tripsOfflineDataFetchWorker_Factory) {
        return C86008d.m270113a(new TripsOfflineDataFetchWorker_AssistedFactory_Impl(tripsOfflineDataFetchWorker_Factory));
    }
}
