package com.expedia.destination.p113di;

import com.expedia.destination.utils.TripCostEstimatorHelper;
import com.expedia.destination.utils.TripCostEstimatorHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationModule_TripCostEstimatorHelperFactory implements InterfaceC86007c<TripCostEstimatorHelper> {
    private final InterfaceC83974a<TripCostEstimatorHelperImpl> implProvider;

    public DestinationModule_TripCostEstimatorHelperFactory(InterfaceC83974a<TripCostEstimatorHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static DestinationModule_TripCostEstimatorHelperFactory create(InterfaceC83974a<TripCostEstimatorHelperImpl> interfaceC83974a) {
        return new DestinationModule_TripCostEstimatorHelperFactory(interfaceC83974a);
    }

    public static TripCostEstimatorHelper tripCostEstimatorHelper(TripCostEstimatorHelperImpl tripCostEstimatorHelperImpl) {
        return (TripCostEstimatorHelper) C86010f.m270122e(DestinationModule.INSTANCE.tripCostEstimatorHelper(tripCostEstimatorHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripCostEstimatorHelper get() {
        return tripCostEstimatorHelper(this.implProvider.get());
    }
}
