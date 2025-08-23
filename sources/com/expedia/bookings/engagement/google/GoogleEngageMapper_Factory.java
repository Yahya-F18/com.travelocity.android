package com.expedia.bookings.engagement.google;

import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageMapper_Factory implements InterfaceC86007c<GoogleEngageMapper> {
    private final InterfaceC83974a<GoogleEngageImageInformationRetriever> imageInformationRetrieverProvider;
    private final InterfaceC83974a<GoogleEngageSourceAttacher> sourceAttacherProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public GoogleEngageMapper_Factory(InterfaceC83974a<UriProvider> interfaceC83974a, InterfaceC83974a<GoogleEngageImageInformationRetriever> interfaceC83974a2, InterfaceC83974a<GoogleEngageSourceAttacher> interfaceC83974a3) {
        this.uriProvider = interfaceC83974a;
        this.imageInformationRetrieverProvider = interfaceC83974a2;
        this.sourceAttacherProvider = interfaceC83974a3;
    }

    public static GoogleEngageMapper_Factory create(InterfaceC83974a<UriProvider> interfaceC83974a, InterfaceC83974a<GoogleEngageImageInformationRetriever> interfaceC83974a2, InterfaceC83974a<GoogleEngageSourceAttacher> interfaceC83974a3) {
        return new GoogleEngageMapper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GoogleEngageMapper newInstance(UriProvider uriProvider, GoogleEngageImageInformationRetriever googleEngageImageInformationRetriever, GoogleEngageSourceAttacher googleEngageSourceAttacher) {
        return new GoogleEngageMapper(uriProvider, googleEngageImageInformationRetriever, googleEngageSourceAttacher);
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngageMapper get() {
        return newInstance(this.uriProvider.get(), this.imageInformationRetrieverProvider.get(), this.sourceAttacherProvider.get());
    }
}
