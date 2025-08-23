package com.expedia.p125lx.infosite.reviews.viewmodel;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.p125lx.infosite.reviews.tracking.LXReviewsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsHeaderViewModel_Factory implements InterfaceC86007c<LXReviewsHeaderViewModel> {
    private final InterfaceC83974a<LXReviewsTracking> lxReviewsTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LXReviewsHeaderViewModel_Factory(InterfaceC83974a<LXReviewsTracking> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.lxReviewsTrackingProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static LXReviewsHeaderViewModel_Factory create(InterfaceC83974a<LXReviewsTracking> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new LXReviewsHeaderViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LXReviewsHeaderViewModel newInstance(LXReviewsTracking lXReviewsTracking, StringSource stringSource) {
        return new LXReviewsHeaderViewModel(lXReviewsTracking, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsHeaderViewModel get() {
        return newInstance(this.lxReviewsTrackingProvider.get(), this.stringSourceProvider.get());
    }
}
