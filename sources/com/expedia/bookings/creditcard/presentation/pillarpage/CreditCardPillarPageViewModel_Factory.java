package com.expedia.bookings.creditcard.presentation.pillarpage;

import com.expedia.creditcard.analytics.CreditCardAnalyticsTracking;
import com.expedia.creditcard.analytics.performance.CreditCardPillarPageKeyComponents;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CreditCardPillarPageViewModel_Factory implements InterfaceC86007c<CreditCardPillarPageViewModel> {
    private final InterfaceC83974a<CreditCardAnalyticsTracking> analyticsTrackingProvider;
    private final InterfaceC83974a<CreditCardPillarPageKeyComponents> keyComponentsProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;

    public CreditCardPillarPageViewModel_Factory(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<CreditCardPillarPageKeyComponents> interfaceC83974a2, InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a3) {
        this.rumTrackerProvider = interfaceC83974a;
        this.keyComponentsProvider = interfaceC83974a2;
        this.analyticsTrackingProvider = interfaceC83974a3;
    }

    public static CreditCardPillarPageViewModel_Factory create(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<CreditCardPillarPageKeyComponents> interfaceC83974a2, InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a3) {
        return new CreditCardPillarPageViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CreditCardPillarPageViewModel newInstance(InterfaceC72640c0 interfaceC72640c0, CreditCardPillarPageKeyComponents creditCardPillarPageKeyComponents, CreditCardAnalyticsTracking creditCardAnalyticsTracking) {
        return new CreditCardPillarPageViewModel(interfaceC72640c0, creditCardPillarPageKeyComponents, creditCardAnalyticsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardPillarPageViewModel get() {
        return newInstance(this.rumTrackerProvider.get(), this.keyComponentsProvider.get(), this.analyticsTrackingProvider.get());
    }
}
