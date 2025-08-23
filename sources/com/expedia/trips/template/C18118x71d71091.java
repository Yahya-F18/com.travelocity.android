package com.expedia.trips.template;

import com.expedia.trips.template.TripsTemplateFragmentViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.trips.template.TripsTemplateFragmentViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C18118x71d71091 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.trips.template.TripsTemplateFragmentViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C18118x71d71091 INSTANCE = new C18118x71d71091();

        private InstanceHolder() {
        }
    }

    public static C18118x71d71091 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return TripsTemplateFragmentViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
