package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactory;
import com.expedia.bookings.androidcommon.inappreview.InAppReviewFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideInAppReviewFactoryFactory implements InterfaceC86007c<InAppReviewFactory> {
    private final InterfaceC83974a<InAppReviewFactoryImpl> inAppReviewFactoryProvider;

    public AppModule_ProvideInAppReviewFactoryFactory(InterfaceC83974a<InAppReviewFactoryImpl> interfaceC83974a) {
        this.inAppReviewFactoryProvider = interfaceC83974a;
    }

    public static AppModule_ProvideInAppReviewFactoryFactory create(InterfaceC83974a<InAppReviewFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvideInAppReviewFactoryFactory(interfaceC83974a);
    }

    public static InAppReviewFactory provideInAppReviewFactory(InAppReviewFactoryImpl inAppReviewFactoryImpl) {
        return (InAppReviewFactory) C86010f.m270122e(AppModule.INSTANCE.provideInAppReviewFactory(inAppReviewFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InAppReviewFactory get() {
        return provideInAppReviewFactory(this.inAppReviewFactoryProvider.get());
    }
}
