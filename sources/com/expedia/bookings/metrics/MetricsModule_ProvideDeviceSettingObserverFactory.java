package com.expedia.bookings.metrics;

import android.content.Context;
import com.expedia.bookings.utils.BroadCastReceiverUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MetricsModule_ProvideDeviceSettingObserverFactory implements InterfaceC86007c<DeviceSettingObserver> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<CustomAttributesTracker> customAttributesTrackerProvider;
    private final InterfaceC83974a<BroadCastReceiverUtil> receiverUtilProvider;

    public MetricsModule_ProvideDeviceSettingObserverFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<BroadCastReceiverUtil> interfaceC83974a2, InterfaceC83974a<CustomAttributesTracker> interfaceC83974a3) {
        this.contextProvider = interfaceC83974a;
        this.receiverUtilProvider = interfaceC83974a2;
        this.customAttributesTrackerProvider = interfaceC83974a3;
    }

    public static MetricsModule_ProvideDeviceSettingObserverFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<BroadCastReceiverUtil> interfaceC83974a2, InterfaceC83974a<CustomAttributesTracker> interfaceC83974a3) {
        return new MetricsModule_ProvideDeviceSettingObserverFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static DeviceSettingObserver provideDeviceSettingObserver(Context context, BroadCastReceiverUtil broadCastReceiverUtil, CustomAttributesTracker customAttributesTracker) {
        return (DeviceSettingObserver) C86010f.m270122e(MetricsModule.INSTANCE.provideDeviceSettingObserver(context, broadCastReceiverUtil, customAttributesTracker));
    }

    @Override // xt3.InterfaceC83974a
    public DeviceSettingObserver get() {
        return provideDeviceSettingObserver(this.contextProvider.get(), this.receiverUtilProvider.get(), this.customAttributesTrackerProvider.get());
    }
}
