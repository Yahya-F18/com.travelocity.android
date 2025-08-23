package com.expedia.bookings.utils;

import com.expedia.account.user.IUserStateManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CountrySelectDialogBuilderImpl_Factory implements InterfaceC86007c<CountrySelectDialogBuilderImpl> {
    private final InterfaceC83974a<IUserStateManager> userManagerProvider;

    public CountrySelectDialogBuilderImpl_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        this.userManagerProvider = interfaceC83974a;
    }

    public static CountrySelectDialogBuilderImpl_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a) {
        return new CountrySelectDialogBuilderImpl_Factory(interfaceC83974a);
    }

    public static CountrySelectDialogBuilderImpl newInstance(IUserStateManager iUserStateManager) {
        return new CountrySelectDialogBuilderImpl(iUserStateManager);
    }

    @Override // xt3.InterfaceC83974a
    public CountrySelectDialogBuilderImpl get() {
        return newInstance(this.userManagerProvider.get());
    }
}
