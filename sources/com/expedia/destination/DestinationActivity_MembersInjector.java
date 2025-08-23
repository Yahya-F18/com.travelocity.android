package com.expedia.destination;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.destination.viewmodel.DestinationViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class DestinationActivity_MembersInjector implements InterfaceC53110b<DestinationActivity> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<DestinationViewModel> viewModelProvider;

    public DestinationActivity_MembersInjector(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<DestinationViewModel> interfaceC83974a2) {
        this.deepLinkIntentFactoryProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<DestinationActivity> create(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<DestinationViewModel> interfaceC83974a2) {
        return new DestinationActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectDeepLinkIntentFactory(DestinationActivity destinationActivity, DeepLinkIntentFactory deepLinkIntentFactory) {
        destinationActivity.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    public static void injectViewModel(DestinationActivity destinationActivity, DestinationViewModel destinationViewModel) {
        destinationActivity.viewModel = destinationViewModel;
    }

    public void injectMembers(DestinationActivity destinationActivity) {
        injectDeepLinkIntentFactory(destinationActivity, this.deepLinkIntentFactoryProvider.get());
        injectViewModel(destinationActivity, this.viewModelProvider.get());
    }
}
