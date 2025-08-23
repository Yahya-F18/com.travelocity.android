package com.expedia.bookingservicing.search.reshop.p103vm;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReshopDetailsAndFaresVm_Factory implements InterfaceC86007c<ReshopDetailsAndFaresVm> {

    public static final class InstanceHolder {
        private static final ReshopDetailsAndFaresVm_Factory INSTANCE = new ReshopDetailsAndFaresVm_Factory();

        private InstanceHolder() {
        }
    }

    public static ReshopDetailsAndFaresVm_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReshopDetailsAndFaresVm newInstance() {
        return new ReshopDetailsAndFaresVm();
    }

    @Override // xt3.InterfaceC83974a
    public ReshopDetailsAndFaresVm get() {
        return newInstance();
    }
}
