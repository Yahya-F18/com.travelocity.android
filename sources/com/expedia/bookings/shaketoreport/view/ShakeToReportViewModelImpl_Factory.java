package com.expedia.bookings.shaketoreport.view;

import com.expedia.bookings.shaketoreport.service.ShakeToReportService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShakeToReportViewModelImpl_Factory implements InterfaceC86007c<ShakeToReportViewModelImpl> {
    private final InterfaceC83974a<ShakeToReportService> serviceProvider;
    private final InterfaceC83974a<ShakeToReportViewData> viewDataProvider;

    public ShakeToReportViewModelImpl_Factory(InterfaceC83974a<ShakeToReportViewData> interfaceC83974a, InterfaceC83974a<ShakeToReportService> interfaceC83974a2) {
        this.viewDataProvider = interfaceC83974a;
        this.serviceProvider = interfaceC83974a2;
    }

    public static ShakeToReportViewModelImpl_Factory create(InterfaceC83974a<ShakeToReportViewData> interfaceC83974a, InterfaceC83974a<ShakeToReportService> interfaceC83974a2) {
        return new ShakeToReportViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ShakeToReportViewModelImpl newInstance(ShakeToReportViewData shakeToReportViewData, ShakeToReportService shakeToReportService) {
        return new ShakeToReportViewModelImpl(shakeToReportViewData, shakeToReportService);
    }

    @Override // xt3.InterfaceC83974a
    public ShakeToReportViewModelImpl get() {
        return newInstance(this.viewDataProvider.get(), this.serviceProvider.get());
    }
}
