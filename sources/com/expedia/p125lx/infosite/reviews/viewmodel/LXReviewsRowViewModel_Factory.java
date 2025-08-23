package com.expedia.p125lx.infosite.reviews.viewmodel;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.GuestRatingFormatter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsRowViewModel_Factory implements InterfaceC86007c<LXReviewsRowViewModel> {
    private final InterfaceC83974a<GuestRatingFormatter> guestRatingFormatterProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LXReviewsRowViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<GuestRatingFormatter> interfaceC83974a2) {
        this.stringSourceProvider = interfaceC83974a;
        this.guestRatingFormatterProvider = interfaceC83974a2;
    }

    public static LXReviewsRowViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<GuestRatingFormatter> interfaceC83974a2) {
        return new LXReviewsRowViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LXReviewsRowViewModel newInstance(StringSource stringSource, GuestRatingFormatter guestRatingFormatter) {
        return new LXReviewsRowViewModel(stringSource, guestRatingFormatter);
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsRowViewModel get() {
        return newInstance(this.stringSourceProvider.get(), this.guestRatingFormatterProvider.get());
    }
}
