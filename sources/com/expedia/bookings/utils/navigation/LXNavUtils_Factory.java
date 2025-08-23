package com.expedia.bookings.utils.navigation;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.search.utils.SearchFormHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXNavUtils_Factory implements InterfaceC86007c<LXNavUtils> {
    private final InterfaceC83974a<ItinLauncher> itinLauncherProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;

    public LXNavUtils_Factory(InterfaceC83974a<ItinLauncher> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3) {
        this.itinLauncherProvider = interfaceC83974a;
        this.signInLauncherProvider = interfaceC83974a2;
        this.searchFormHelperProvider = interfaceC83974a3;
    }

    public static LXNavUtils_Factory create(InterfaceC83974a<ItinLauncher> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3) {
        return new LXNavUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LXNavUtils newInstance(ItinLauncher itinLauncher, SignInLauncher signInLauncher, SearchFormHelper searchFormHelper) {
        return new LXNavUtils(itinLauncher, signInLauncher, searchFormHelper);
    }

    @Override // xt3.InterfaceC83974a
    public LXNavUtils get() {
        return newInstance(this.itinLauncherProvider.get(), this.signInLauncherProvider.get(), this.searchFormHelperProvider.get());
    }
}
