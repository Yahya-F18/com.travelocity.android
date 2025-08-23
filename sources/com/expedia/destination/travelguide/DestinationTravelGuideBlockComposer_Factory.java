package com.expedia.destination.travelguide;

import com.expedia.destination.viewmodel.DestinationViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationTravelGuideBlockComposer_Factory implements InterfaceC86007c<DestinationTravelGuideBlockComposer> {
    private final InterfaceC83974a<DestinationViewModel> destinationViewModelProvider;

    public DestinationTravelGuideBlockComposer_Factory(InterfaceC83974a<DestinationViewModel> interfaceC83974a) {
        this.destinationViewModelProvider = interfaceC83974a;
    }

    public static DestinationTravelGuideBlockComposer_Factory create(InterfaceC83974a<DestinationViewModel> interfaceC83974a) {
        return new DestinationTravelGuideBlockComposer_Factory(interfaceC83974a);
    }

    public static DestinationTravelGuideBlockComposer newInstance(DestinationViewModel destinationViewModel) {
        return new DestinationTravelGuideBlockComposer(destinationViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public DestinationTravelGuideBlockComposer get() {
        return newInstance(this.destinationViewModelProvider.get());
    }
}
