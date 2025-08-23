package com.expedia.profile.dagger;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NoOpNavigationModule_ProvidePushActionFactory implements InterfaceC86007c<Integer> {
    private final NoOpNavigationModule module;

    public NoOpNavigationModule_ProvidePushActionFactory(NoOpNavigationModule noOpNavigationModule) {
        this.module = noOpNavigationModule;
    }

    public static NoOpNavigationModule_ProvidePushActionFactory create(NoOpNavigationModule noOpNavigationModule) {
        return new NoOpNavigationModule_ProvidePushActionFactory(noOpNavigationModule);
    }

    public static int providePushAction(NoOpNavigationModule noOpNavigationModule) {
        return noOpNavigationModule.providePushAction();
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(providePushAction(this.module));
    }
}
