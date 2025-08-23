package com.expedia.bookings.stories;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.tracking.TravelStoryTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class TravelStoryFullScreenActivity_MembersInjector implements InterfaceC53110b<TravelStoryFullScreenActivity> {
    private final InterfaceC83974a<TravelStoryTracking> trackingProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TravelStoryFullScreenActivity_MembersInjector(InterfaceC83974a<TravelStoryTracking> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2) {
        this.trackingProvider = interfaceC83974a;
        this.viewModelFactoryProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<TravelStoryFullScreenActivity> create(InterfaceC83974a<TravelStoryTracking> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2) {
        return new TravelStoryFullScreenActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectTracking(TravelStoryFullScreenActivity travelStoryFullScreenActivity, TravelStoryTracking travelStoryTracking) {
        travelStoryFullScreenActivity.tracking = travelStoryTracking;
    }

    public static void injectViewModelFactory(TravelStoryFullScreenActivity travelStoryFullScreenActivity, C4095g1.c cVar) {
        travelStoryFullScreenActivity.viewModelFactory = cVar;
    }

    public void injectMembers(TravelStoryFullScreenActivity travelStoryFullScreenActivity) {
        injectTracking(travelStoryFullScreenActivity, this.trackingProvider.get());
        injectViewModelFactory(travelStoryFullScreenActivity, this.viewModelFactoryProvider.get());
    }
}
