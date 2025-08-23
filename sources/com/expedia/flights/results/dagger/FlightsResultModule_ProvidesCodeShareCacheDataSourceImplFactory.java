package com.expedia.flights.results.dagger;

import com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvidesCodeShareCacheDataSourceImplFactory implements InterfaceC86007c<CodeShareCacheDataSource> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvidesCodeShareCacheDataSourceImplFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvidesCodeShareCacheDataSourceImplFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvidesCodeShareCacheDataSourceImplFactory(flightsResultModule);
    }

    public static CodeShareCacheDataSource providesCodeShareCacheDataSourceImpl(FlightsResultModule flightsResultModule) {
        return (CodeShareCacheDataSource) C86010f.m270122e(flightsResultModule.providesCodeShareCacheDataSourceImpl());
    }

    @Override // xt3.InterfaceC83974a
    public CodeShareCacheDataSource get() {
        return providesCodeShareCacheDataSourceImpl(this.module);
    }
}
