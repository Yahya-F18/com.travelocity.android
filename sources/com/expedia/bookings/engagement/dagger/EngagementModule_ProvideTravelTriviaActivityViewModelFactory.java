package com.expedia.bookings.engagement.dagger;

import com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModel;
import com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EngagementModule_ProvideTravelTriviaActivityViewModelFactory implements InterfaceC86007c<TravelTriviaActivityViewModel> {
    private final InterfaceC83974a<TravelTriviaActivityViewModelImpl> implProvider;
    private final EngagementModule module;

    public EngagementModule_ProvideTravelTriviaActivityViewModelFactory(EngagementModule engagementModule, InterfaceC83974a<TravelTriviaActivityViewModelImpl> interfaceC83974a) {
        this.module = engagementModule;
        this.implProvider = interfaceC83974a;
    }

    public static EngagementModule_ProvideTravelTriviaActivityViewModelFactory create(EngagementModule engagementModule, InterfaceC83974a<TravelTriviaActivityViewModelImpl> interfaceC83974a) {
        return new EngagementModule_ProvideTravelTriviaActivityViewModelFactory(engagementModule, interfaceC83974a);
    }

    public static TravelTriviaActivityViewModel provideTravelTriviaActivityViewModel(EngagementModule engagementModule, TravelTriviaActivityViewModelImpl travelTriviaActivityViewModelImpl) {
        return (TravelTriviaActivityViewModel) C86010f.m270122e(engagementModule.provideTravelTriviaActivityViewModel(travelTriviaActivityViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TravelTriviaActivityViewModel get() {
        return provideTravelTriviaActivityViewModel(this.module, this.implProvider.get());
    }
}
