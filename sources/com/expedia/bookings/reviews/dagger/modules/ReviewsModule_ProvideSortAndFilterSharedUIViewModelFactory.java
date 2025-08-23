package com.expedia.bookings.reviews.dagger.modules;

import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsModule_ProvideSortAndFilterSharedUIViewModelFactory implements InterfaceC86007c<SortAndFilterSharedUIViewModel> {
    private final ReviewsModule module;

    public ReviewsModule_ProvideSortAndFilterSharedUIViewModelFactory(ReviewsModule reviewsModule) {
        this.module = reviewsModule;
    }

    public static ReviewsModule_ProvideSortAndFilterSharedUIViewModelFactory create(ReviewsModule reviewsModule) {
        return new ReviewsModule_ProvideSortAndFilterSharedUIViewModelFactory(reviewsModule);
    }

    public static SortAndFilterSharedUIViewModel provideSortAndFilterSharedUIViewModel(ReviewsModule reviewsModule) {
        return (SortAndFilterSharedUIViewModel) C86010f.m270122e(reviewsModule.provideSortAndFilterSharedUIViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public SortAndFilterSharedUIViewModel get() {
        return provideSortAndFilterSharedUIViewModel(this.module);
    }
}
