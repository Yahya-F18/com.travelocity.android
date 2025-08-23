package com.expedia.profile.flightpreferences;

import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.utils.BundleProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AirportTypeaheadFragmentLauncher_Factory implements InterfaceC86007c<AirportTypeaheadFragmentLauncher> {
    private final InterfaceC83974a<BundleProvider> bundleProvider;
    private final InterfaceC83974a<FragmentManager> fragmentManagerProvider;

    public AirportTypeaheadFragmentLauncher_Factory(InterfaceC83974a<FragmentManager> interfaceC83974a, InterfaceC83974a<BundleProvider> interfaceC83974a2) {
        this.fragmentManagerProvider = interfaceC83974a;
        this.bundleProvider = interfaceC83974a2;
    }

    public static AirportTypeaheadFragmentLauncher_Factory create(InterfaceC83974a<FragmentManager> interfaceC83974a, InterfaceC83974a<BundleProvider> interfaceC83974a2) {
        return new AirportTypeaheadFragmentLauncher_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AirportTypeaheadFragmentLauncher newInstance(FragmentManager fragmentManager, BundleProvider bundleProvider) {
        return new AirportTypeaheadFragmentLauncher(fragmentManager, bundleProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AirportTypeaheadFragmentLauncher get() {
        return newInstance(this.fragmentManagerProvider.get(), this.bundleProvider.get());
    }
}
