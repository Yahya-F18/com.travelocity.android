package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.FirebaseHttpTraceUrlProvider;
import com.expedia.bookings.interceptors.FirebaseHttpTraceUrlProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideFirebaseTraceUrlProviderFactory implements InterfaceC86007c<FirebaseHttpTraceUrlProvider> {
    private final InterfaceC83974a<FirebaseHttpTraceUrlProviderImpl> implProvider;

    public NetworkModule_ProvideFirebaseTraceUrlProviderFactory(InterfaceC83974a<FirebaseHttpTraceUrlProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideFirebaseTraceUrlProviderFactory create(InterfaceC83974a<FirebaseHttpTraceUrlProviderImpl> interfaceC83974a) {
        return new NetworkModule_ProvideFirebaseTraceUrlProviderFactory(interfaceC83974a);
    }

    public static FirebaseHttpTraceUrlProvider provideFirebaseTraceUrlProvider(FirebaseHttpTraceUrlProviderImpl firebaseHttpTraceUrlProviderImpl) {
        return (FirebaseHttpTraceUrlProvider) C86010f.m270122e(NetworkModule.INSTANCE.provideFirebaseTraceUrlProvider(firebaseHttpTraceUrlProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FirebaseHttpTraceUrlProvider get() {
        return provideFirebaseTraceUrlProvider(this.implProvider.get());
    }
}
