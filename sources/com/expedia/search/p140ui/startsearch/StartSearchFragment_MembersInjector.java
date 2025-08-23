package com.expedia.search.p140ui.startsearch;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.action.EGActionHandler;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.template.block.composer.LazyBlockComposer;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormParamsManager;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class StartSearchFragment_MembersInjector implements InterfaceC53110b<StartSearchFragment> {
    private final InterfaceC83974a<EGActionHandler> actionHandlerProvider;
    private final InterfaceC83974a<LazyBlockComposer> blockComposerProvider;
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormParamsManager> searchFormParamsManagerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public StartSearchFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a2, InterfaceC83974a<LazyBlockComposer> interfaceC83974a3, InterfaceC83974a<EGActionHandler> interfaceC83974a4, InterfaceC83974a<HotelLauncher> interfaceC83974a5, InterfaceC83974a<SearchFormHelper> interfaceC83974a6, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.deepLinkIntentFactoryProvider = interfaceC83974a2;
        this.blockComposerProvider = interfaceC83974a3;
        this.actionHandlerProvider = interfaceC83974a4;
        this.hotelLauncherProvider = interfaceC83974a5;
        this.searchFormHelperProvider = interfaceC83974a6;
        this.searchFormParamsManagerProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
    }

    public static InterfaceC53110b<StartSearchFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a2, InterfaceC83974a<LazyBlockComposer> interfaceC83974a3, InterfaceC83974a<EGActionHandler> interfaceC83974a4, InterfaceC83974a<HotelLauncher> interfaceC83974a5, InterfaceC83974a<SearchFormHelper> interfaceC83974a6, InterfaceC83974a<SearchFormParamsManager> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        return new StartSearchFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static void injectActionHandler(StartSearchFragment startSearchFragment, EGActionHandler eGActionHandler) {
        startSearchFragment.actionHandler = eGActionHandler;
    }

    public static void injectBlockComposer(StartSearchFragment startSearchFragment, LazyBlockComposer lazyBlockComposer) {
        startSearchFragment.blockComposer = lazyBlockComposer;
    }

    public static void injectDeepLinkIntentFactory(StartSearchFragment startSearchFragment, DeepLinkIntentFactory deepLinkIntentFactory) {
        startSearchFragment.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    public static void injectHotelLauncher(StartSearchFragment startSearchFragment, HotelLauncher hotelLauncher) {
        startSearchFragment.hotelLauncher = hotelLauncher;
    }

    public static void injectSearchFormHelper(StartSearchFragment startSearchFragment, SearchFormHelper searchFormHelper) {
        startSearchFragment.searchFormHelper = searchFormHelper;
    }

    public static void injectSearchFormParamsManager(StartSearchFragment startSearchFragment, SearchFormParamsManager searchFormParamsManager) {
        startSearchFragment.searchFormParamsManager = searchFormParamsManager;
    }

    public static void injectTnLEvaluator(StartSearchFragment startSearchFragment, TnLEvaluator tnLEvaluator) {
        startSearchFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectViewModelFactory(StartSearchFragment startSearchFragment, C4095g1.c cVar) {
        startSearchFragment.viewModelFactory = cVar;
    }

    public void injectMembers(StartSearchFragment startSearchFragment) {
        injectViewModelFactory(startSearchFragment, this.viewModelFactoryProvider.get());
        injectDeepLinkIntentFactory(startSearchFragment, this.deepLinkIntentFactoryProvider.get());
        injectBlockComposer(startSearchFragment, this.blockComposerProvider.get());
        injectActionHandler(startSearchFragment, this.actionHandlerProvider.get());
        injectHotelLauncher(startSearchFragment, this.hotelLauncherProvider.get());
        injectSearchFormHelper(startSearchFragment, this.searchFormHelperProvider.get());
        injectSearchFormParamsManager(startSearchFragment, this.searchFormParamsManagerProvider.get());
        injectTnLEvaluator(startSearchFragment, this.tnLEvaluatorProvider.get());
    }
}
