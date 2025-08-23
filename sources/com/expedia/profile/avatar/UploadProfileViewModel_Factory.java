package com.expedia.profile.avatar;

import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.cookiemanagement.util.SetCookieHeaderBuilder;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.BaseUrlUpdater;
import com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UploadProfileViewModel_Factory implements InterfaceC86007c<UploadProfileViewModel> {
    private final InterfaceC83974a<BaseUrlUpdater> baseUrlUpdaterProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EGCookieHandler> egCookieHandlerProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioDispatcherProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainDispatcherProvider;
    private final InterfaceC83974a<SetCookieHeaderBuilder> setCookieHeaderBuilderProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<UploadProfileServiceImpl> uploadProfileServiceImplProvider;

    public UploadProfileViewModel_Factory(InterfaceC83974a<UploadProfileServiceImpl> interfaceC83974a, InterfaceC83974a<BaseUrlUpdater> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<AbstractC84087k0> interfaceC83974a6, InterfaceC83974a<EGCookieHandler> interfaceC83974a7, InterfaceC83974a<SetCookieHeaderBuilder> interfaceC83974a8) {
        this.uploadProfileServiceImplProvider = interfaceC83974a;
        this.baseUrlUpdaterProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
        this.upContextProvider = interfaceC83974a4;
        this.ioDispatcherProvider = interfaceC83974a5;
        this.mainDispatcherProvider = interfaceC83974a6;
        this.egCookieHandlerProvider = interfaceC83974a7;
        this.setCookieHeaderBuilderProvider = interfaceC83974a8;
    }

    public static UploadProfileViewModel_Factory create(InterfaceC83974a<UploadProfileServiceImpl> interfaceC83974a, InterfaceC83974a<BaseUrlUpdater> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<AbstractC84087k0> interfaceC83974a6, InterfaceC83974a<EGCookieHandler> interfaceC83974a7, InterfaceC83974a<SetCookieHeaderBuilder> interfaceC83974a8) {
        return new UploadProfileViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static UploadProfileViewModel newInstance(UploadProfileServiceImpl uploadProfileServiceImpl, BaseUrlUpdater baseUrlUpdater, BexApiContextInputProvider bexApiContextInputProvider, UniversalProfileContextProvider universalProfileContextProvider, AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02, EGCookieHandler eGCookieHandler, SetCookieHeaderBuilder setCookieHeaderBuilder) {
        return new UploadProfileViewModel(uploadProfileServiceImpl, baseUrlUpdater, bexApiContextInputProvider, universalProfileContextProvider, abstractC84087k0, abstractC84087k02, eGCookieHandler, setCookieHeaderBuilder);
    }

    @Override // xt3.InterfaceC83974a
    public UploadProfileViewModel get() {
        return newInstance(this.uploadProfileServiceImplProvider.get(), this.baseUrlUpdaterProvider.get(), this.contextInputProvider.get(), this.upContextProvider.get(), this.ioDispatcherProvider.get(), this.mainDispatcherProvider.get(), this.egCookieHandlerProvider.get(), this.setCookieHeaderBuilderProvider.get());
    }
}
