package com.expedia.bookings.crash;

import com.expedia.analytics.tracking.uisPrime.UUIDProvider;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CrashReportGenerator_Factory implements InterfaceC86007c<CrashReportGenerator> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<UUIDProvider> uuidProvider;

    public CrashReportGenerator_Factory(InterfaceC83974a<UUIDProvider> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4) {
        this.uuidProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.dateTimeSourceProvider = interfaceC83974a3;
        this.deviceUserAgentIdProvider = interfaceC83974a4;
    }

    public static CrashReportGenerator_Factory create(InterfaceC83974a<UUIDProvider> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4) {
        return new CrashReportGenerator_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CrashReportGenerator newInstance(UUIDProvider uUIDProvider, BuildConfigProvider buildConfigProvider, DateTimeSource dateTimeSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return new CrashReportGenerator(uUIDProvider, buildConfigProvider, dateTimeSource, deviceUserAgentIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public CrashReportGenerator get() {
        return newInstance(this.uuidProvider.get(), this.buildConfigProvider.get(), this.dateTimeSourceProvider.get(), this.deviceUserAgentIdProvider.get());
    }
}
