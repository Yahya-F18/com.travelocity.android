package com.expedia.bookings.androidcommon.inappreview;

import com.google.android.play.core.review.InterfaceC19173a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class InAppReviewFactoryImpl_Factory implements InterfaceC86007c<InAppReviewFactoryImpl> {
    private final InterfaceC83974a<InterfaceC19173a> reviewManagerProvider;

    public InAppReviewFactoryImpl_Factory(InterfaceC83974a<InterfaceC19173a> interfaceC83974a) {
        this.reviewManagerProvider = interfaceC83974a;
    }

    public static InAppReviewFactoryImpl_Factory create(InterfaceC83974a<InterfaceC19173a> interfaceC83974a) {
        return new InAppReviewFactoryImpl_Factory(interfaceC83974a);
    }

    public static InAppReviewFactoryImpl newInstance(InterfaceC19173a interfaceC19173a) {
        return new InAppReviewFactoryImpl(interfaceC19173a);
    }

    @Override // xt3.InterfaceC83974a
    public InAppReviewFactoryImpl get() {
        return newInstance(this.reviewManagerProvider.get());
    }
}
