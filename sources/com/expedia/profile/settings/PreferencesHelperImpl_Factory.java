package com.expedia.profile.settings;

import android.app.UiModeManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PreferencesHelperImpl_Factory implements InterfaceC86007c<PreferencesHelperImpl> {
    private final InterfaceC83974a<CurrencyCodeProvider> currencyCodeProvider;
    private final InterfaceC83974a<Function1<Integer, Unit>> delegateCallBackProvider;
    private final InterfaceC83974a<LocaleHelper> localeHelperProvider;
    private final InterfaceC83974a<PointOfSaleSource> posProvider;
    private final InterfaceC83974a<Integer> sdkVersionProvider;
    private final InterfaceC83974a<StorageSource> storageSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<UiModeManager> uiModeManagerProvider;

    public PreferencesHelperImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a4, InterfaceC83974a<LocaleHelper> interfaceC83974a5, InterfaceC83974a<StorageSource> interfaceC83974a6, InterfaceC83974a<UiModeManager> interfaceC83974a7, InterfaceC83974a<Function1<Integer, Unit>> interfaceC83974a8) {
        this.stringSourceProvider = interfaceC83974a;
        this.posProvider = interfaceC83974a2;
        this.sdkVersionProvider = interfaceC83974a3;
        this.currencyCodeProvider = interfaceC83974a4;
        this.localeHelperProvider = interfaceC83974a5;
        this.storageSourceProvider = interfaceC83974a6;
        this.uiModeManagerProvider = interfaceC83974a7;
        this.delegateCallBackProvider = interfaceC83974a8;
    }

    public static PreferencesHelperImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a4, InterfaceC83974a<LocaleHelper> interfaceC83974a5, InterfaceC83974a<StorageSource> interfaceC83974a6, InterfaceC83974a<UiModeManager> interfaceC83974a7, InterfaceC83974a<Function1<Integer, Unit>> interfaceC83974a8) {
        return new PreferencesHelperImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static PreferencesHelperImpl newInstance(StringSource stringSource, PointOfSaleSource pointOfSaleSource, int i14, CurrencyCodeProvider currencyCodeProvider, LocaleHelper localeHelper, StorageSource storageSource, UiModeManager uiModeManager, Function1<Integer, Unit> function1) {
        return new PreferencesHelperImpl(stringSource, pointOfSaleSource, i14, currencyCodeProvider, localeHelper, storageSource, uiModeManager, function1);
    }

    @Override // xt3.InterfaceC83974a
    public PreferencesHelperImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.posProvider.get(), this.sdkVersionProvider.get().intValue(), this.currencyCodeProvider.get(), this.localeHelperProvider.get(), this.storageSourceProvider.get(), this.uiModeManagerProvider.get(), this.delegateCallBackProvider.get());
    }
}
