package com.expedia.legacy.results.flexSearch;

import com.expedia.bookings.services.flights.graphql.FlexSearchServicesSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlexSearchServiceManager_Factory implements InterfaceC86007c<FlexSearchServiceManager> {
    private final InterfaceC83974a<FlexSearchServicesSource> flexSearchServicesProvider;

    public FlexSearchServiceManager_Factory(InterfaceC83974a<FlexSearchServicesSource> interfaceC83974a) {
        this.flexSearchServicesProvider = interfaceC83974a;
    }

    public static FlexSearchServiceManager_Factory create(InterfaceC83974a<FlexSearchServicesSource> interfaceC83974a) {
        return new FlexSearchServiceManager_Factory(interfaceC83974a);
    }

    public static FlexSearchServiceManager newInstance(FlexSearchServicesSource flexSearchServicesSource) {
        return new FlexSearchServiceManager(flexSearchServicesSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlexSearchServiceManager get() {
        return newInstance(this.flexSearchServicesProvider.get());
    }
}
