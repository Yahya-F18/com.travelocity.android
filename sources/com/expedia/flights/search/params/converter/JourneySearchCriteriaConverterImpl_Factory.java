package com.expedia.flights.search.params.converter;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class JourneySearchCriteriaConverterImpl_Factory implements InterfaceC86007c<JourneySearchCriteriaConverterImpl> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public JourneySearchCriteriaConverterImpl_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a) {
        this.contextInputProvider = interfaceC83974a;
    }

    public static JourneySearchCriteriaConverterImpl_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a) {
        return new JourneySearchCriteriaConverterImpl_Factory(interfaceC83974a);
    }

    public static JourneySearchCriteriaConverterImpl newInstance(BexApiContextInputProvider bexApiContextInputProvider) {
        return new JourneySearchCriteriaConverterImpl(bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public JourneySearchCriteriaConverterImpl get() {
        return newInstance(this.contextInputProvider.get());
    }
}
