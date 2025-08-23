package com.expedia.bookings.stories;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StoriesServiceImpl_Factory implements InterfaceC86007c<StoriesServiceImpl> {
    private final InterfaceC83974a<StoriesApi> apiProvider;

    public StoriesServiceImpl_Factory(InterfaceC83974a<StoriesApi> interfaceC83974a) {
        this.apiProvider = interfaceC83974a;
    }

    public static StoriesServiceImpl_Factory create(InterfaceC83974a<StoriesApi> interfaceC83974a) {
        return new StoriesServiceImpl_Factory(interfaceC83974a);
    }

    public static StoriesServiceImpl newInstance(StoriesApi storiesApi) {
        return new StoriesServiceImpl(storiesApi);
    }

    @Override // xt3.InterfaceC83974a
    public StoriesServiceImpl get() {
        return newInstance(this.apiProvider.get());
    }
}
