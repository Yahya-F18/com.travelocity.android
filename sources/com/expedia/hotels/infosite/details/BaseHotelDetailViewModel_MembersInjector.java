package com.expedia.hotels.infosite.details;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class BaseHotelDetailViewModel_MembersInjector implements InterfaceC53110b<BaseHotelDetailViewModel> {
    private final InterfaceC83974a<EGWebViewLauncher> p0Provider;

    public BaseHotelDetailViewModel_MembersInjector(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<BaseHotelDetailViewModel> create(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a) {
        return new BaseHotelDetailViewModel_MembersInjector(interfaceC83974a);
    }

    public static void injectSetEgWebViewLauncher(BaseHotelDetailViewModel baseHotelDetailViewModel, EGWebViewLauncher eGWebViewLauncher) {
        baseHotelDetailViewModel.setEgWebViewLauncher(eGWebViewLauncher);
    }

    public void injectMembers(BaseHotelDetailViewModel baseHotelDetailViewModel) {
        injectSetEgWebViewLauncher(baseHotelDetailViewModel, this.p0Provider.get());
    }
}
