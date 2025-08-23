package com.expedia.bookings.storefront.priceinsight;

import com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceInsightActionHandlerImpl_Factory implements InterfaceC86007c<PriceInsightActionHandlerImpl> {
    private final InterfaceC83974a<PriceInsightRepoHandler> priceInsightRepoHandlerProvider;
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public PriceInsightActionHandlerImpl_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<PriceInsightRepoHandler> interfaceC83974a2) {
        this.scopeProvider = interfaceC83974a;
        this.priceInsightRepoHandlerProvider = interfaceC83974a2;
    }

    public static PriceInsightActionHandlerImpl_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<PriceInsightRepoHandler> interfaceC83974a2) {
        return new PriceInsightActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PriceInsightActionHandlerImpl newInstance(InterfaceC84103o0 interfaceC84103o0, PriceInsightRepoHandler priceInsightRepoHandler) {
        return new PriceInsightActionHandlerImpl(interfaceC84103o0, priceInsightRepoHandler);
    }

    @Override // xt3.InterfaceC83974a
    public PriceInsightActionHandlerImpl get() {
        return newInstance(this.scopeProvider.get(), this.priceInsightRepoHandlerProvider.get());
    }
}
