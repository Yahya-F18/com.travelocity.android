package com.expedia.bookings.launch.profilecompleteness;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProfileCompletenessDialogViewModelImpl_Factory implements InterfaceC86007c<ProfileCompletenessDialogViewModelImpl> {
    private final InterfaceC83974a<NetworkConnectivity> networkConnectivityProvider;
    private final InterfaceC83974a<ProfileCompletenessFlags> profileCompletenessFlagsProvider;
    private final InterfaceC83974a<ProfileCompletenessRepository> profileCompletenessRepositoryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ProfileCompletenessClickstreamTrackingProvider> trackingProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public ProfileCompletenessDialogViewModelImpl_Factory(InterfaceC83974a<ProfileCompletenessRepository> interfaceC83974a, InterfaceC83974a<NetworkConnectivity> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<ProfileCompletenessFlags> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<ProfileCompletenessClickstreamTrackingProvider> interfaceC83974a6) {
        this.profileCompletenessRepositoryProvider = interfaceC83974a;
        this.networkConnectivityProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
        this.profileCompletenessFlagsProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
        this.trackingProvider = interfaceC83974a6;
    }

    public static ProfileCompletenessDialogViewModelImpl_Factory create(InterfaceC83974a<ProfileCompletenessRepository> interfaceC83974a, InterfaceC83974a<NetworkConnectivity> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<ProfileCompletenessFlags> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<ProfileCompletenessClickstreamTrackingProvider> interfaceC83974a6) {
        return new ProfileCompletenessDialogViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ProfileCompletenessDialogViewModelImpl newInstance(ProfileCompletenessRepository profileCompletenessRepository, NetworkConnectivity networkConnectivity, IUserStateManager iUserStateManager, ProfileCompletenessFlags profileCompletenessFlags, TnLEvaluator tnLEvaluator, ProfileCompletenessClickstreamTrackingProvider profileCompletenessClickstreamTrackingProvider) {
        return new ProfileCompletenessDialogViewModelImpl(profileCompletenessRepository, networkConnectivity, iUserStateManager, profileCompletenessFlags, tnLEvaluator, profileCompletenessClickstreamTrackingProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileCompletenessDialogViewModelImpl get() {
        return newInstance(this.profileCompletenessRepositoryProvider.get(), this.networkConnectivityProvider.get(), this.userStateManagerProvider.get(), this.profileCompletenessFlagsProvider.get(), this.tnLEvaluatorProvider.get(), this.trackingProvider.get());
    }
}
