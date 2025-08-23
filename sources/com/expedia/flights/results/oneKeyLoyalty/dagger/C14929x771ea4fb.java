package com.expedia.flights.results.oneKeyLoyalty.dagger;

import com.expedia.flights.results.oneKeyLoyalty.domain.useCases.DisplayOneKeyContentUseCase;
import com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.results.oneKeyLoyalty.dagger.OneKeyLoyaltyModule_ProvidesDisplayContentUseCase$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14929x771ea4fb implements InterfaceC86007c<DisplayOneKeyContentUseCase> {
    private final OneKeyLoyaltyModule module;
    private final InterfaceC83974a<FlightsOneKeyLoyaltyRepositoryImpl> repositoryProvider;

    public C14929x771ea4fb(OneKeyLoyaltyModule oneKeyLoyaltyModule, InterfaceC83974a<FlightsOneKeyLoyaltyRepositoryImpl> interfaceC83974a) {
        this.module = oneKeyLoyaltyModule;
        this.repositoryProvider = interfaceC83974a;
    }

    public static C14929x771ea4fb create(OneKeyLoyaltyModule oneKeyLoyaltyModule, InterfaceC83974a<FlightsOneKeyLoyaltyRepositoryImpl> interfaceC83974a) {
        return new C14929x771ea4fb(oneKeyLoyaltyModule, interfaceC83974a);
    }

    public static DisplayOneKeyContentUseCase providesDisplayContentUseCase$flights_release(OneKeyLoyaltyModule oneKeyLoyaltyModule, FlightsOneKeyLoyaltyRepositoryImpl flightsOneKeyLoyaltyRepositoryImpl) {
        return (DisplayOneKeyContentUseCase) C86010f.m270122e(oneKeyLoyaltyModule.providesDisplayContentUseCase$flights_release(flightsOneKeyLoyaltyRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DisplayOneKeyContentUseCase get() {
        return providesDisplayContentUseCase$flights_release(this.module, this.repositoryProvider.get());
    }
}
