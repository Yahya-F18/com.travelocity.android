package com.expedia.bookings.stories;

import com.expedia.bookings.androidcommon.travelStories.TravelStoriesRepo;
import com.expedia.bookings.utils.EGNetworkStatusSubject;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TravelStoryFullScreenActivityViewModel_Factory implements InterfaceC86007c<TravelStoryFullScreenActivityViewModel> {
    private final InterfaceC83974a<DeepLinkActionHandler> deeplinkHandlerProvider;
    private final InterfaceC83974a<EGNetworkStatusSubject> egNetworkStatusSubjectProvider;
    private final InterfaceC83974a<TravelStoriesRepo> travelStoriesRepoProvider;
    private final InterfaceC83974a<String> videoIdProvider;

    public TravelStoryFullScreenActivityViewModel_Factory(InterfaceC83974a<TravelStoriesRepo> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<EGNetworkStatusSubject> interfaceC83974a3, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a4) {
        this.travelStoriesRepoProvider = interfaceC83974a;
        this.videoIdProvider = interfaceC83974a2;
        this.egNetworkStatusSubjectProvider = interfaceC83974a3;
        this.deeplinkHandlerProvider = interfaceC83974a4;
    }

    public static TravelStoryFullScreenActivityViewModel_Factory create(InterfaceC83974a<TravelStoriesRepo> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<EGNetworkStatusSubject> interfaceC83974a3, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a4) {
        return new TravelStoryFullScreenActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TravelStoryFullScreenActivityViewModel newInstance(TravelStoriesRepo travelStoriesRepo, String str, EGNetworkStatusSubject eGNetworkStatusSubject, DeepLinkActionHandler deepLinkActionHandler) {
        return new TravelStoryFullScreenActivityViewModel(travelStoriesRepo, str, eGNetworkStatusSubject, deepLinkActionHandler);
    }

    @Override // xt3.InterfaceC83974a
    public TravelStoryFullScreenActivityViewModel get() {
        return newInstance(this.travelStoriesRepoProvider.get(), this.videoIdProvider.get(), this.egNetworkStatusSubjectProvider.get(), this.deeplinkHandlerProvider.get());
    }
}
