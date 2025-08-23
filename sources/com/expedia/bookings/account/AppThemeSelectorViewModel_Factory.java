package com.expedia.bookings.account;

import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tracking.ThemeTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppThemeSelectorViewModel_Factory implements InterfaceC86007c<AppThemeSelectorViewModel> {
    private final InterfaceC83974a<StorageSource> storageSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ThemeTracking> themeTrackingProvider;

    public AppThemeSelectorViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<StorageSource> interfaceC83974a2, InterfaceC83974a<ThemeTracking> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.storageSourceProvider = interfaceC83974a2;
        this.themeTrackingProvider = interfaceC83974a3;
    }

    public static AppThemeSelectorViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<StorageSource> interfaceC83974a2, InterfaceC83974a<ThemeTracking> interfaceC83974a3) {
        return new AppThemeSelectorViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AppThemeSelectorViewModel newInstance(StringSource stringSource, StorageSource storageSource, ThemeTracking themeTracking) {
        return new AppThemeSelectorViewModel(stringSource, storageSource, themeTracking);
    }

    @Override // xt3.InterfaceC83974a
    public AppThemeSelectorViewModel get() {
        return newInstance(this.stringSourceProvider.get(), this.storageSourceProvider.get(), this.themeTrackingProvider.get());
    }
}
