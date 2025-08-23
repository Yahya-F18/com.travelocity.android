package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceApi;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideUploadProfileApiFactory implements InterfaceC86007c<UploadProfileServiceApi> {
    private final InterfaceC83974a<Retrofit> retrofitProvider;

    public AppModule_ProvideUploadProfileApiFactory(InterfaceC83974a<Retrofit> interfaceC83974a) {
        this.retrofitProvider = interfaceC83974a;
    }

    public static AppModule_ProvideUploadProfileApiFactory create(InterfaceC83974a<Retrofit> interfaceC83974a) {
        return new AppModule_ProvideUploadProfileApiFactory(interfaceC83974a);
    }

    public static UploadProfileServiceApi provideUploadProfileApi(Retrofit retrofit) {
        return (UploadProfileServiceApi) C86010f.m270122e(AppModule.INSTANCE.provideUploadProfileApi(retrofit));
    }

    @Override // xt3.InterfaceC83974a
    public UploadProfileServiceApi get() {
        return provideUploadProfileApi(this.retrofitProvider.get());
    }
}
