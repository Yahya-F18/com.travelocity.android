package com.expedia.profile.settings.language;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.AppLifecycleMutator;
import com.expedia.bookings.androidcommon.utils.AppLocalesProvider;
import com.expedia.bookings.androidcommon.utils.SettingUtilsWrapper;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LanguageSelectDialogViewModelDelegate_Factory implements InterfaceC86007c<LanguageSelectDialogViewModelDelegate> {
    private final InterfaceC83974a<AppLifecycleMutator> appLifecycleMutatorProvider;
    private final InterfaceC83974a<AppLocalesProvider> appLocalesProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<SettingUtilsWrapper> settingUtilsProvider;
    private final InterfaceC83974a<StringProvider> stringProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public LanguageSelectDialogViewModelDelegate_Factory(InterfaceC83974a<AppLocalesProvider> interfaceC83974a, InterfaceC83974a<SettingUtilsWrapper> interfaceC83974a2, InterfaceC83974a<StringProvider> interfaceC83974a3, InterfaceC83974a<PointOfSaleSource> interfaceC83974a4, InterfaceC83974a<AppLifecycleMutator> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.appLocalesProvider = interfaceC83974a;
        this.settingUtilsProvider = interfaceC83974a2;
        this.stringProvider = interfaceC83974a3;
        this.pointOfSaleSourceProvider = interfaceC83974a4;
        this.appLifecycleMutatorProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
    }

    public static LanguageSelectDialogViewModelDelegate_Factory create(InterfaceC83974a<AppLocalesProvider> interfaceC83974a, InterfaceC83974a<SettingUtilsWrapper> interfaceC83974a2, InterfaceC83974a<StringProvider> interfaceC83974a3, InterfaceC83974a<PointOfSaleSource> interfaceC83974a4, InterfaceC83974a<AppLifecycleMutator> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new LanguageSelectDialogViewModelDelegate_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static LanguageSelectDialogViewModelDelegate newInstance(AppLocalesProvider appLocalesProvider, SettingUtilsWrapper settingUtilsWrapper, StringProvider stringProvider, PointOfSaleSource pointOfSaleSource, AppLifecycleMutator appLifecycleMutator, TnLEvaluator tnLEvaluator) {
        return new LanguageSelectDialogViewModelDelegate(appLocalesProvider, settingUtilsWrapper, stringProvider, pointOfSaleSource, appLifecycleMutator, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public LanguageSelectDialogViewModelDelegate get() {
        return newInstance(this.appLocalesProvider.get(), this.settingUtilsProvider.get(), this.stringProvider.get(), this.pointOfSaleSourceProvider.get(), this.appLifecycleMutatorProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
