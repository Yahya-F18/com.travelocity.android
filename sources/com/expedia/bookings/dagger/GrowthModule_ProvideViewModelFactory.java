package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GrowthModule_ProvideViewModelFactory implements InterfaceC86007c<NewGrowthViewModel> {
    private final InterfaceC83974a<NewGrowthViewModelImpl> implProvider;
    private final GrowthModule module;

    public GrowthModule_ProvideViewModelFactory(GrowthModule growthModule, InterfaceC83974a<NewGrowthViewModelImpl> interfaceC83974a) {
        this.module = growthModule;
        this.implProvider = interfaceC83974a;
    }

    public static GrowthModule_ProvideViewModelFactory create(GrowthModule growthModule, InterfaceC83974a<NewGrowthViewModelImpl> interfaceC83974a) {
        return new GrowthModule_ProvideViewModelFactory(growthModule, interfaceC83974a);
    }

    public static NewGrowthViewModel provideViewModel(GrowthModule growthModule, NewGrowthViewModelImpl newGrowthViewModelImpl) {
        return (NewGrowthViewModel) C86010f.m270122e(growthModule.provideViewModel(newGrowthViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public NewGrowthViewModel get() {
        return provideViewModel(this.module, this.implProvider.get());
    }
}
