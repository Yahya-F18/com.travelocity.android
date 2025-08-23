package com.expedia.hotels.reviews.dagger.modules;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.hotels.reviews.repository.ReviewsNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelReviewsModule_ProvideReviewsDataSourceFactory implements InterfaceC86007c<ReviewsNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final HotelReviewsModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public HotelReviewsModule_ProvideReviewsDataSourceFactory(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.module = hotelReviewsModule;
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
    }

    public static HotelReviewsModule_ProvideReviewsDataSourceFactory create(HotelReviewsModule hotelReviewsModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new HotelReviewsModule_ProvideReviewsDataSourceFactory(hotelReviewsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ReviewsNetworkDataSource provideReviewsDataSource(HotelReviewsModule hotelReviewsModule, C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider, StringSource stringSource) {
        return (ReviewsNetworkDataSource) C86010f.m270122e(hotelReviewsModule.provideReviewsDataSource(c43325c, bexApiContextInputProvider, stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsNetworkDataSource get() {
        return provideReviewsDataSource(this.module, this.clientProvider.get(), this.contextInputProvider.get(), this.stringSourceProvider.get());
    }
}
