package com.expedia.productsearchresults.template;

import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import xj0.C83040c;
import xj0.InterfaceC83041d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchResultsTemplateProvider_Factory implements InterfaceC86007c<SearchResultsTemplateProvider> {
    private final InterfaceC83974a<DeviceTypeProvider> deviceTypeProvider;
    private final InterfaceC83974a<C83040c> staticTemplateDataSourceProvider;
    private final InterfaceC83974a<InterfaceC83041d> templateDataProvider;

    public SearchResultsTemplateProvider_Factory(InterfaceC83974a<InterfaceC83041d> interfaceC83974a, InterfaceC83974a<C83040c> interfaceC83974a2, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a3) {
        this.templateDataProvider = interfaceC83974a;
        this.staticTemplateDataSourceProvider = interfaceC83974a2;
        this.deviceTypeProvider = interfaceC83974a3;
    }

    public static SearchResultsTemplateProvider_Factory create(InterfaceC83974a<InterfaceC83041d> interfaceC83974a, InterfaceC83974a<C83040c> interfaceC83974a2, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a3) {
        return new SearchResultsTemplateProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SearchResultsTemplateProvider newInstance(InterfaceC83041d interfaceC83041d, C83040c c83040c, DeviceTypeProvider deviceTypeProvider) {
        return new SearchResultsTemplateProvider(interfaceC83041d, c83040c, deviceTypeProvider);
    }

    @Override // xt3.InterfaceC83974a
    public SearchResultsTemplateProvider get() {
        return newInstance(this.templateDataProvider.get(), this.staticTemplateDataSourceProvider.get(), this.deviceTypeProvider.get());
    }
}
