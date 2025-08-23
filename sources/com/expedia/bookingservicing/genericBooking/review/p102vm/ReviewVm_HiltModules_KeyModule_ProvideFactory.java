package com.expedia.bookingservicing.genericBooking.review.p102vm;

import com.expedia.bookingservicing.genericBooking.review.p102vm.ReviewVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReviewVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final ReviewVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new ReviewVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static ReviewVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ReviewVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
