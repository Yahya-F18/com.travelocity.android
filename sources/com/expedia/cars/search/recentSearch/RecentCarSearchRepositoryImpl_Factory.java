package com.expedia.cars.search.recentSearch;

import com.expedia.cars.utils.RecentSearchUtils;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class RecentCarSearchRepositoryImpl_Factory implements InterfaceC86007c<RecentCarSearchRepositoryImpl> {
    private final InterfaceC83974a<RecentSearchUtils> recentSearchUtilsProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public RecentCarSearchRepositoryImpl_Factory(InterfaceC83974a<RecentSearchUtils> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2) {
        this.recentSearchUtilsProvider = interfaceC83974a;
        this.subscribeOnProvider = interfaceC83974a2;
    }

    public static RecentCarSearchRepositoryImpl_Factory create(InterfaceC83974a<RecentSearchUtils> interfaceC83974a, InterfaceC83974a<AbstractC80857y> interfaceC83974a2) {
        return new RecentCarSearchRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static RecentCarSearchRepositoryImpl newInstance(RecentSearchUtils recentSearchUtils, AbstractC80857y abstractC80857y) {
        return new RecentCarSearchRepositoryImpl(recentSearchUtils, abstractC80857y);
    }

    @Override // xt3.InterfaceC83974a
    public RecentCarSearchRepositoryImpl get() {
        return newInstance(this.recentSearchUtilsProvider.get(), this.subscribeOnProvider.get());
    }
}
