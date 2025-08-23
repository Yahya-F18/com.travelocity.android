package com.expedia.bookings.interceptors.customheader;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CustomHeaderInterceptor_Factory implements InterfaceC86007c<CustomHeaderInterceptor> {
    private final InterfaceC83974a<KeyValueDataSource<CustomHeaderData>> dataSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CustomHeaderInterceptor_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<KeyValueDataSource<CustomHeaderData>> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.dataSourceProvider = interfaceC83974a2;
    }

    public static CustomHeaderInterceptor_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<KeyValueDataSource<CustomHeaderData>> interfaceC83974a2) {
        return new CustomHeaderInterceptor_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CustomHeaderInterceptor newInstance(TnLEvaluator tnLEvaluator, KeyValueDataSource<CustomHeaderData> keyValueDataSource) {
        return new CustomHeaderInterceptor(tnLEvaluator, keyValueDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public CustomHeaderInterceptor get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.dataSourceProvider.get());
    }
}
