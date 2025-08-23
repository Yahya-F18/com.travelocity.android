package com.expedia.bookings.repo.priceinsight;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.flights.results.priceInsights.tracking.PriceInsightHSTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PriceInsightRepoHandlerImpl_Factory implements InterfaceC86007c<PriceInsightRepoHandlerImpl> {
    private final InterfaceC83974a<PriceInsightHSTracking> priceInsightHSTrackingProvider;
    private final InterfaceC83974a<PriceInsightRepo> priceInsightRepoProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public PriceInsightRepoHandlerImpl_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<PriceInsightHSTracking> interfaceC83974a2, InterfaceC83974a<PriceInsightRepo> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4) {
        this.userStateManagerProvider = interfaceC83974a;
        this.priceInsightHSTrackingProvider = interfaceC83974a2;
        this.priceInsightRepoProvider = interfaceC83974a3;
        this.userLoginStateChangeListenerProvider = interfaceC83974a4;
    }

    public static PriceInsightRepoHandlerImpl_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<PriceInsightHSTracking> interfaceC83974a2, InterfaceC83974a<PriceInsightRepo> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4) {
        return new PriceInsightRepoHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PriceInsightRepoHandlerImpl newInstance(IUserStateManager iUserStateManager, PriceInsightHSTracking priceInsightHSTracking, PriceInsightRepo priceInsightRepo, UserLoginStateChangeListener userLoginStateChangeListener) {
        return new PriceInsightRepoHandlerImpl(iUserStateManager, priceInsightHSTracking, priceInsightRepo, userLoginStateChangeListener);
    }

    @Override // xt3.InterfaceC83974a
    public PriceInsightRepoHandlerImpl get() {
        return newInstance(this.userStateManagerProvider.get(), this.priceInsightHSTrackingProvider.get(), this.priceInsightRepoProvider.get(), this.userLoginStateChangeListenerProvider.get());
    }
}
