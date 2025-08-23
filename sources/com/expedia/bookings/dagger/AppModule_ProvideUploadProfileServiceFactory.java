package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileService;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideUploadProfileServiceFactory implements InterfaceC86007c<UploadProfileService> {
    private final InterfaceC83974a<UploadProfileServiceImpl> uploadProfileServiceImplProvider;

    public AppModule_ProvideUploadProfileServiceFactory(InterfaceC83974a<UploadProfileServiceImpl> interfaceC83974a) {
        this.uploadProfileServiceImplProvider = interfaceC83974a;
    }

    public static AppModule_ProvideUploadProfileServiceFactory create(InterfaceC83974a<UploadProfileServiceImpl> interfaceC83974a) {
        return new AppModule_ProvideUploadProfileServiceFactory(interfaceC83974a);
    }

    public static UploadProfileService provideUploadProfileService(UploadProfileServiceImpl uploadProfileServiceImpl) {
        return (UploadProfileService) C86010f.m270122e(AppModule.INSTANCE.provideUploadProfileService(uploadProfileServiceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public UploadProfileService get() {
        return provideUploadProfileService(this.uploadProfileServiceImplProvider.get());
    }
}
