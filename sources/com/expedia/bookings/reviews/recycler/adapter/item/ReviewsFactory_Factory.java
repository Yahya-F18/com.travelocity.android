package com.expedia.bookings.reviews.recycler.adapter.item;

import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsFactory_Factory implements InterfaceC86007c<ReviewsFactory> {
    private final InterfaceC83974a<ReviewsHeaderViewModel> headerViewModelProvider;
    private final InterfaceC83974a<EGLayoutInflater> layoutInflaterProvider;
    private final InterfaceC83974a<ReviewRowViewModel> rowViewModelProvider;

    public ReviewsFactory_Factory(InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<ReviewRowViewModel> interfaceC83974a2, InterfaceC83974a<ReviewsHeaderViewModel> interfaceC83974a3) {
        this.layoutInflaterProvider = interfaceC83974a;
        this.rowViewModelProvider = interfaceC83974a2;
        this.headerViewModelProvider = interfaceC83974a3;
    }

    public static ReviewsFactory_Factory create(InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<ReviewRowViewModel> interfaceC83974a2, InterfaceC83974a<ReviewsHeaderViewModel> interfaceC83974a3) {
        return new ReviewsFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ReviewsFactory newInstance(EGLayoutInflater eGLayoutInflater, ReviewRowViewModel reviewRowViewModel, ReviewsHeaderViewModel reviewsHeaderViewModel) {
        return new ReviewsFactory(eGLayoutInflater, reviewRowViewModel, reviewsHeaderViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsFactory get() {
        return newInstance(this.layoutInflaterProvider.get(), this.rowViewModelProvider.get(), this.headerViewModelProvider.get());
    }
}
