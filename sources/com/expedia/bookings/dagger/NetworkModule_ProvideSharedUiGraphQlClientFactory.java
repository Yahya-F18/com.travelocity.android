package com.expedia.bookings.dagger;

import uz2.C76868i;
import uz2.InterfaceC76867h;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideSharedUiGraphQlClientFactory implements InterfaceC86007c<InterfaceC76867h> {
    private final InterfaceC83974a<C76868i> implProvider;

    public NetworkModule_ProvideSharedUiGraphQlClientFactory(InterfaceC83974a<C76868i> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideSharedUiGraphQlClientFactory create(InterfaceC83974a<C76868i> interfaceC83974a) {
        return new NetworkModule_ProvideSharedUiGraphQlClientFactory(interfaceC83974a);
    }

    public static InterfaceC76867h provideSharedUiGraphQlClient(C76868i c76868i) {
        return (InterfaceC76867h) C86010f.m270122e(NetworkModule.INSTANCE.provideSharedUiGraphQlClient(c76868i));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC76867h get() {
        return provideSharedUiGraphQlClient(this.implProvider.get());
    }
}
