package com.expedia.bookings.engagement.activity;

import com.expedia.bookings.engagement.viewmodel.TravelTriviaActivityViewModel;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class TravelTriviaActivity_MembersInjector implements InterfaceC53110b<TravelTriviaActivity> {
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<TravelTriviaActivityViewModel> viewModelProvider;

    public TravelTriviaActivity_MembersInjector(InterfaceC83974a<TravelTriviaActivityViewModel> interfaceC83974a, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a2) {
        this.viewModelProvider = interfaceC83974a;
        this.navUtilsProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<TravelTriviaActivity> create(InterfaceC83974a<TravelTriviaActivityViewModel> interfaceC83974a, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a2) {
        return new TravelTriviaActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectNavUtils(TravelTriviaActivity travelTriviaActivity, INavUtilsWrapper iNavUtilsWrapper) {
        travelTriviaActivity.navUtils = iNavUtilsWrapper;
    }

    public static void injectViewModel(TravelTriviaActivity travelTriviaActivity, TravelTriviaActivityViewModel travelTriviaActivityViewModel) {
        travelTriviaActivity.viewModel = travelTriviaActivityViewModel;
    }

    public void injectMembers(TravelTriviaActivity travelTriviaActivity) {
        injectViewModel(travelTriviaActivity, this.viewModelProvider.get());
        injectNavUtils(travelTriviaActivity, this.navUtilsProvider.get());
    }
}
