package com.expedia.flights.rateDetails.dagger;

import md0.NotificationOptionalContextInput;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideNotificationOptionalContextSubjectFactory */
/* loaded from: classes5.dex */
public final class C14720xc964278a implements InterfaceC86007c<C78331a<NotificationOptionalContextInput>> {
    private final FlightsRateDetailsCommonModule module;

    public C14720xc964278a(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14720xc964278a create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14720xc964278a(flightsRateDetailsCommonModule);
    }

    public static C78331a<NotificationOptionalContextInput> provideNotificationOptionalContextSubject(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (C78331a) C86010f.m270122e(flightsRateDetailsCommonModule.provideNotificationOptionalContextSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<NotificationOptionalContextInput> get() {
        return provideNotificationOptionalContextSubject(this.module);
    }
}
