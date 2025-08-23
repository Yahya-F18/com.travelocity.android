package com.expedia.profile.rewards.hub;

import com.expedia.profile.rewards.hub.RewardsHubScreenViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RewardsHubScreenViewModel_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final RewardsHubScreenViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new RewardsHubScreenViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static RewardsHubScreenViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return RewardsHubScreenViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
