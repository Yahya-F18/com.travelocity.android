package com.expedia.bookingservicing.genericBooking.headsUp.p101vm;

import com.expedia.bookingservicing.genericBooking.headsUp.p101vm.BookingServicingHeadsUpVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingHeadsUpVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final BookingServicingHeadsUpVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new BookingServicingHeadsUpVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static BookingServicingHeadsUpVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return BookingServicingHeadsUpVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
