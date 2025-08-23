package com.expedia.p125lx.infosite.reviews.dagger;

import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.bookings.data.p075lx.LXReviewsSortAndFilter;
import com.expedia.p125lx.infosite.reviews.filter.LXReviewsCompositeFilterAdapter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsModule_ProvideReviewsFilterAdapterFactory implements InterfaceC86007c<CompositeFilterAdapter<LXReviewsSortAndFilter>> {
    private final InterfaceC83974a<LXReviewsCompositeFilterAdapter> lxFilterAdapterProvider;
    private final LXReviewsModule module;

    public LXReviewsModule_ProvideReviewsFilterAdapterFactory(LXReviewsModule lXReviewsModule, InterfaceC83974a<LXReviewsCompositeFilterAdapter> interfaceC83974a) {
        this.module = lXReviewsModule;
        this.lxFilterAdapterProvider = interfaceC83974a;
    }

    public static LXReviewsModule_ProvideReviewsFilterAdapterFactory create(LXReviewsModule lXReviewsModule, InterfaceC83974a<LXReviewsCompositeFilterAdapter> interfaceC83974a) {
        return new LXReviewsModule_ProvideReviewsFilterAdapterFactory(lXReviewsModule, interfaceC83974a);
    }

    public static CompositeFilterAdapter<LXReviewsSortAndFilter> provideReviewsFilterAdapter(LXReviewsModule lXReviewsModule, LXReviewsCompositeFilterAdapter lXReviewsCompositeFilterAdapter) {
        return (CompositeFilterAdapter) C86010f.m270122e(lXReviewsModule.provideReviewsFilterAdapter(lXReviewsCompositeFilterAdapter));
    }

    @Override // xt3.InterfaceC83974a
    public CompositeFilterAdapter<LXReviewsSortAndFilter> get() {
        return provideReviewsFilterAdapter(this.module, this.lxFilterAdapterProvider.get());
    }
}
