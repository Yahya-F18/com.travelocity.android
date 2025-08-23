package com.expedia.bookings.services.telemetry;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SystemEventLoggerMetadata_Factory implements InterfaceC86007c<SystemEventLoggerMetadata> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<TelemetryFeatureCheck> featureCheckProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public SystemEventLoggerMetadata_Factory(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a3, InterfaceC83974a<TelemetryFeatureCheck> interfaceC83974a4) {
        this.userStateProvider = interfaceC83974a;
        this.deviceUserAgentIdProvider = interfaceC83974a2;
        this.posInfoProvider = interfaceC83974a3;
        this.featureCheckProvider = interfaceC83974a4;
    }

    public static SystemEventLoggerMetadata_Factory create(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a3, InterfaceC83974a<TelemetryFeatureCheck> interfaceC83974a4) {
        return new SystemEventLoggerMetadata_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static SystemEventLoggerMetadata newInstance(UserState userState, DeviceUserAgentIdProvider deviceUserAgentIdProvider, IPOSInfoProvider iPOSInfoProvider, TelemetryFeatureCheck telemetryFeatureCheck) {
        return new SystemEventLoggerMetadata(userState, deviceUserAgentIdProvider, iPOSInfoProvider, telemetryFeatureCheck);
    }

    @Override // xt3.InterfaceC83974a
    public SystemEventLoggerMetadata get() {
        return newInstance(this.userStateProvider.get(), this.deviceUserAgentIdProvider.get(), this.posInfoProvider.get(), this.featureCheckProvider.get());
    }
}
