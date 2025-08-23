package com.expedia.bookings.metrics;

import af0.C0755b;
import af0.EnumC0756c;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import bi0.C6593a;
import bi0.C6594b;
import bi0.TraceConfiguration;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.SystemPropertyReader;
import com.expedia.p125lx.common.MapConstants;
import if0.Configuration;
import io.opentracing.util.GlobalTracer;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41404j;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xh0.C82982l;
import xh0.InterfaceC82979i;
import zg0.C87223b;
import zg0.RumConfiguration;

/* compiled from: DatadogInitializer.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cBI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/metrics/DatadogInitializer;", "", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "context", "Landroid/content/Context;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "endpointProviderInterface", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "customAttributesTracker", "Lcom/expedia/bookings/metrics/CustomAttributesTracker;", "datadogPrivacyTrackingStateObserver", "Lcom/expedia/bookings/metrics/DatadogPrivacyTrackingStateObserver;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemPropertyReader", "Lcom/expedia/bookings/utils/SystemPropertyReader;", "<init>", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/metrics/CustomAttributesTracker;Lcom/expedia/bookings/metrics/DatadogPrivacyTrackingStateObserver;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/utils/SystemPropertyReader;)V", "datadogConfig", "Lcom/expedia/bookings/metrics/DatadogInitializer$DatadogConfig;", "initializeDatadog", "", "initSdk", "enableRum", "enableTracing", "trackCustomAttributes", "DatadogConfig", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class DatadogInitializer {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final CustomAttributesTracker customAttributesTracker;

    @NotNull
    private final DatadogConfig datadogConfig;

    @NotNull
    private final DatadogPrivacyTrackingStateObserver datadogPrivacyTrackingStateObserver;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final EndpointProviderInterface endpointProviderInterface;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: DatadogInitializer.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/metrics/DatadogInitializer$DatadogConfig;", "", "context", "Landroid/content/Context;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "systemPropertyReader", "Lcom/expedia/bookings/utils/SystemPropertyReader;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/utils/SystemPropertyReader;)V", "appId", "", "getAppId", "()Ljava/lang/String;", "clientToken", "getClientToken", "variant", "getVariant", "testEnvProperty", "environment", "getEnvironment", "sampleRate", "", "getSampleRate", "()D", "traceSampleRate", "getTraceSampleRate", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DatadogConfig {
        public static final int $stable = 0;

        @NotNull
        private final String appId;

        @NotNull
        private final String clientToken;

        @NotNull
        private final String environment;
        private final double sampleRate;
        private final String testEnvProperty;
        private final double traceSampleRate;

        @NotNull
        private final String variant;

        public DatadogConfig(@NotNull Context context, @NotNull BuildConfigProvider buildConfigProvider, @NotNull SystemPropertyReader systemPropertyReader) {
            double dM123977o;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
            Intrinsics.checkNotNullParameter(systemPropertyReader, "systemPropertyReader");
            String string = context.getString(C9869R.string.datadog_app_id);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.appId = string;
            String string2 = context.getString(C9869R.string.datadog_client_token);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.clientToken = string2;
            this.variant = buildConfigProvider.getFlavor();
            String property = systemPropertyReader.readProperty("debug.test.env");
            this.testEnvProperty = property;
            this.environment = (property == null || StringsKt.m130339n0(property)) ? buildConfigProvider.getIsDebug() ? "lab" : "prod" : property;
            double dM123977o2 = MapConstants.DEFAULT_COORDINATE;
            if (property == null || StringsKt.m130339n0(property)) {
                String string3 = context.getString(C9869R.string.datadog_sampling_rate);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                Double dM130396m = C41404j.m130396m(string3);
                dM123977o = dM130396m != null ? C41123b.m123977o(dM130396m.doubleValue(), MapConstants.DEFAULT_COORDINATE, 100.0d) : 0.0d;
            } else {
                dM123977o = 100.0d;
            }
            this.sampleRate = dM123977o;
            if (property == null || StringsKt.m130339n0(property)) {
                String string4 = context.getString(C9869R.string.datadog_traces_sampling_rate);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                Double dM130396m2 = C41404j.m130396m(string4);
                if (dM130396m2 != null) {
                    dM123977o2 = C41123b.m123977o(dM130396m2.doubleValue(), MapConstants.DEFAULT_COORDINATE, 100.0d);
                }
            } else {
                dM123977o2 = 100.0d;
            }
            this.traceSampleRate = dM123977o2;
        }

        @NotNull
        public final String getAppId() {
            return this.appId;
        }

        @NotNull
        public final String getClientToken() {
            return this.clientToken;
        }

        @NotNull
        public final String getEnvironment() {
            return this.environment;
        }

        public final double getSampleRate() {
            return this.sampleRate;
        }

        public final double getTraceSampleRate() {
            return this.traceSampleRate;
        }

        @NotNull
        public final String getVariant() {
            return this.variant;
        }
    }

    public DatadogInitializer(@NotNull BuildConfigProvider buildConfigProvider, @NotNull Context context, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull EndpointProviderInterface endpointProviderInterface, @NotNull CustomAttributesTracker customAttributesTracker, @NotNull DatadogPrivacyTrackingStateObserver datadogPrivacyTrackingStateObserver, @NotNull SystemEventLogger systemEventLogger, @NotNull SystemPropertyReader systemPropertyReader) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(customAttributesTracker, "customAttributesTracker");
        Intrinsics.checkNotNullParameter(datadogPrivacyTrackingStateObserver, "datadogPrivacyTrackingStateObserver");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(systemPropertyReader, "systemPropertyReader");
        this.buildConfigProvider = buildConfigProvider;
        this.context = context;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.endpointProviderInterface = endpointProviderInterface;
        this.customAttributesTracker = customAttributesTracker;
        this.datadogPrivacyTrackingStateObserver = datadogPrivacyTrackingStateObserver;
        this.systemEventLogger = systemEventLogger;
        this.datadogConfig = new DatadogConfig(context, buildConfigProvider, systemPropertyReader);
    }

    private final void enableRum() {
        C87223b.m274020c(RumConfiguration.a.m274026i(RumConfiguration.a.m274025f(new RumConfiguration.a(this.datadogConfig.getAppId()).m274028b((float) this.datadogConfig.getSampleRate()).m274034j(new C82982l(true, new InterfaceC82979i<Activity>() { // from class: com.expedia.bookings.metrics.DatadogInitializer$enableRum$rumConfig$1
            @Override // xh0.InterfaceC82979i
            public boolean accept(Activity component) {
                Intrinsics.checkNotNullParameter(component, "component");
                return true;
            }

            @Override // xh0.InterfaceC82979i
            public String getViewName(Activity component) {
                Intrinsics.checkNotNullParameter(component, "component");
                return component.getClass().getSimpleName();
            }
        }, new InterfaceC82979i<Fragment>() { // from class: com.expedia.bookings.metrics.DatadogInitializer$enableRum$rumConfig$2
            @Override // xh0.InterfaceC82979i
            public boolean accept(Fragment component) {
                Intrinsics.checkNotNullParameter(component, "component");
                return !Intrinsics.m123810e(component.getClass().getName(), "androidx.navigation.fragment.NavHostFragment");
            }

            @Override // xh0.InterfaceC82979i
            public String getViewName(Fragment component) {
                Intrinsics.checkNotNullParameter(component, "component");
                return component.getClass().getSimpleName();
            }
        }, null, 8, null)).m274030d(true), 0L, 1, null).m274029c(false), null, null, 3, null).m274032g(true).m274027a(), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void enableTracing() {
        C6594b.m28653b(new TraceConfiguration.a().m28657a(), null, 2, null);
        GlobalTracer.m105271b(new C6593a.b(null, 1, 0 == true ? 1 : 0).m28650f(this.datadogConfig.getTraceSampleRate()).m28649e(true).m28645a());
    }

    private final void initSdk() {
        C0755b.m2490d(this.context, new Configuration.a(this.datadogConfig.getClientToken(), this.datadogConfig.getEnvironment(), this.datadogConfig.getVariant(), null, 8, null).m101875b(true).m101877d(EnumC0756c.US1).m101876c(C41062e.m123518e(this.endpointProviderInterface.getDomainUrl())).m101874a(), DatadogPrivacyTrackingStateObserverKt.convertPrivacyTrackingStateToTrackingConsent(this.datadogPrivacyTrackingStateObserver.getPrivacyTrackingState()));
        C0755b.m2495i(this.deviceUserAgentIdProvider.getDuaid(), null, null, null, null, 30, null);
    }

    private final void trackCustomAttributes() {
        this.customAttributesTracker.trackDeviceSettingsCustomAttributes();
        this.customAttributesTracker.trackApplicationInfoCustomAttributes();
    }

    public final void initializeDatadog() {
        C78546a.Companion companion = C78546a.INSTANCE;
        String simpleName = DatadogInitializer.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        companion.m246645k(simpleName).mo246641g("Initializing Datadog", new Object[0]);
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, DatadogInfoSystemEvent.INSTANCE, C41077t.m123594n(TuplesKt.m122991a("sessionSampleRate", String.valueOf(this.datadogConfig.getSampleRate())), TuplesKt.m122991a("tracesSampleRate", String.valueOf(this.datadogConfig.getTraceSampleRate()))), null, 4, null);
        if (this.buildConfigProvider.getIsDebug()) {
            C0755b.m2496j(3);
        }
        try {
            boolean z14 = (!C0755b.m2493g(null, 1, null)) & (!StringsKt.m130339n0(this.datadogConfig.getAppId())) & (!StringsKt.m130339n0(this.datadogConfig.getClientToken()));
            Boolean boolValueOf = Boolean.valueOf(z14);
            if (!z14) {
                boolValueOf = null;
            }
            if (boolValueOf == null) {
                String simpleName2 = DatadogInitializer.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                companion.m246645k(simpleName2).mo246641g("Datadog already initialized or missing configuration", new Object[0]);
                return;
            }
            initSdk();
            enableRum();
            enableTracing();
            trackCustomAttributes();
            if (C0755b.m2493g(null, 1, null)) {
                String simpleName3 = DatadogInitializer.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                companion.m246645k(simpleName3).mo246641g("Datadog initialized", new Object[0]);
            } else {
                String simpleName4 = DatadogInitializer.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
                companion.m246645k(simpleName4).mo246638c("Datadog failed to initialize", new Object[0]);
            }
        } catch (Exception e14) {
            C78546a.Companion companion2 = C78546a.INSTANCE;
            String simpleName5 = DatadogInitializer.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
            companion2.m246645k(simpleName5).mo246640e(e14, "Failed to initialize Datadog", new Object[0]);
            SystemEventLogger systemEventLogger = this.systemEventLogger;
            DatadogErrorSystemEvent datadogErrorSystemEvent = DatadogErrorSystemEvent.INSTANCE;
            String message = e14.getMessage();
            if (message == null) {
                message = "";
            }
            systemEventLogger.log(datadogErrorSystemEvent, C41076s.m123584f(TuplesKt.m122991a("error", message)), e14);
        }
    }
}
