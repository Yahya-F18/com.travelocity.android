package com.expedia.bookings.sdui;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsRelevantActionsContainerSpacer_Factory implements InterfaceC86007c<TripsRelevantActionsContainerSpacer> {
    private final InterfaceC83974a<IFetchResources> resourceFetcherProvider;

    public TripsRelevantActionsContainerSpacer_Factory(InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.resourceFetcherProvider = interfaceC83974a;
    }

    public static TripsRelevantActionsContainerSpacer_Factory create(InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new TripsRelevantActionsContainerSpacer_Factory(interfaceC83974a);
    }

    public static TripsRelevantActionsContainerSpacer newInstance(IFetchResources iFetchResources) {
        return new TripsRelevantActionsContainerSpacer(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public TripsRelevantActionsContainerSpacer get() {
        return newInstance(this.resourceFetcherProvider.get());
    }
}
