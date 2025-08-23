package com.expedia.bookings.metrics;

import android.content.Context;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.SystemPropertyReader;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MetricsModule_ProvideDatadogInitializerFactory implements InterfaceC86007c<DatadogInitializer> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<CustomAttributesTracker> customAttributesTrackerProvider;
    private final InterfaceC83974a<InterfaceC84103o0> customCoroutineScopeProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<PrivacyTrackingConfig> privacyTrackingConfigProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<SystemPropertyReader> systemPropertyReaderProvider;

    public MetricsModule_ProvideDatadogInitializerFactory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<CustomAttributesTracker> interfaceC83974a5, InterfaceC83974a<PrivacyTrackingConfig> interfaceC83974a6, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<SystemPropertyReader> interfaceC83974a9) {
        this.buildConfigProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.deviceUserAgentIdProvider = interfaceC83974a3;
        this.endpointProviderInterfaceProvider = interfaceC83974a4;
        this.customAttributesTrackerProvider = interfaceC83974a5;
        this.privacyTrackingConfigProvider = interfaceC83974a6;
        this.customCoroutineScopeProvider = interfaceC83974a7;
        this.systemEventLoggerProvider = interfaceC83974a8;
        this.systemPropertyReaderProvider = interfaceC83974a9;
    }

    public static MetricsModule_ProvideDatadogInitializerFactory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<CustomAttributesTracker> interfaceC83974a5, InterfaceC83974a<PrivacyTrackingConfig> interfaceC83974a6, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<SystemPropertyReader> interfaceC83974a9) {
        return new MetricsModule_ProvideDatadogInitializerFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static DatadogInitializer provideDatadogInitializer(BuildConfigProvider buildConfigProvider, Context context, DeviceUserAgentIdProvider deviceUserAgentIdProvider, EndpointProviderInterface endpointProviderInterface, CustomAttributesTracker customAttributesTracker, PrivacyTrackingConfig privacyTrackingConfig, InterfaceC84103o0 interfaceC84103o0, SystemEventLogger systemEventLogger, SystemPropertyReader systemPropertyReader) {
        return (DatadogInitializer) C86010f.m270122e(MetricsModule.INSTANCE.provideDatadogInitializer(buildConfigProvider, context, deviceUserAgentIdProvider, endpointProviderInterface, customAttributesTracker, privacyTrackingConfig, interfaceC84103o0, systemEventLogger, systemPropertyReader));
    }

    @Override // xt3.InterfaceC83974a
    public DatadogInitializer get() {
        return provideDatadogInitializer(this.buildConfigProvider.get(), this.contextProvider.get(), this.deviceUserAgentIdProvider.get(), this.endpointProviderInterfaceProvider.get(), this.customAttributesTrackerProvider.get(), this.privacyTrackingConfigProvider.get(), this.customCoroutineScopeProvider.get(), this.systemEventLoggerProvider.get(), this.systemPropertyReaderProvider.get());
    }
}
