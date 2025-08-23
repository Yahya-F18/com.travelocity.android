package com.expedia.profile.dagger;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NoOpNavigationModule_ProvideBottomSheetActionFactory implements InterfaceC86007c<Integer> {
    private final NoOpNavigationModule module;

    public NoOpNavigationModule_ProvideBottomSheetActionFactory(NoOpNavigationModule noOpNavigationModule) {
        this.module = noOpNavigationModule;
    }

    public static NoOpNavigationModule_ProvideBottomSheetActionFactory create(NoOpNavigationModule noOpNavigationModule) {
        return new NoOpNavigationModule_ProvideBottomSheetActionFactory(noOpNavigationModule);
    }

    public static int provideBottomSheetAction(NoOpNavigationModule noOpNavigationModule) {
        return noOpNavigationModule.provideBottomSheetAction();
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideBottomSheetAction(this.module));
    }
}
