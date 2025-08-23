package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tracking.AccountLoyaltySectionNewTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchModule_ProvideAccountLoyaltySectionNewTrackingFactory implements InterfaceC86007c<AccountLoyaltySectionNewTracking> {
    private final LaunchModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LaunchModule_ProvideAccountLoyaltySectionNewTrackingFactory(LaunchModule launchModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        this.module = launchModule;
        this.stringSourceProvider = interfaceC83974a;
    }

    public static LaunchModule_ProvideAccountLoyaltySectionNewTrackingFactory create(LaunchModule launchModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        return new LaunchModule_ProvideAccountLoyaltySectionNewTrackingFactory(launchModule, interfaceC83974a);
    }

    public static AccountLoyaltySectionNewTracking provideAccountLoyaltySectionNewTracking(LaunchModule launchModule, StringSource stringSource) {
        return (AccountLoyaltySectionNewTracking) C86010f.m270122e(launchModule.provideAccountLoyaltySectionNewTracking(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public AccountLoyaltySectionNewTracking get() {
        return provideAccountLoyaltySectionNewTracking(this.module, this.stringSourceProvider.get());
    }
}
