package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.repo.priceinsight.PriceInsightRepo;
import com.expedia.bookings.services.PriceInsightSpinnerService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidePriceInsightRepoFactory implements InterfaceC86007c<PriceInsightRepo> {
    private final InterfaceC83974a<PriceInsightSpinnerService> priceInsightSpinnerServiceProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public RepoModule_ProvidePriceInsightRepoFactory(InterfaceC83974a<PriceInsightSpinnerService> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        this.priceInsightSpinnerServiceProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
    }

    public static RepoModule_ProvidePriceInsightRepoFactory create(InterfaceC83974a<PriceInsightSpinnerService> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        return new RepoModule_ProvidePriceInsightRepoFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static PriceInsightRepo providePriceInsightRepo(PriceInsightSpinnerService priceInsightSpinnerService, UserState userState) {
        return (PriceInsightRepo) C86010f.m270122e(RepoModule.INSTANCE.providePriceInsightRepo(priceInsightSpinnerService, userState));
    }

    @Override // xt3.InterfaceC83974a
    public PriceInsightRepo get() {
        return providePriceInsightRepo(this.priceInsightSpinnerServiceProvider.get(), this.userStateProvider.get());
    }
}
