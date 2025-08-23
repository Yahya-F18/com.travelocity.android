package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.incentives.IncentivesViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class IncentivesModule_ProvideIncentivesViewModelImplFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<IncentivesViewModelImpl> implProvider;
    private final IncentivesModule module;

    public IncentivesModule_ProvideIncentivesViewModelImplFactory(IncentivesModule incentivesModule, InterfaceC83974a<IncentivesViewModelImpl> interfaceC83974a) {
        this.module = incentivesModule;
        this.implProvider = interfaceC83974a;
    }

    public static IncentivesModule_ProvideIncentivesViewModelImplFactory create(IncentivesModule incentivesModule, InterfaceC83974a<IncentivesViewModelImpl> interfaceC83974a) {
        return new IncentivesModule_ProvideIncentivesViewModelImplFactory(incentivesModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideIncentivesViewModelImpl(IncentivesModule incentivesModule, IncentivesViewModelImpl incentivesViewModelImpl) {
        return (AbstractC4086d1) C86010f.m270122e(incentivesModule.provideIncentivesViewModelImpl(incentivesViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideIncentivesViewModelImpl(this.module, this.implProvider.get());
    }
}
