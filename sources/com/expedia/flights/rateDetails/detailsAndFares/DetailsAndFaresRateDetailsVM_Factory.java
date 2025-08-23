package com.expedia.flights.rateDetails.detailsAndFares;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DetailsAndFaresRateDetailsVM_Factory implements InterfaceC86007c<DetailsAndFaresRateDetailsVM> {

    public static final class InstanceHolder {
        private static final DetailsAndFaresRateDetailsVM_Factory INSTANCE = new DetailsAndFaresRateDetailsVM_Factory();

        private InstanceHolder() {
        }
    }

    public static DetailsAndFaresRateDetailsVM_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DetailsAndFaresRateDetailsVM newInstance() {
        return new DetailsAndFaresRateDetailsVM();
    }

    @Override // xt3.InterfaceC83974a
    public DetailsAndFaresRateDetailsVM get() {
        return newInstance();
    }
}
