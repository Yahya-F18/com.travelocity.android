package com.expedia.flights.results.oneKeyLoyalty.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyNetworkDataSource;
import com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.results.oneKeyLoyalty.dagger.OneKeyLoyaltyModule_ProvidesOneKeyLoyaltyRepository$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14930xf682f604 implements InterfaceC86007c<FlightsOneKeyLoyaltyRepositoryImpl> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextProvider;
    private final OneKeyLoyaltyModule module;
    private final InterfaceC83974a<FlightsOneKeyLoyaltyNetworkDataSource> networkDataSourceProvider;

    public C14930xf682f604(OneKeyLoyaltyModule oneKeyLoyaltyModule, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<FlightsOneKeyLoyaltyNetworkDataSource> interfaceC83974a2) {
        this.module = oneKeyLoyaltyModule;
        this.contextProvider = interfaceC83974a;
        this.networkDataSourceProvider = interfaceC83974a2;
    }

    public static C14930xf682f604 create(OneKeyLoyaltyModule oneKeyLoyaltyModule, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<FlightsOneKeyLoyaltyNetworkDataSource> interfaceC83974a2) {
        return new C14930xf682f604(oneKeyLoyaltyModule, interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsOneKeyLoyaltyRepositoryImpl providesOneKeyLoyaltyRepository$flights_release(OneKeyLoyaltyModule oneKeyLoyaltyModule, BexApiContextInputProvider bexApiContextInputProvider, FlightsOneKeyLoyaltyNetworkDataSource flightsOneKeyLoyaltyNetworkDataSource) {
        return (FlightsOneKeyLoyaltyRepositoryImpl) C86010f.m270122e(oneKeyLoyaltyModule.providesOneKeyLoyaltyRepository$flights_release(bexApiContextInputProvider, flightsOneKeyLoyaltyNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsOneKeyLoyaltyRepositoryImpl get() {
        return providesOneKeyLoyaltyRepository$flights_release(this.module, this.contextProvider.get(), this.networkDataSourceProvider.get());
    }
}
