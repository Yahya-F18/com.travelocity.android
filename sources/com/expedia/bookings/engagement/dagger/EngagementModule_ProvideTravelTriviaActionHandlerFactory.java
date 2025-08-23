package com.expedia.bookings.engagement.dagger;

import com.expedia.bookings.engagement.home.TravelTriviaActionHandler;
import com.expedia.bookings.engagement.home.TravelTriviaActionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EngagementModule_ProvideTravelTriviaActionHandlerFactory implements InterfaceC86007c<TravelTriviaActionHandler> {
    private final InterfaceC83974a<TravelTriviaActionHandlerImpl> implProvider;
    private final EngagementModule module;

    public EngagementModule_ProvideTravelTriviaActionHandlerFactory(EngagementModule engagementModule, InterfaceC83974a<TravelTriviaActionHandlerImpl> interfaceC83974a) {
        this.module = engagementModule;
        this.implProvider = interfaceC83974a;
    }

    public static EngagementModule_ProvideTravelTriviaActionHandlerFactory create(EngagementModule engagementModule, InterfaceC83974a<TravelTriviaActionHandlerImpl> interfaceC83974a) {
        return new EngagementModule_ProvideTravelTriviaActionHandlerFactory(engagementModule, interfaceC83974a);
    }

    public static TravelTriviaActionHandler provideTravelTriviaActionHandler(EngagementModule engagementModule, TravelTriviaActionHandlerImpl travelTriviaActionHandlerImpl) {
        return (TravelTriviaActionHandler) C86010f.m270122e(engagementModule.provideTravelTriviaActionHandler(travelTriviaActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TravelTriviaActionHandler get() {
        return provideTravelTriviaActionHandler(this.module, this.implProvider.get());
    }
}
