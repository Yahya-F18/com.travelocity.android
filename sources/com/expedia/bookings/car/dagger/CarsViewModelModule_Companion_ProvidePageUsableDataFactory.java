package com.expedia.bookings.car.dagger;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarsViewModelModule_Companion_ProvidePageUsableDataFactory implements InterfaceC86007c<PageUsableData> {

    public static final class InstanceHolder {
        private static final CarsViewModelModule_Companion_ProvidePageUsableDataFactory INSTANCE = new CarsViewModelModule_Companion_ProvidePageUsableDataFactory();

        private InstanceHolder() {
        }
    }

    public static CarsViewModelModule_Companion_ProvidePageUsableDataFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PageUsableData providePageUsableData() {
        return (PageUsableData) C86010f.m270122e(CarsViewModelModule.INSTANCE.providePageUsableData());
    }

    @Override // xt3.InterfaceC83974a
    public PageUsableData get() {
        return providePageUsableData();
    }
}
