package com.expedia.flights.shared.dagger;

import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverterImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideJourneySearchCriteriaConverter$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15167xd798d035 implements InterfaceC86007c<JourneySearchCriteriaConverter> {
    private final InterfaceC83974a<JourneySearchCriteriaConverterImpl> journeySearchCriteriaConverterImplProvider;
    private final FlightsLibSharedModule module;

    public C15167xd798d035(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<JourneySearchCriteriaConverterImpl> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.journeySearchCriteriaConverterImplProvider = interfaceC83974a;
    }

    public static C15167xd798d035 create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<JourneySearchCriteriaConverterImpl> interfaceC83974a) {
        return new C15167xd798d035(flightsLibSharedModule, interfaceC83974a);
    }

    public static JourneySearchCriteriaConverter provideJourneySearchCriteriaConverter$flights_release(FlightsLibSharedModule flightsLibSharedModule, JourneySearchCriteriaConverterImpl journeySearchCriteriaConverterImpl) {
        return (JourneySearchCriteriaConverter) C86010f.m270122e(flightsLibSharedModule.provideJourneySearchCriteriaConverter$flights_release(journeySearchCriteriaConverterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public JourneySearchCriteriaConverter get() {
        return provideJourneySearchCriteriaConverter$flights_release(this.module, this.journeySearchCriteriaConverterImplProvider.get());
    }
}
