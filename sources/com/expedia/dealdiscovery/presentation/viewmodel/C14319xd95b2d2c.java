package com.expedia.dealdiscovery.presentation.viewmodel;

import com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes5.dex */
public final class C14319xd95b2d2c implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C14319xd95b2d2c INSTANCE = new C14319xd95b2d2c();

        private InstanceHolder() {
        }
    }

    public static C14319xd95b2d2c create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return DealDiscoveryActivityViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
