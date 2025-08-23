package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideCustomerNotificationsDataSubjectFactory */
/* loaded from: classes5.dex */
public final class C14712x6acd583a implements InterfaceC86007c<C78332b<CustomerNotificationsData>> {
    private final FlightsRateDetailsCommonModule module;

    public C14712x6acd583a(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14712x6acd583a create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14712x6acd583a(flightsRateDetailsCommonModule);
    }

    public static C78332b<CustomerNotificationsData> provideCustomerNotificationsDataSubject(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsCommonModule.provideCustomerNotificationsDataSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<CustomerNotificationsData> get() {
        return provideCustomerNotificationsDataSubject(this.module);
    }
}
