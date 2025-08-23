package com.expedia.p125lx.infosite.reviews.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewsFilterViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_ProvideReviewsFilterViewModelFactory implements InterfaceC86007c<FilterViewModel> {
    private final InterfaceC83974a<LXReviewsFilterViewModel> lxFilterViewModelProvider;
    private final LXReviewsModule module;

    public LXReviewsModule_ProvideReviewsFilterViewModelFactory(LXReviewsModule lXReviewsModule, InterfaceC83974a<LXReviewsFilterViewModel> interfaceC83974a) {
        this.module = lXReviewsModule;
        this.lxFilterViewModelProvider = interfaceC83974a;
    }

    public static LXReviewsModule_ProvideReviewsFilterViewModelFactory create(LXReviewsModule lXReviewsModule, InterfaceC83974a<LXReviewsFilterViewModel> interfaceC83974a) {
        return new LXReviewsModule_ProvideReviewsFilterViewModelFactory(lXReviewsModule, interfaceC83974a);
    }

    public static FilterViewModel provideReviewsFilterViewModel(LXReviewsModule lXReviewsModule, LXReviewsFilterViewModel lXReviewsFilterViewModel) {
        return (FilterViewModel) C86010f.m270122e(lXReviewsModule.provideReviewsFilterViewModel(lXReviewsFilterViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public FilterViewModel get() {
        return provideReviewsFilterViewModel(this.module, this.lxFilterViewModelProvider.get());
    }
}
