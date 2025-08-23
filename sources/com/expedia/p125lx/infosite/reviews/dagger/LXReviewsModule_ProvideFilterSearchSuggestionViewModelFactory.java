package com.expedia.p125lx.infosite.reviews.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_ProvideFilterSearchSuggestionViewModelFactory implements InterfaceC86007c<FilterSearchSuggestionViewModel> {
    private final LXReviewsModule module;

    public LXReviewsModule_ProvideFilterSearchSuggestionViewModelFactory(LXReviewsModule lXReviewsModule) {
        this.module = lXReviewsModule;
    }

    public static LXReviewsModule_ProvideFilterSearchSuggestionViewModelFactory create(LXReviewsModule lXReviewsModule) {
        return new LXReviewsModule_ProvideFilterSearchSuggestionViewModelFactory(lXReviewsModule);
    }

    public static FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel(LXReviewsModule lXReviewsModule) {
        return (FilterSearchSuggestionViewModel) C86010f.m270122e(lXReviewsModule.provideFilterSearchSuggestionViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public FilterSearchSuggestionViewModel get() {
        return provideFilterSearchSuggestionViewModel(this.module);
    }
}
