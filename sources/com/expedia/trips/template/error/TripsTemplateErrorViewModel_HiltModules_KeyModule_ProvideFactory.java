package com.expedia.trips.template.error;

import com.expedia.trips.template.error.TripsTemplateErrorViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsTemplateErrorViewModel_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final TripsTemplateErrorViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new TripsTemplateErrorViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static TripsTemplateErrorViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return TripsTemplateErrorViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
