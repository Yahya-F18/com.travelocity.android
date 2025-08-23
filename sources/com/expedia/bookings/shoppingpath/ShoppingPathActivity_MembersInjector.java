package com.expedia.bookings.shoppingpath;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.packages.deeplink.PackageDeepLinkIntentBuilder;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class ShoppingPathActivity_MembersInjector implements InterfaceC53110b<ShoppingPathActivity> {
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> p0Provider;
    private final InterfaceC83974a<PackageDeepLinkIntentBuilder> packageDeepLinkIntentBuilderProvider;
    private final InterfaceC83974a<PackageNavUtils> packageNavUtilsProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormLogHelper> searchFormLogHelperProvider;
    private final InterfaceC83974a<SearchFormParamsManager> searchFormParamsManagerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public ShoppingPathActivity_MembersInjector(InterfaceC83974a<HotelLauncher> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a4, InterfaceC83974a<PackageNavUtils> interfaceC83974a5, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a6, InterfaceC83974a<PackageDeepLinkIntentBuilder> interfaceC83974a7, InterfaceC83974a<C4095g1.c> interfaceC83974a8, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a9) {
        this.hotelLauncherProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.searchFormHelperProvider = interfaceC83974a3;
        this.searchFormLogHelperProvider = interfaceC83974a4;
        this.packageNavUtilsProvider = interfaceC83974a5;
        this.searchFormParamsManagerProvider = interfaceC83974a6;
        this.packageDeepLinkIntentBuilderProvider = interfaceC83974a7;
        this.viewModelProvider = interfaceC83974a8;
        this.p0Provider = interfaceC83974a9;
    }

    public static InterfaceC53110b<ShoppingPathActivity> create(InterfaceC83974a<HotelLauncher> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a4, InterfaceC83974a<PackageNavUtils> interfaceC83974a5, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a6, InterfaceC83974a<PackageDeepLinkIntentBuilder> interfaceC83974a7, InterfaceC83974a<C4095g1.c> interfaceC83974a8, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a9) {
        return new ShoppingPathActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static void injectHotelLauncher(ShoppingPathActivity shoppingPathActivity, HotelLauncher hotelLauncher) {
        shoppingPathActivity.hotelLauncher = hotelLauncher;
    }

    public static void injectPackageDeepLinkIntentBuilder(ShoppingPathActivity shoppingPathActivity, PackageDeepLinkIntentBuilder packageDeepLinkIntentBuilder) {
        shoppingPathActivity.packageDeepLinkIntentBuilder = packageDeepLinkIntentBuilder;
    }

    public static void injectPackageNavUtils(ShoppingPathActivity shoppingPathActivity, PackageNavUtils packageNavUtils) {
        shoppingPathActivity.packageNavUtils = packageNavUtils;
    }

    public static void injectSearchFormHelper(ShoppingPathActivity shoppingPathActivity, SearchFormHelper searchFormHelper) {
        shoppingPathActivity.searchFormHelper = searchFormHelper;
    }

    public static void injectSearchFormLogHelper(ShoppingPathActivity shoppingPathActivity, SearchFormLogHelper searchFormLogHelper) {
        shoppingPathActivity.searchFormLogHelper = searchFormLogHelper;
    }

    public static void injectSearchFormParamsManager(ShoppingPathActivity shoppingPathActivity, SearchFormParamsManager searchFormParamsManager) {
        shoppingPathActivity.searchFormParamsManager = searchFormParamsManager;
    }

    public static void injectSetLogger(ShoppingPathActivity shoppingPathActivity, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        shoppingPathActivity.setLogger(firebaseCrashlyticsLogger);
    }

    public static void injectStringSource(ShoppingPathActivity shoppingPathActivity, StringSource stringSource) {
        shoppingPathActivity.stringSource = stringSource;
    }

    public static void injectViewModelProvider(ShoppingPathActivity shoppingPathActivity, C4095g1.c cVar) {
        shoppingPathActivity.viewModelProvider = cVar;
    }

    public void injectMembers(ShoppingPathActivity shoppingPathActivity) {
        injectHotelLauncher(shoppingPathActivity, this.hotelLauncherProvider.get());
        injectStringSource(shoppingPathActivity, this.stringSourceProvider.get());
        injectSearchFormHelper(shoppingPathActivity, this.searchFormHelperProvider.get());
        injectSearchFormLogHelper(shoppingPathActivity, this.searchFormLogHelperProvider.get());
        injectPackageNavUtils(shoppingPathActivity, this.packageNavUtilsProvider.get());
        injectSearchFormParamsManager(shoppingPathActivity, this.searchFormParamsManagerProvider.get());
        injectPackageDeepLinkIntentBuilder(shoppingPathActivity, this.packageDeepLinkIntentBuilderProvider.get());
        injectViewModelProvider(shoppingPathActivity, this.viewModelProvider.get());
        injectSetLogger(shoppingPathActivity, this.p0Provider.get());
    }
}
