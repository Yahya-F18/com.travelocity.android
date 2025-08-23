package com.expedia.flights.results.flexSearch.dagger;

import com.expedia.flights.results.flexSearch.repository.FlightsFlexSearchV2NetworkDataSource;
import com.expedia.flights.results.flexSearch.repository.FlightsFlexSearchV2RepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.results.flexSearch.dagger.FlightsFlexSearchV2Module_ProvidesFlexGridRepository$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14897xda5abe35 implements InterfaceC86007c<FlightsFlexSearchV2RepositoryImpl> {
    private final InterfaceC83974a<FlightsFlexSearchV2NetworkDataSource> networkDataSourceProvider;

    public C14897xda5abe35(InterfaceC83974a<FlightsFlexSearchV2NetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C14897xda5abe35 create(InterfaceC83974a<FlightsFlexSearchV2NetworkDataSource> interfaceC83974a) {
        return new C14897xda5abe35(interfaceC83974a);
    }

    public static FlightsFlexSearchV2RepositoryImpl providesFlexGridRepository$flights_release(FlightsFlexSearchV2NetworkDataSource flightsFlexSearchV2NetworkDataSource) {
        return (FlightsFlexSearchV2RepositoryImpl) C86010f.m270122e(FlightsFlexSearchV2Module.INSTANCE.providesFlexGridRepository$flights_release(flightsFlexSearchV2NetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsFlexSearchV2RepositoryImpl get() {
        return providesFlexGridRepository$flights_release(this.networkDataSourceProvider.get());
    }
}
