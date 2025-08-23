package com.expedia.bookings.launch;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.template.block.composer.BlockComposer;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.storefront.action.StorefrontActionHandler;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.search.utils.SearchFormHelper;
import com.p063eg.checkout.C8905a;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class PhoneLaunchFragment_MembersInjector implements InterfaceC53110b<PhoneLaunchFragment> {
    private final InterfaceC83974a<BlockComposer> blockComposerProvider;
    private final InterfaceC83974a<C8905a> checkoutNavigatorProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<EGLayoutInflater> layoutInflaterProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<StorefrontActionHandler> storefrontActionHandlerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public PhoneLaunchFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<EGLayoutInflater> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<StorefrontActionHandler> interfaceC83974a5, InterfaceC83974a<BlockComposer> interfaceC83974a6, InterfaceC83974a<C8905a> interfaceC83974a7, InterfaceC83974a<SearchFormHelper> interfaceC83974a8) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.layoutInflaterProvider = interfaceC83974a2;
        this.fetchResourcesProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.storefrontActionHandlerProvider = interfaceC83974a5;
        this.blockComposerProvider = interfaceC83974a6;
        this.checkoutNavigatorProvider = interfaceC83974a7;
        this.searchFormHelperProvider = interfaceC83974a8;
    }

    public static InterfaceC53110b<PhoneLaunchFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<EGLayoutInflater> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<StorefrontActionHandler> interfaceC83974a5, InterfaceC83974a<BlockComposer> interfaceC83974a6, InterfaceC83974a<C8905a> interfaceC83974a7, InterfaceC83974a<SearchFormHelper> interfaceC83974a8) {
        return new PhoneLaunchFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static void injectBlockComposer(PhoneLaunchFragment phoneLaunchFragment, BlockComposer blockComposer) {
        phoneLaunchFragment.blockComposer = blockComposer;
    }

    public static void injectCheckoutNavigator(PhoneLaunchFragment phoneLaunchFragment, C8905a c8905a) {
        phoneLaunchFragment.checkoutNavigator = c8905a;
    }

    public static void injectFetchResources(PhoneLaunchFragment phoneLaunchFragment, IFetchResources iFetchResources) {
        phoneLaunchFragment.fetchResources = iFetchResources;
    }

    public static void injectLayoutInflater(PhoneLaunchFragment phoneLaunchFragment, EGLayoutInflater eGLayoutInflater) {
        phoneLaunchFragment.layoutInflater = eGLayoutInflater;
    }

    public static void injectSearchFormHelper(PhoneLaunchFragment phoneLaunchFragment, SearchFormHelper searchFormHelper) {
        phoneLaunchFragment.searchFormHelper = searchFormHelper;
    }

    public static void injectStorefrontActionHandler(PhoneLaunchFragment phoneLaunchFragment, StorefrontActionHandler storefrontActionHandler) {
        phoneLaunchFragment.storefrontActionHandler = storefrontActionHandler;
    }

    public static void injectStringSource(PhoneLaunchFragment phoneLaunchFragment, StringSource stringSource) {
        phoneLaunchFragment.stringSource = stringSource;
    }

    public static void injectViewModelFactory(PhoneLaunchFragment phoneLaunchFragment, C4095g1.c cVar) {
        phoneLaunchFragment.viewModelFactory = cVar;
    }

    public void injectMembers(PhoneLaunchFragment phoneLaunchFragment) {
        injectViewModelFactory(phoneLaunchFragment, this.viewModelFactoryProvider.get());
        injectLayoutInflater(phoneLaunchFragment, this.layoutInflaterProvider.get());
        injectFetchResources(phoneLaunchFragment, this.fetchResourcesProvider.get());
        injectStringSource(phoneLaunchFragment, this.stringSourceProvider.get());
        injectStorefrontActionHandler(phoneLaunchFragment, this.storefrontActionHandlerProvider.get());
        injectBlockComposer(phoneLaunchFragment, this.blockComposerProvider.get());
        injectCheckoutNavigator(phoneLaunchFragment, this.checkoutNavigatorProvider.get());
        injectSearchFormHelper(phoneLaunchFragment, this.searchFormHelperProvider.get());
    }
}
