package com.expedia.hotels.reviews.dagger.modules;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.hotels.reviews.recycler.adapter.items.p119vm.HotelReviewRowViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelReviewsModule_ProvideReviewRowViewModelFactory implements InterfaceC86007c<ReviewRowViewModel> {
    private final InterfaceC83974a<AppCompatActivity> appCompatActivityProvider;
    private final InterfaceC83974a<ViewModelFactory> factoryProvider;
    private final HotelReviewsModule module;
    private final InterfaceC83974a<HotelReviewRowViewModelImpl> viewModelProvider;

    public HotelReviewsModule_ProvideReviewRowViewModelFactory(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<HotelReviewRowViewModelImpl> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<AppCompatActivity> interfaceC83974a3) {
        this.module = hotelReviewsModule;
        this.viewModelProvider = interfaceC83974a;
        this.factoryProvider = interfaceC83974a2;
        this.appCompatActivityProvider = interfaceC83974a3;
    }

    public static HotelReviewsModule_ProvideReviewRowViewModelFactory create(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<HotelReviewRowViewModelImpl> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<AppCompatActivity> interfaceC83974a3) {
        return new HotelReviewsModule_ProvideReviewRowViewModelFactory(hotelReviewsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ReviewRowViewModel provideReviewRowViewModel(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<HotelReviewRowViewModelImpl> interfaceC83974a, ViewModelFactory viewModelFactory, AppCompatActivity appCompatActivity) {
        return (ReviewRowViewModel) C86010f.m270122e(hotelReviewsModule.provideReviewRowViewModel(interfaceC83974a, viewModelFactory, appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewRowViewModel get() {
        return provideReviewRowViewModel(this.module, this.viewModelProvider, this.factoryProvider.get(), this.appCompatActivityProvider.get());
    }
}
