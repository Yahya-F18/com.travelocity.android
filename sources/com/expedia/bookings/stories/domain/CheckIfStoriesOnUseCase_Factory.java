package com.expedia.bookings.stories.domain;

import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CheckIfStoriesOnUseCase_Factory implements InterfaceC86007c<CheckIfStoriesOnUseCase> {
    private final InterfaceC83974a<DeviceTypeProvider> deviceTypeProvider;
    private final InterfaceC83974a<TnLMVTValue> storiesTnLProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CheckIfStoriesOnUseCase_Factory(InterfaceC83974a<DeviceTypeProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<TnLMVTValue> interfaceC83974a3) {
        this.deviceTypeProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.storiesTnLProvider = interfaceC83974a3;
    }

    public static CheckIfStoriesOnUseCase_Factory create(InterfaceC83974a<DeviceTypeProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<TnLMVTValue> interfaceC83974a3) {
        return new CheckIfStoriesOnUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CheckIfStoriesOnUseCase newInstance(DeviceTypeProvider deviceTypeProvider, TnLEvaluator tnLEvaluator, TnLMVTValue tnLMVTValue) {
        return new CheckIfStoriesOnUseCase(deviceTypeProvider, tnLEvaluator, tnLMVTValue);
    }

    @Override // xt3.InterfaceC83974a
    public CheckIfStoriesOnUseCase get() {
        return newInstance(this.deviceTypeProvider.get(), this.tnLEvaluatorProvider.get(), this.storiesTnLProvider.get());
    }
}
