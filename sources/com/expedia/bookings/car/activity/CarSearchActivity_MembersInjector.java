package com.expedia.bookings.car.activity;

import androidx.view.C4095g1;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class CarSearchActivity_MembersInjector implements InterfaceC53110b<CarSearchActivity> {
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SearchFormLogHelper> searchFormLogHelperProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public CarSearchActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a3) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.searchFormHelperProvider = interfaceC83974a2;
        this.searchFormLogHelperProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<CarSearchActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2, InterfaceC83974a<SearchFormLogHelper> interfaceC83974a3) {
        return new CarSearchActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectSearchFormHelper(CarSearchActivity carSearchActivity, SearchFormHelper searchFormHelper) {
        carSearchActivity.searchFormHelper = searchFormHelper;
    }

    public static void injectSearchFormLogHelper(CarSearchActivity carSearchActivity, SearchFormLogHelper searchFormLogHelper) {
        carSearchActivity.searchFormLogHelper = searchFormLogHelper;
    }

    public static void injectViewModelFactory(CarSearchActivity carSearchActivity, C4095g1.c cVar) {
        carSearchActivity.viewModelFactory = cVar;
    }

    public void injectMembers(CarSearchActivity carSearchActivity) {
        injectViewModelFactory(carSearchActivity, this.viewModelFactoryProvider.get());
        injectSearchFormHelper(carSearchActivity, this.searchFormHelperProvider.get());
        injectSearchFormLogHelper(carSearchActivity, this.searchFormLogHelperProvider.get());
    }
}
