package com.expedia.bookings.stories;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StoreSwipeUseCase_Factory implements InterfaceC86007c<StoreSwipeUseCase> {
    private final InterfaceC83974a<StoriesRepo> repoProvider;

    public StoreSwipeUseCase_Factory(InterfaceC83974a<StoriesRepo> interfaceC83974a) {
        this.repoProvider = interfaceC83974a;
    }

    public static StoreSwipeUseCase_Factory create(InterfaceC83974a<StoriesRepo> interfaceC83974a) {
        return new StoreSwipeUseCase_Factory(interfaceC83974a);
    }

    public static StoreSwipeUseCase newInstance(StoriesRepo storiesRepo) {
        return new StoreSwipeUseCase(storiesRepo);
    }

    @Override // xt3.InterfaceC83974a
    public StoreSwipeUseCase get() {
        return newInstance(this.repoProvider.get());
    }
}
