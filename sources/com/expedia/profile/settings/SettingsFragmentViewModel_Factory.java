package com.expedia.profile.settings;

import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate;
import com.expedia.util.SystemTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SettingsFragmentViewModel_Factory implements InterfaceC86007c<SettingsFragmentViewModel> {
    private final InterfaceC83974a<SettingsBaseActionHandlerImpl> actionHandlerProvider;
    private final InterfaceC83974a<LanguageSelectDialogViewModelDelegate> languageSelectDialogViewModelDelegateProvider;
    private final InterfaceC83974a<PreferencesHelperImpl> preferencesHelperProvider;
    private final InterfaceC83974a<SystemTimeSource> systemTimeSourceProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public SettingsFragmentViewModel_Factory(InterfaceC83974a<SettingsBaseActionHandlerImpl> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<SystemTimeSource> interfaceC83974a3, InterfaceC83974a<PreferencesHelperImpl> interfaceC83974a4, InterfaceC83974a<LanguageSelectDialogViewModelDelegate> interfaceC83974a5) {
        this.actionHandlerProvider = interfaceC83974a;
        this.userLoginStateChangeListenerProvider = interfaceC83974a2;
        this.systemTimeSourceProvider = interfaceC83974a3;
        this.preferencesHelperProvider = interfaceC83974a4;
        this.languageSelectDialogViewModelDelegateProvider = interfaceC83974a5;
    }

    public static SettingsFragmentViewModel_Factory create(InterfaceC83974a<SettingsBaseActionHandlerImpl> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<SystemTimeSource> interfaceC83974a3, InterfaceC83974a<PreferencesHelperImpl> interfaceC83974a4, InterfaceC83974a<LanguageSelectDialogViewModelDelegate> interfaceC83974a5) {
        return new SettingsFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static SettingsFragmentViewModel newInstance(SettingsBaseActionHandlerImpl settingsBaseActionHandlerImpl, UserLoginStateChangeListener userLoginStateChangeListener, SystemTimeSource systemTimeSource, PreferencesHelperImpl preferencesHelperImpl, LanguageSelectDialogViewModelDelegate languageSelectDialogViewModelDelegate) {
        return new SettingsFragmentViewModel(settingsBaseActionHandlerImpl, userLoginStateChangeListener, systemTimeSource, preferencesHelperImpl, languageSelectDialogViewModelDelegate);
    }

    @Override // xt3.InterfaceC83974a
    public SettingsFragmentViewModel get() {
        return newInstance(this.actionHandlerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.systemTimeSourceProvider.get(), this.preferencesHelperProvider.get(), this.languageSelectDialogViewModelDelegateProvider.get());
    }
}
