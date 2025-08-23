package com.expedia.bookings.engagement.google.usecase;

import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.google.GoogleEngageSourceAttacher;
import com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler;
import com.expedia.bookings.server.EndpointProviderInterface;
import el3.C25046a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PublishArticleEntitiesUseCase_Factory implements InterfaceC86007c<PublishArticleEntitiesUseCase> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<C25046a> engageTravelClientProvider;
    private final InterfaceC83974a<GoogleEngageErrorHandler> googleEngageErrorHandlerProvider;
    private final InterfaceC83974a<GoogleEngageSourceAttacher> googleEngageSourceAttacherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public PublishArticleEntitiesUseCase_Factory(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageErrorHandler> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<GoogleEngageSourceAttacher> interfaceC83974a5, InterfaceC83974a<UriProvider> interfaceC83974a6) {
        this.engageTravelClientProvider = interfaceC83974a;
        this.googleEngageErrorHandlerProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
        this.googleEngageSourceAttacherProvider = interfaceC83974a5;
        this.uriProvider = interfaceC83974a6;
    }

    public static PublishArticleEntitiesUseCase_Factory create(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageErrorHandler> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<GoogleEngageSourceAttacher> interfaceC83974a5, InterfaceC83974a<UriProvider> interfaceC83974a6) {
        return new PublishArticleEntitiesUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static PublishArticleEntitiesUseCase newInstance(C25046a c25046a, GoogleEngageErrorHandler googleEngageErrorHandler, StringSource stringSource, EndpointProviderInterface endpointProviderInterface, GoogleEngageSourceAttacher googleEngageSourceAttacher, UriProvider uriProvider) {
        return new PublishArticleEntitiesUseCase(c25046a, googleEngageErrorHandler, stringSource, endpointProviderInterface, googleEngageSourceAttacher, uriProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PublishArticleEntitiesUseCase get() {
        return newInstance(this.engageTravelClientProvider.get(), this.googleEngageErrorHandlerProvider.get(), this.stringSourceProvider.get(), this.endpointProvider.get(), this.googleEngageSourceAttacherProvider.get(), this.uriProvider.get());
    }
}
