package com.expedia.flights.shared.viewModel;

import androidx.view.AbstractC4086d1;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightViewModelFactory_Factory implements InterfaceC86007c<FlightViewModelFactory> {
    private final InterfaceC83974a<Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>>> creatorsProvider;

    public FlightViewModelFactory_Factory(InterfaceC83974a<Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>>> interfaceC83974a) {
        this.creatorsProvider = interfaceC83974a;
    }

    public static FlightViewModelFactory_Factory create(InterfaceC83974a<Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>>> interfaceC83974a) {
        return new FlightViewModelFactory_Factory(interfaceC83974a);
    }

    public static FlightViewModelFactory newInstance(Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>> map) {
        return new FlightViewModelFactory(map);
    }

    @Override // xt3.InterfaceC83974a
    public FlightViewModelFactory get() {
        return newInstance(this.creatorsProvider.get());
    }
}
