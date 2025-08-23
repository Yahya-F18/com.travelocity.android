package com.expedia.bookings.stories.domain;

import com.expedia.bookings.stories.StoriesRepo;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FetchCarouselUseCase_Factory implements InterfaceC86007c<FetchCarouselUseCase> {
    private final InterfaceC83974a<StoriesRepo> repoProvider;

    public FetchCarouselUseCase_Factory(InterfaceC83974a<StoriesRepo> interfaceC83974a) {
        this.repoProvider = interfaceC83974a;
    }

    public static FetchCarouselUseCase_Factory create(InterfaceC83974a<StoriesRepo> interfaceC83974a) {
        return new FetchCarouselUseCase_Factory(interfaceC83974a);
    }

    public static FetchCarouselUseCase newInstance(StoriesRepo storiesRepo) {
        return new FetchCarouselUseCase(storiesRepo);
    }

    @Override // xt3.InterfaceC83974a
    public FetchCarouselUseCase get() {
        return newInstance(this.repoProvider.get());
    }
}
