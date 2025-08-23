package com.expedia.bookings.car.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.car.dagger.CarModule_Companion_ProvideFilterSearchSuggestionViewModelFactory */
/* loaded from: classes4.dex */
public final class C10689x3a91d439 implements InterfaceC86007c<FilterSearchSuggestionViewModel> {

    /* renamed from: com.expedia.bookings.car.dagger.CarModule_Companion_ProvideFilterSearchSuggestionViewModelFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C10689x3a91d439 INSTANCE = new C10689x3a91d439();

        private InstanceHolder() {
        }
    }

    public static C10689x3a91d439 create() {
        return InstanceHolder.INSTANCE;
    }

    public static FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel() {
        return (FilterSearchSuggestionViewModel) C86010f.m270122e(CarModule.INSTANCE.provideFilterSearchSuggestionViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public FilterSearchSuggestionViewModel get() {
        return provideFilterSearchSuggestionViewModel();
    }
}
