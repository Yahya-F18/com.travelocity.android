package com.expedia.bookings.androidcommon.stories;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.stories.StoriesService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class StoriesRepoImpl_Factory implements InterfaceC86007c<StoriesRepoImpl> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;
    private final InterfaceC83974a<StoriesService> serviceProvider;
    private final InterfaceC83974a<Boolean> swipeShownProvider;

    public StoriesRepoImpl_Factory(InterfaceC83974a<StoriesService> interfaceC83974a, InterfaceC83974a<Boolean> interfaceC83974a2, InterfaceC83974a<PersistenceProvider> interfaceC83974a3) {
        this.serviceProvider = interfaceC83974a;
        this.swipeShownProvider = interfaceC83974a2;
        this.persistenceProvider = interfaceC83974a3;
    }

    public static StoriesRepoImpl_Factory create(InterfaceC83974a<StoriesService> interfaceC83974a, InterfaceC83974a<Boolean> interfaceC83974a2, InterfaceC83974a<PersistenceProvider> interfaceC83974a3) {
        return new StoriesRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static StoriesRepoImpl newInstance(StoriesService storiesService, boolean z14, PersistenceProvider persistenceProvider) {
        return new StoriesRepoImpl(storiesService, z14, persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public StoriesRepoImpl get() {
        return newInstance(this.serviceProvider.get(), this.swipeShownProvider.get().booleanValue(), this.persistenceProvider.get());
    }
}
