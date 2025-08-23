package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.tripstore.utils.TripFixedThreadPoolSchedulerFactory;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripRepositoryModule_ProvidesThreadPoolExecutorFactoryFactory implements InterfaceC86007c<TripFixedThreadPoolSchedulerFactory> {
    private final TripRepositoryModule module;

    public TripRepositoryModule_ProvidesThreadPoolExecutorFactoryFactory(TripRepositoryModule tripRepositoryModule) {
        this.module = tripRepositoryModule;
    }

    public static TripRepositoryModule_ProvidesThreadPoolExecutorFactoryFactory create(TripRepositoryModule tripRepositoryModule) {
        return new TripRepositoryModule_ProvidesThreadPoolExecutorFactoryFactory(tripRepositoryModule);
    }

    public static TripFixedThreadPoolSchedulerFactory providesThreadPoolExecutorFactory(TripRepositoryModule tripRepositoryModule) {
        return (TripFixedThreadPoolSchedulerFactory) C86010f.m270122e(tripRepositoryModule.providesThreadPoolExecutorFactory());
    }

    @Override // xt3.InterfaceC83974a
    public TripFixedThreadPoolSchedulerFactory get() {
        return providesThreadPoolExecutorFactory(this.module);
    }
}
