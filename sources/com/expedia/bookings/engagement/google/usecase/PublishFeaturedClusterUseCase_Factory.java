package com.expedia.bookings.engagement.google.usecase;

import com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler;
import el3.C25046a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PublishFeaturedClusterUseCase_Factory implements InterfaceC86007c<PublishFeaturedClusterUseCase> {
    private final InterfaceC83974a<C25046a> engageTravelClientProvider;
    private final InterfaceC83974a<GoogleEngageErrorHandler> googleEngageErrorHandlerProvider;

    public PublishFeaturedClusterUseCase_Factory(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageErrorHandler> interfaceC83974a2) {
        this.engageTravelClientProvider = interfaceC83974a;
        this.googleEngageErrorHandlerProvider = interfaceC83974a2;
    }

    public static PublishFeaturedClusterUseCase_Factory create(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageErrorHandler> interfaceC83974a2) {
        return new PublishFeaturedClusterUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PublishFeaturedClusterUseCase newInstance(C25046a c25046a, GoogleEngageErrorHandler googleEngageErrorHandler) {
        return new PublishFeaturedClusterUseCase(c25046a, googleEngageErrorHandler);
    }

    @Override // xt3.InterfaceC83974a
    public PublishFeaturedClusterUseCase get() {
        return newInstance(this.engageTravelClientProvider.get(), this.googleEngageErrorHandlerProvider.get());
    }
}
