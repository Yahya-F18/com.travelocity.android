package com.expedia.bookings.metrics;

import android.content.Context;
import android.net.ConnectivityManager;
import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingConfig;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.BroadCastReceiverUtil;
import com.expedia.bookings.utils.SystemPropertyReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import xv3.InterfaceC84103o0;

/* compiled from: MetricsModule.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\"\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/metrics/MetricsModule;", "", "<init>", "()V", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "Lcom/expedia/bookings/metrics/CustomAttributesTracker;", "customAttributesTracker", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;", "privacyTrackingConfig", "Lxv3/o0;", "customCoroutineScope", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/utils/SystemPropertyReader;", "systemPropertyReader", "Lcom/expedia/bookings/metrics/DatadogInitializer;", "provideDatadogInitializer", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/metrics/CustomAttributesTracker;Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;Lxv3/o0;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/utils/SystemPropertyReader;)Lcom/expedia/bookings/metrics/DatadogInitializer;", "Lcom/expedia/bookings/utils/BroadCastReceiverUtil;", "receiverUtil", "Lcom/expedia/bookings/metrics/DeviceSettingObserver;", "provideDeviceSettingObserver", "(Landroid/content/Context;Lcom/expedia/bookings/utils/BroadCastReceiverUtil;Lcom/expedia/bookings/metrics/CustomAttributesTracker;)Lcom/expedia/bookings/metrics/DeviceSettingObserver;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Ltj0/c0;", "rumTrackable", "provideDatadogCustomAttributesTracker", "(Landroid/content/Context;Landroid/net/ConnectivityManager;Ltj0/c0;)Lcom/expedia/bookings/metrics/CustomAttributesTracker;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MetricsModule {
    public static final int $stable = 0;

    @NotNull
    public static final MetricsModule INSTANCE = new MetricsModule();

    private MetricsModule() {
    }

    @NotNull
    public final CustomAttributesTracker provideDatadogCustomAttributesTracker(@NotNull Context context, @NotNull ConnectivityManager connectivityManager, @NotNull InterfaceC72640c0 rumTrackable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        return new CustomAttributesTracker(context, connectivityManager, rumTrackable);
    }

    @NotNull
    public final DatadogInitializer provideDatadogInitializer(@NotNull BuildConfigProvider buildConfigProvider, @NotNull Context context, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull EndpointProviderInterface endpointProviderInterface, @NotNull CustomAttributesTracker customAttributesTracker, @NotNull PrivacyTrackingConfig privacyTrackingConfig, @NotNull InterfaceC84103o0 customCoroutineScope, @NotNull SystemEventLogger systemEventLogger, @NotNull SystemPropertyReader systemPropertyReader) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(customAttributesTracker, "customAttributesTracker");
        Intrinsics.checkNotNullParameter(privacyTrackingConfig, "privacyTrackingConfig");
        Intrinsics.checkNotNullParameter(customCoroutineScope, "customCoroutineScope");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(systemPropertyReader, "systemPropertyReader");
        return new DatadogInitializer(buildConfigProvider, context, deviceUserAgentIdProvider, endpointProviderInterface, customAttributesTracker, new DatadogPrivacyTrackingStateObserver(privacyTrackingConfig, customCoroutineScope), systemEventLogger, systemPropertyReader);
    }

    @NotNull
    public final DeviceSettingObserver provideDeviceSettingObserver(@NotNull Context context, @NotNull BroadCastReceiverUtil receiverUtil, @NotNull CustomAttributesTracker customAttributesTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiverUtil, "receiverUtil");
        Intrinsics.checkNotNullParameter(customAttributesTracker, "customAttributesTracker");
        return new DeviceSettingObserver(context, receiverUtil, customAttributesTracker);
    }
}
