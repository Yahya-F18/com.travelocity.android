package com.expedia.bookingservicing.search.reshop.p103vm;

import com.expedia.bookingservicing.search.reshop.p103vm.SearchResultsScreenVm_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SearchResultsScreenVm_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final SearchResultsScreenVm_HiltModules_KeyModule_ProvideFactory INSTANCE = new SearchResultsScreenVm_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static SearchResultsScreenVm_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return SearchResultsScreenVm_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
