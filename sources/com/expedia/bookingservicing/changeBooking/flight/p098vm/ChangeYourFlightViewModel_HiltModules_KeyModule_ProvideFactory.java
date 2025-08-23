package com.expedia.bookingservicing.changeBooking.flight.p098vm;

import com.expedia.bookingservicing.changeBooking.flight.p098vm.ChangeYourFlightViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChangeYourFlightViewModel_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final ChangeYourFlightViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new ChangeYourFlightViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static ChangeYourFlightViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ChangeYourFlightViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
