package com.expedia.profile.settings;

import androidx.view.C4095g1;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.SharedUIWrapper;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.fragment.SharedUIFragment_MembersInjector;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class SettingsFragment_MembersInjector implements InterfaceC53110b<SettingsFragment> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<CountrySelectDialogBuilder> countrySelectDialogBuilderProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public SettingsFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<C4095g1.c> interfaceC83974a4, InterfaceC83974a<CountrySelectDialogBuilder> interfaceC83974a5) {
        this.uiWrapperProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.upContextProvider = interfaceC83974a3;
        this.viewModelProvider = interfaceC83974a4;
        this.countrySelectDialogBuilderProvider = interfaceC83974a5;
    }

    public static InterfaceC53110b<SettingsFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<C4095g1.c> interfaceC83974a4, InterfaceC83974a<CountrySelectDialogBuilder> interfaceC83974a5) {
        return new SettingsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static void injectContextInputProvider(SettingsFragment settingsFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        settingsFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectCountrySelectDialogBuilder(SettingsFragment settingsFragment, CountrySelectDialogBuilder countrySelectDialogBuilder) {
        settingsFragment.countrySelectDialogBuilder = countrySelectDialogBuilder;
    }

    public static void injectUpContextProvider(SettingsFragment settingsFragment, UniversalProfileContextProvider universalProfileContextProvider) {
        settingsFragment.upContextProvider = universalProfileContextProvider;
    }

    public static void injectViewModelProvider(SettingsFragment settingsFragment, C4095g1.c cVar) {
        settingsFragment.viewModelProvider = cVar;
    }

    public void injectMembers(SettingsFragment settingsFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(settingsFragment, this.uiWrapperProvider.get());
        injectContextInputProvider(settingsFragment, this.contextInputProvider.get());
        injectUpContextProvider(settingsFragment, this.upContextProvider.get());
        injectViewModelProvider(settingsFragment, this.viewModelProvider.get());
        injectCountrySelectDialogBuilder(settingsFragment, this.countrySelectDialogBuilderProvider.get());
    }
}
