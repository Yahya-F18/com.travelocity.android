package com.expedia.bookings.reviews.recycler.adapter.item.filter;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsCompositeFilterAdapter_Factory implements InterfaceC86007c<ReviewsCompositeFilterAdapter> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ReviewsCompositeFilterAdapter_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static ReviewsCompositeFilterAdapter_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new ReviewsCompositeFilterAdapter_Factory(interfaceC83974a);
    }

    public static ReviewsCompositeFilterAdapter newInstance(StringSource stringSource) {
        return new ReviewsCompositeFilterAdapter(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsCompositeFilterAdapter get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
