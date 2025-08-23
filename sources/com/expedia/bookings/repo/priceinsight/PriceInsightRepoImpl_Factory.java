package com.expedia.bookings.repo.priceinsight;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.PriceInsightSpinnerService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PriceInsightRepoImpl_Factory implements InterfaceC86007c<PriceInsightRepoImpl> {
    private final InterfaceC83974a<PriceInsightSpinnerService> priceInsightSpinnerServiceProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public PriceInsightRepoImpl_Factory(InterfaceC83974a<PriceInsightSpinnerService> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        this.priceInsightSpinnerServiceProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
    }

    public static PriceInsightRepoImpl_Factory create(InterfaceC83974a<PriceInsightSpinnerService> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        return new PriceInsightRepoImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PriceInsightRepoImpl newInstance(PriceInsightSpinnerService priceInsightSpinnerService, UserState userState) {
        return new PriceInsightRepoImpl(priceInsightSpinnerService, userState);
    }

    @Override // xt3.InterfaceC83974a
    public PriceInsightRepoImpl get() {
        return newInstance(this.priceInsightSpinnerServiceProvider.get(), this.userStateProvider.get());
    }
}
