package com.expedia.p125lx.infosite.reviews.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_ProvideSortAndFilterSharedUIViewModelFactory implements InterfaceC86007c<SortAndFilterSharedUIViewModel> {
    private final LXReviewsModule module;

    public LXReviewsModule_ProvideSortAndFilterSharedUIViewModelFactory(LXReviewsModule lXReviewsModule) {
        this.module = lXReviewsModule;
    }

    public static LXReviewsModule_ProvideSortAndFilterSharedUIViewModelFactory create(LXReviewsModule lXReviewsModule) {
        return new LXReviewsModule_ProvideSortAndFilterSharedUIViewModelFactory(lXReviewsModule);
    }

    public static SortAndFilterSharedUIViewModel provideSortAndFilterSharedUIViewModel(LXReviewsModule lXReviewsModule) {
        return (SortAndFilterSharedUIViewModel) C86010f.m270122e(lXReviewsModule.provideSortAndFilterSharedUIViewModel());
    }

    @Override // xt3.InterfaceC83974a
    public SortAndFilterSharedUIViewModel get() {
        return provideSortAndFilterSharedUIViewModel(this.module);
    }
}
