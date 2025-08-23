package com.expedia.bookings.stories.domain;

import com.expedia.bookings.androidcommon.stories.StoriesCarouselTracking;
import com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepo;
import com.expedia.bookings.stories.StoriesRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FetchStoriesCarouselUseCase_Factory implements InterfaceC86007c<FetchStoriesCarouselUseCase> {
    private final InterfaceC83974a<CheckIfStoriesOnUseCase> checkIfStoriesOnUseCaseProvider;
    private final InterfaceC83974a<FetchCarouselUseCase> fetchCarouselUseCaseProvider;
    private final InterfaceC83974a<StoriesRepo> storiesRepoProvider;
    private final InterfaceC83974a<StoriesCarouselTracking> storiesTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TravelStoriesRepo> travelStoriesRepoProvider;

    public FetchStoriesCarouselUseCase_Factory(InterfaceC83974a<StoriesCarouselTracking> interfaceC83974a, InterfaceC83974a<FetchCarouselUseCase> interfaceC83974a2, InterfaceC83974a<CheckIfStoriesOnUseCase> interfaceC83974a3, InterfaceC83974a<StoriesRepo> interfaceC83974a4, InterfaceC83974a<TravelStoriesRepo> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.storiesTrackingProvider = interfaceC83974a;
        this.fetchCarouselUseCaseProvider = interfaceC83974a2;
        this.checkIfStoriesOnUseCaseProvider = interfaceC83974a3;
        this.storiesRepoProvider = interfaceC83974a4;
        this.travelStoriesRepoProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
    }

    public static FetchStoriesCarouselUseCase_Factory create(InterfaceC83974a<StoriesCarouselTracking> interfaceC83974a, InterfaceC83974a<FetchCarouselUseCase> interfaceC83974a2, InterfaceC83974a<CheckIfStoriesOnUseCase> interfaceC83974a3, InterfaceC83974a<StoriesRepo> interfaceC83974a4, InterfaceC83974a<TravelStoriesRepo> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new FetchStoriesCarouselUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static FetchStoriesCarouselUseCase newInstance(StoriesCarouselTracking storiesCarouselTracking, FetchCarouselUseCase fetchCarouselUseCase, CheckIfStoriesOnUseCase checkIfStoriesOnUseCase, StoriesRepo storiesRepo, TravelStoriesRepo travelStoriesRepo, TnLEvaluator tnLEvaluator) {
        return new FetchStoriesCarouselUseCase(storiesCarouselTracking, fetchCarouselUseCase, checkIfStoriesOnUseCase, storiesRepo, travelStoriesRepo, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public FetchStoriesCarouselUseCase get() {
        return newInstance(this.storiesTrackingProvider.get(), this.fetchCarouselUseCaseProvider.get(), this.checkIfStoriesOnUseCaseProvider.get(), this.storiesRepoProvider.get(), this.travelStoriesRepoProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
