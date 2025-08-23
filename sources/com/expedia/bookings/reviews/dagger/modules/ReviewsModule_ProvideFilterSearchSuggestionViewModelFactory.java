package com.expedia.bookings.reviews.dagger.modules;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsModule_ProvideFilterSearchSuggestionViewModelFactory implements InterfaceC86007c<FilterSearchSuggestionViewModel> {
    private final ReviewsModule module;

    public ReviewsModule_ProvideFilterSearchSuggestionViewModelFactory(ReviewsModule reviewsModule) {
        this.module = reviewsModule;
    }

    public static ReviewsModule_ProvideFilterSearchSuggestionViewModelFactory create(ReviewsModule reviewsModule) {
        return new ReviewsModule_ProvideFilterSearchSuggestionViewModelFactory(reviewsModule);
    }

    public static FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel(ReviewsModule reviewsModule) {
        return (FilterSearchSuggestionViewModel) C86010f.m270122e(reviewsModule.provideFilterSearchSuggestionViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public FilterSearchSuggestionViewModel get() {
        return provideFilterSearchSuggestionViewModel(this.module);
    }
}
