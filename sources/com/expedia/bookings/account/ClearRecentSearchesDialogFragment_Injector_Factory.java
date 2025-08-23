package com.expedia.bookings.account;

import com.expedia.bookings.account.ClearRecentSearchesDialogFragment;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ClearRecentSearchesDialogFragment_Injector_Factory implements InterfaceC86007c<ClearRecentSearchesDialogFragment.Injector> {
    private final InterfaceC83974a<ClearRecentSearchesDialogFragment.Dependencies> dependenciesProvider;

    public ClearRecentSearchesDialogFragment_Injector_Factory(InterfaceC83974a<ClearRecentSearchesDialogFragment.Dependencies> interfaceC83974a) {
        this.dependenciesProvider = interfaceC83974a;
    }

    public static ClearRecentSearchesDialogFragment_Injector_Factory create(InterfaceC83974a<ClearRecentSearchesDialogFragment.Dependencies> interfaceC83974a) {
        return new ClearRecentSearchesDialogFragment_Injector_Factory(interfaceC83974a);
    }

    public static ClearRecentSearchesDialogFragment.Injector newInstance(ClearRecentSearchesDialogFragment.Dependencies dependencies) {
        return new ClearRecentSearchesDialogFragment.Injector(dependencies);
    }

    @Override // xt3.InterfaceC83974a
    public ClearRecentSearchesDialogFragment.Injector get() {
        return newInstance(this.dependenciesProvider.get());
    }
}
