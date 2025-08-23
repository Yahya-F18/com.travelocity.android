package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCardsVM;
import com.expedia.flights.search.FlightsSearchHandler;
import java.util.List;
import p415lq.FlightsPlacard;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideFlightRateDetailsMessagingCardsVMFactory */
/* loaded from: classes5.dex */
public final class C14713x1cb253fa implements InterfaceC86007c<FlightsRateDetailsMessagingCardsVM> {
    private final InterfaceC83974a<C78332b<List<FlightsPlacard>>> messagingCardResponseSubjectProvider;
    private final FlightsRateDetailsCommonModule module;
    private final InterfaceC83974a<FlightsSearchHandler> searchHandlerProvider;

    public C14713x1cb253fa(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a, InterfaceC83974a<FlightsSearchHandler> interfaceC83974a2) {
        this.module = flightsRateDetailsCommonModule;
        this.messagingCardResponseSubjectProvider = interfaceC83974a;
        this.searchHandlerProvider = interfaceC83974a2;
    }

    public static C14713x1cb253fa create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<C78332b<List<FlightsPlacard>>> interfaceC83974a, InterfaceC83974a<FlightsSearchHandler> interfaceC83974a2) {
        return new C14713x1cb253fa(flightsRateDetailsCommonModule, interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsRateDetailsMessagingCardsVM provideFlightRateDetailsMessagingCardsVM(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, C78332b<List<FlightsPlacard>> c78332b, FlightsSearchHandler flightsSearchHandler) {
        return (FlightsRateDetailsMessagingCardsVM) C86010f.m270122e(flightsRateDetailsCommonModule.provideFlightRateDetailsMessagingCardsVM(c78332b, flightsSearchHandler));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsRateDetailsMessagingCardsVM get() {
        return provideFlightRateDetailsMessagingCardsVM(this.module, this.messagingCardResponseSubjectProvider.get(), this.searchHandlerProvider.get());
    }
}
