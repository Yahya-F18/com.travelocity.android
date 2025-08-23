package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RAFModule_ProvideShortJourneyViewModelImplFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<ShortJourneyViewModelImpl> implProvider;
    private final RAFModule module;

    public RAFModule_ProvideShortJourneyViewModelImplFactory(RAFModule rAFModule, InterfaceC83974a<ShortJourneyViewModelImpl> interfaceC83974a) {
        this.module = rAFModule;
        this.implProvider = interfaceC83974a;
    }

    public static RAFModule_ProvideShortJourneyViewModelImplFactory create(RAFModule rAFModule, InterfaceC83974a<ShortJourneyViewModelImpl> interfaceC83974a) {
        return new RAFModule_ProvideShortJourneyViewModelImplFactory(rAFModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideShortJourneyViewModelImpl(RAFModule rAFModule, ShortJourneyViewModelImpl shortJourneyViewModelImpl) {
        return (AbstractC4086d1) C86010f.m270122e(rAFModule.provideShortJourneyViewModelImpl(shortJourneyViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideShortJourneyViewModelImpl(this.module, this.implProvider.get());
    }
}
