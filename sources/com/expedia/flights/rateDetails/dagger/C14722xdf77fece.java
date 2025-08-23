package com.expedia.flights.rateDetails.dagger;

import kotlin.Pair;
import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideSplitTicketMessagingCardDataSubjectFactory */
/* loaded from: classes5.dex */
public final class C14722xdf77fece implements InterfaceC86007c<C78332b<Pair<String, String>>> {
    private final FlightsRateDetailsCommonModule module;

    public C14722xdf77fece(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        this.module = flightsRateDetailsCommonModule;
    }

    public static C14722xdf77fece create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return new C14722xdf77fece(flightsRateDetailsCommonModule);
    }

    public static C78332b<Pair<String, String>> provideSplitTicketMessagingCardDataSubject(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule) {
        return (C78332b) C86010f.m270122e(flightsRateDetailsCommonModule.provideSplitTicketMessagingCardDataSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<Pair<String, String>> get() {
        return provideSplitTicketMessagingCardDataSubject(this.module);
    }
}
