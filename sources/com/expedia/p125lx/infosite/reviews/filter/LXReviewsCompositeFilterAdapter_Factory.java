package com.expedia.p125lx.infosite.reviews.filter;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsCompositeFilterAdapter_Factory implements InterfaceC86007c<LXReviewsCompositeFilterAdapter> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LXReviewsCompositeFilterAdapter_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static LXReviewsCompositeFilterAdapter_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new LXReviewsCompositeFilterAdapter_Factory(interfaceC83974a);
    }

    public static LXReviewsCompositeFilterAdapter newInstance(StringSource stringSource) {
        return new LXReviewsCompositeFilterAdapter(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsCompositeFilterAdapter get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
