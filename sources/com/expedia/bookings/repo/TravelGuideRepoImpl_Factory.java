package com.expedia.bookings.repo;

import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.services.tripplanning.TravelGuideService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TravelGuideRepoImpl_Factory implements InterfaceC86007c<TravelGuideRepoImpl> {
    private final InterfaceC83974a<IContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<RateLimiter<String>> rateLimiterProvider;
    private final InterfaceC83974a<TravelGuideService> travelGuideServiceProvider;

    public TravelGuideRepoImpl_Factory(InterfaceC83974a<TravelGuideService> interfaceC83974a, InterfaceC83974a<RateLimiter<String>> interfaceC83974a2, InterfaceC83974a<IContextInputProvider> interfaceC83974a3) {
        this.travelGuideServiceProvider = interfaceC83974a;
        this.rateLimiterProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static TravelGuideRepoImpl_Factory create(InterfaceC83974a<TravelGuideService> interfaceC83974a, InterfaceC83974a<RateLimiter<String>> interfaceC83974a2, InterfaceC83974a<IContextInputProvider> interfaceC83974a3) {
        return new TravelGuideRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TravelGuideRepoImpl newInstance(TravelGuideService travelGuideService, RateLimiter<String> rateLimiter, IContextInputProvider iContextInputProvider) {
        return new TravelGuideRepoImpl(travelGuideService, rateLimiter, iContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TravelGuideRepoImpl get() {
        return newInstance(this.travelGuideServiceProvider.get(), this.rateLimiterProvider.get(), this.contextInputProvider.get());
    }
}
