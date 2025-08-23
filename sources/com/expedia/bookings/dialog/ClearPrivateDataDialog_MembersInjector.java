package com.expedia.bookings.dialog;

import com.expedia.bookings.utils.CountryChangeHandler;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class ClearPrivateDataDialog_MembersInjector implements InterfaceC53110b<ClearPrivateDataDialog> {
    private final InterfaceC83974a<CountryChangeHandler> countryChangeHandlerProvider;

    public ClearPrivateDataDialog_MembersInjector(InterfaceC83974a<CountryChangeHandler> interfaceC83974a) {
        this.countryChangeHandlerProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<ClearPrivateDataDialog> create(InterfaceC83974a<CountryChangeHandler> interfaceC83974a) {
        return new ClearPrivateDataDialog_MembersInjector(interfaceC83974a);
    }

    public static void injectCountryChangeHandler(ClearPrivateDataDialog clearPrivateDataDialog, CountryChangeHandler countryChangeHandler) {
        clearPrivateDataDialog.countryChangeHandler = countryChangeHandler;
    }

    public void injectMembers(ClearPrivateDataDialog clearPrivateDataDialog) {
        injectCountryChangeHandler(clearPrivateDataDialog, this.countryChangeHandlerProvider.get());
    }
}
