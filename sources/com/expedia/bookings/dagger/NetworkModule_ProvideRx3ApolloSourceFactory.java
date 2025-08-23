package com.expedia.bookings.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideRx3ApolloSourceFactory implements InterfaceC86007c<Rx3ApolloSource> {

    public static final class InstanceHolder {
        private static final NetworkModule_ProvideRx3ApolloSourceFactory INSTANCE = new NetworkModule_ProvideRx3ApolloSourceFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkModule_ProvideRx3ApolloSourceFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Rx3ApolloSource provideRx3ApolloSource() {
        return (Rx3ApolloSource) C86010f.m270122e(NetworkModule.INSTANCE.provideRx3ApolloSource());
    }

    @Override // xt3.InterfaceC83974a
    public Rx3ApolloSource get() {
        return provideRx3ApolloSource();
    }
}
