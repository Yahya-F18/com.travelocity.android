package com.expedia.bookings.loyalty.nondismissiblebanner;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NonDismissibleBannerViewModelImpl_Factory implements InterfaceC86007c<NonDismissibleBannerViewModelImpl> {
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<NonDismissibleBannerRepository> nonDismissibleBannerRepositoryProvider;

    public NonDismissibleBannerViewModelImpl_Factory(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<NonDismissibleBannerRepository> interfaceC83974a2) {
        this.egWebViewLauncherProvider = interfaceC83974a;
        this.nonDismissibleBannerRepositoryProvider = interfaceC83974a2;
    }

    public static NonDismissibleBannerViewModelImpl_Factory create(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<NonDismissibleBannerRepository> interfaceC83974a2) {
        return new NonDismissibleBannerViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static NonDismissibleBannerViewModelImpl newInstance(EGWebViewLauncher eGWebViewLauncher, NonDismissibleBannerRepository nonDismissibleBannerRepository) {
        return new NonDismissibleBannerViewModelImpl(eGWebViewLauncher, nonDismissibleBannerRepository);
    }

    @Override // xt3.InterfaceC83974a
    public NonDismissibleBannerViewModelImpl get() {
        return newInstance(this.egWebViewLauncherProvider.get(), this.nonDismissibleBannerRepositoryProvider.get());
    }
}
