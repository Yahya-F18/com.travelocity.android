package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerFactory;
import com.expedia.bookings.androidcommon.utils.IoUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesReviewSheetControllerFactoryFactory implements InterfaceC86007c<ReviewSheetControllerFactory> {
    private final InterfaceC83974a<IoUtilsWrapper> ioUtilsProvider;

    public AppModule_ProvidesReviewSheetControllerFactoryFactory(InterfaceC83974a<IoUtilsWrapper> interfaceC83974a) {
        this.ioUtilsProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesReviewSheetControllerFactoryFactory create(InterfaceC83974a<IoUtilsWrapper> interfaceC83974a) {
        return new AppModule_ProvidesReviewSheetControllerFactoryFactory(interfaceC83974a);
    }

    public static ReviewSheetControllerFactory providesReviewSheetControllerFactory(IoUtilsWrapper ioUtilsWrapper) {
        return (ReviewSheetControllerFactory) C86010f.m270122e(AppModule.INSTANCE.providesReviewSheetControllerFactory(ioUtilsWrapper));
    }

    @Override // xt3.InterfaceC83974a
    public ReviewSheetControllerFactory get() {
        return providesReviewSheetControllerFactory(this.ioUtilsProvider.get());
    }
}
