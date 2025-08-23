package com.expedia.bookingservicing.acceptChanges.flight.screens.review.p093vm;

import com.expedia.bookingservicing.acceptChanges.flight.screens.review.p093vm.AcceptReviewVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AcceptReviewVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final AcceptReviewVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new AcceptReviewVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static AcceptReviewVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return AcceptReviewVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
