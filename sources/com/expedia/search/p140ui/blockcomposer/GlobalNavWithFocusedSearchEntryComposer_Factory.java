package com.expedia.search.p140ui.blockcomposer;

import android.app.Activity;
import com.expedia.bookings.androidcommon.globalnav.LoyaltyOneKeyCashConfigFactory;
import com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory;
import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.search.utils.PreSearchFormHelper;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class GlobalNavWithFocusedSearchEntryComposer_Factory implements InterfaceC86007c<GlobalNavWithFocusedSearchEntryComposer> {
    private final InterfaceC83974a<Activity> activityProvider;
    private final InterfaceC83974a<GlobalNavLobProvider> lobsProvider;
    private final InterfaceC83974a<LoyaltyOneKeyCashConfigFactory> loyaltyOneKeyCashConfigFactoryProvider;
    private final InterfaceC83974a<AppGlobalNavItemFactory> navItemFactoryProvider;
    private final InterfaceC83974a<PreSearchFormHelper> preSearchFormHelperProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormParamsManager> searchFormParamsManagerProvider;

    public GlobalNavWithFocusedSearchEntryComposer_Factory(InterfaceC83974a<Activity> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a3, InterfaceC83974a<PreSearchFormHelper> interfaceC83974a4, InterfaceC83974a<LoyaltyOneKeyCashConfigFactory> interfaceC83974a5, InterfaceC83974a<AppGlobalNavItemFactory> interfaceC83974a6, InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a7) {
        this.activityProvider = interfaceC83974a;
        this.searchFormHelperProvider = interfaceC83974a2;
        this.searchFormParamsManagerProvider = interfaceC83974a3;
        this.preSearchFormHelperProvider = interfaceC83974a4;
        this.loyaltyOneKeyCashConfigFactoryProvider = interfaceC83974a5;
        this.navItemFactoryProvider = interfaceC83974a6;
        this.lobsProvider = interfaceC83974a7;
    }

    public static GlobalNavWithFocusedSearchEntryComposer_Factory create(InterfaceC83974a<Activity> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a3, InterfaceC83974a<PreSearchFormHelper> interfaceC83974a4, InterfaceC83974a<LoyaltyOneKeyCashConfigFactory> interfaceC83974a5, InterfaceC83974a<AppGlobalNavItemFactory> interfaceC83974a6, InterfaceC83974a<GlobalNavLobProvider> interfaceC83974a7) {
        return new GlobalNavWithFocusedSearchEntryComposer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static GlobalNavWithFocusedSearchEntryComposer newInstance(Activity activity, SearchFormHelper searchFormHelper, SearchFormParamsManager searchFormParamsManager, PreSearchFormHelper preSearchFormHelper, LoyaltyOneKeyCashConfigFactory loyaltyOneKeyCashConfigFactory, AppGlobalNavItemFactory appGlobalNavItemFactory, GlobalNavLobProvider globalNavLobProvider) {
        return new GlobalNavWithFocusedSearchEntryComposer(activity, searchFormHelper, searchFormParamsManager, preSearchFormHelper, loyaltyOneKeyCashConfigFactory, appGlobalNavItemFactory, globalNavLobProvider);
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavWithFocusedSearchEntryComposer get() {
        return newInstance(this.activityProvider.get(), this.searchFormHelperProvider.get(), this.searchFormParamsManagerProvider.get(), this.preSearchFormHelperProvider.get(), this.loyaltyOneKeyCashConfigFactoryProvider.get(), this.navItemFactoryProvider.get(), this.lobsProvider.get());
    }
}
