package com.expedia.bookings.dagger;

import com.expedia.bookings.services.graphql.GraphQlResponseLogger;
import com.expedia.bookings.services.graphql.GraphQlResponseLoggerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvidesGraphQlResponseLoggerFactory implements InterfaceC86007c<GraphQlResponseLogger> {
    private final InterfaceC83974a<GraphQlResponseLoggerImpl> implProvider;

    public NetworkModule_ProvidesGraphQlResponseLoggerFactory(InterfaceC83974a<GraphQlResponseLoggerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvidesGraphQlResponseLoggerFactory create(InterfaceC83974a<GraphQlResponseLoggerImpl> interfaceC83974a) {
        return new NetworkModule_ProvidesGraphQlResponseLoggerFactory(interfaceC83974a);
    }

    public static GraphQlResponseLogger providesGraphQlResponseLogger(GraphQlResponseLoggerImpl graphQlResponseLoggerImpl) {
        return (GraphQlResponseLogger) C86010f.m270122e(NetworkModule.INSTANCE.providesGraphQlResponseLogger(graphQlResponseLoggerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GraphQlResponseLogger get() {
        return providesGraphQlResponseLogger(this.implProvider.get());
    }
}
