package com.expedia.hotels.reviews.dagger.modules;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.reviews.viewmodel.ReviewsActivityViewModel;
import com.expedia.hotels.reviews.viewmodel.HotelsReviewActivityViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelReviewsModule_ProvideReviewsViewModelFactory implements InterfaceC86007c<ReviewsActivityViewModel> {
    private final InterfaceC83974a<AppCompatActivity> appCompatActivityProvider;
    private final InterfaceC83974a<ViewModelFactory> factoryProvider;
    private final HotelReviewsModule module;
    private final InterfaceC83974a<HotelsReviewActivityViewModelImpl> viewModelProvider;

    public HotelReviewsModule_ProvideReviewsViewModelFactory(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<HotelsReviewActivityViewModelImpl> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<AppCompatActivity> interfaceC83974a3) {
        this.module = hotelReviewsModule;
        this.viewModelProvider = interfaceC83974a;
        this.factoryProvider = interfaceC83974a2;
        this.appCompatActivityProvider = interfaceC83974a3;
    }

    public static HotelReviewsModule_ProvideReviewsViewModelFactory create(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<HotelsReviewActivityViewModelImpl> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<AppCompatActivity> interfaceC83974a3) {
        return new HotelReviewsModule_ProvideReviewsViewModelFactory(hotelReviewsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ReviewsActivityViewModel provideReviewsViewModel(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<HotelsReviewActivityViewModelImpl> interfaceC83974a, ViewModelFactory viewModelFactory, AppCompatActivity appCompatActivity) {
        return (ReviewsActivityViewModel) C86010f.m270122e(hotelReviewsModule.provideReviewsViewModel(interfaceC83974a, viewModelFactory, appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsActivityViewModel get() {
        return provideReviewsViewModel(this.module, this.viewModelProvider, this.factoryProvider.get(), this.appCompatActivityProvider.get());
    }
}
