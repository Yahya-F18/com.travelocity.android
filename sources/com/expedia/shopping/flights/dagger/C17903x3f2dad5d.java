package com.expedia.shopping.flights.dagger;

import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverterImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideJourneySearchCriteriaConverter$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17903x3f2dad5d implements InterfaceC86007c<JourneySearchCriteriaConverter> {
    private final InterfaceC83974a<JourneySearchCriteriaConverterImpl> journeySearchCriteriaConverterImplProvider;

    public C17903x3f2dad5d(InterfaceC83974a<JourneySearchCriteriaConverterImpl> interfaceC83974a) {
        this.journeySearchCriteriaConverterImplProvider = interfaceC83974a;
    }

    public static C17903x3f2dad5d create(InterfaceC83974a<JourneySearchCriteriaConverterImpl> interfaceC83974a) {
        return new C17903x3f2dad5d(interfaceC83974a);
    }

    public static JourneySearchCriteriaConverter provideJourneySearchCriteriaConverter$project_travelocityRelease(JourneySearchCriteriaConverterImpl journeySearchCriteriaConverterImpl) {
        return (JourneySearchCriteriaConverter) C86010f.m270122e(FlightModule.INSTANCE.provideJourneySearchCriteriaConverter$project_travelocityRelease(journeySearchCriteriaConverterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public JourneySearchCriteriaConverter get() {
        return provideJourneySearchCriteriaConverter$project_travelocityRelease(this.journeySearchCriteriaConverterImplProvider.get());
    }
}
