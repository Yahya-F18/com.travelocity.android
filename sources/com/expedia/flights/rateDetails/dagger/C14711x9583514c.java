package com.expedia.flights.rateDetails.dagger;

import md0.NotificationOptionalContextInput;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideCustomerNotificationOptionalContextSubjectFactory */
/* loaded from: classes5.dex */
public final class C14711x9583514c implements InterfaceC86007c<C78331a<NotificationOptionalContextInput>> {
    private final FlightsRateDetailsCommonModule module;

    public C14711x9583514c(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14711x9583514c create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14711x9583514c(flightsRateDetailsCommonModule);
    }

    public static C78331a<NotificationOptionalContextInput> provideCustomerNotificationOptionalContextSubject(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (C78331a) C86010f.m270122e(flightsRateDetailsCommonModule.provideCustomerNotificationOptionalContextSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<NotificationOptionalContextInput> get() {
        return provideCustomerNotificationOptionalContextSubject(this.module);
    }
}
