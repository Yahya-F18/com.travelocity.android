package com.expedia.performance.trace;

import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectionType;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.process.ProcessImportanceProvider;
import com.expedia.bookings.androidcommon.startup.AppLaunchType;
import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import com.expedia.bookings.androidcommon.startup.AppStartupStateTracker;
import com.expedia.bookings.androidcommon.startup.EntryPoint;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.platformfeatures.startup.AppStartupConstants;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BexTraceMetadata.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010\u0017\u001a\u00020\u0014H\u0017J\f\u0010\u0018\u001a\u00020\u0014*\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\u000e\u0010\u001b\u001a\u00020\u0014*\u0004\u0018\u00010\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/performance/trace/BexTraceMetadataImpl;", "Lcom/expedia/performance/trace/BexTraceMetadata;", "appLaunchTypeEvaluator", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", "androidNetworkConnectivity", "Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "appStartupStateTracker", "Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;", "entryPointTracker", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "clock", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "processImportanceProvider", "Lcom/expedia/bookings/androidcommon/process/ProcessImportanceProvider;", "permissionsCheckSource", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;Lcom/expedia/bookings/androidcommon/startup/AppStartupStateTracker;Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;Lcom/expedia/bookings/androidcommon/BexSystemClock;Lcom/expedia/bookings/androidcommon/process/ProcessImportanceProvider;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;)V", "allowlistedMetrics", "", "", "getLaunchMetadata", "", "metricName", "toLowercaseString", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectionType;", "getFormattedLaunchType", "type", "Lcom/expedia/bookings/androidcommon/startup/EntryPoint;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class BexTraceMetadataImpl implements BexTraceMetadata {

    @NotNull
    private final Set<String> allowlistedMetrics;

    @NotNull
    private final AndroidNetworkConnectivity androidNetworkConnectivity;

    @NotNull
    private final AppLaunchTypeEvaluator appLaunchTypeEvaluator;

    @NotNull
    private final AppStartupStateTracker appStartupStateTracker;

    @NotNull
    private final BexSystemClock clock;

    @NotNull
    private final EntryPointTracker entryPointTracker;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    @NotNull
    private final ProcessImportanceProvider processImportanceProvider;

    /* compiled from: BexTraceMetadata.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[NetworkConnectionType.values().length];
            try {
                iArr[NetworkConnectionType.CELLULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkConnectionType.WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkConnectionType.VPN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkConnectionType.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NetworkConnectionType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NetworkConnectionType.ETHERNET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NetworkConnectionType.BLUETOOTH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NetworkConnectionType.CELLULAR2G.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NetworkConnectionType.CELLULAR3G.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[NetworkConnectionType.CELLULAR4G.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[NetworkConnectionType.CELLULAR5G.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AppLaunchType.values().length];
            try {
                iArr2[AppLaunchType.FIRST_LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[AppLaunchType.VERSION_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[AppLaunchType.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public BexTraceMetadataImpl(@NotNull AppLaunchTypeEvaluator appLaunchTypeEvaluator, @NotNull AndroidNetworkConnectivity androidNetworkConnectivity, @NotNull AppStartupStateTracker appStartupStateTracker, @NotNull EntryPointTracker entryPointTracker, @NotNull BexSystemClock clock, @NotNull ProcessImportanceProvider processImportanceProvider, @NotNull PermissionsCheckSource permissionsCheckSource) {
        Intrinsics.checkNotNullParameter(appLaunchTypeEvaluator, "appLaunchTypeEvaluator");
        Intrinsics.checkNotNullParameter(androidNetworkConnectivity, "androidNetworkConnectivity");
        Intrinsics.checkNotNullParameter(appStartupStateTracker, "appStartupStateTracker");
        Intrinsics.checkNotNullParameter(entryPointTracker, "entryPointTracker");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(processImportanceProvider, "processImportanceProvider");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        this.appLaunchTypeEvaluator = appLaunchTypeEvaluator;
        this.androidNetworkConnectivity = androidNetworkConnectivity;
        this.appStartupStateTracker = appStartupStateTracker;
        this.entryPointTracker = entryPointTracker;
        this.clock = clock;
        this.processImportanceProvider = processImportanceProvider;
        this.permissionsCheckSource = permissionsCheckSource;
        this.allowlistedMetrics = C41081x.m123634j(AppStartupConstants.METRIC_NAME, AppStartupConstants.DEEPLINK_METRIC_NAME);
    }

    private final String getFormattedLaunchType() {
        int i14 = WhenMappings.$EnumSwitchMapping$1[this.appLaunchTypeEvaluator.getCurrentLaunchType().ordinal()];
        if (i14 == 1) {
            return "firstLaunch";
        }
        if (i14 == 2) {
            return "versionUpdate";
        }
        if (i14 == 3) {
            return "other";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String toLowercaseString(NetworkConnectionType networkConnectionType) {
        switch (WhenMappings.$EnumSwitchMapping$0[networkConnectionType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                String lowerCase = networkConnectionType.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return lowerCase;
            case 8:
                return "2G";
            case 9:
                return "3G";
            case 10:
                return "4G";
            case 11:
                return "5G";
            default:
                String lowerCase2 = "OTHER".toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return lowerCase2;
        }
    }

    private final String type(EntryPoint entryPoint) {
        if (entryPoint instanceof EntryPoint.Activity) {
            return "activity";
        }
        if (entryPoint instanceof EntryPoint.Service) {
            return "service";
        }
        if (entryPoint instanceof EntryPoint.BroadcastReceiver) {
            return "receiver";
        }
        if (entryPoint == null) {
            return "unknown";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.expedia.performance.trace.BexTraceMetadata
    @NotNull
    public Map<String, String> getLaunchMetadata(@NotNull String metricName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (!this.allowlistedMetrics.contains(metricName)) {
            return C41077t.m123590j();
        }
        Map mapM123581c = C41076s.m123581c();
        mapM123581c.put("launchScenario", getFormattedLaunchType());
        mapM123581c.put("connectionType", toLowercaseString(this.androidNetworkConnectivity.connectionType()));
        String strValueOf = String.valueOf(this.permissionsCheckSource.checkBasicReadPermission());
        Locale locale = Locale.ROOT;
        String lowerCase = strValueOf.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        mapM123581c.put("readBasicPhoneStateGranted", lowerCase);
        String lowerCase2 = this.appStartupStateTracker.getAppStartupState().name().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        mapM123581c.put("launchState", lowerCase2);
        String lowerCase3 = this.entryPointTracker.getLaunchMethod().getMethod().name().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        mapM123581c.put("launchMethod", lowerCase3);
        mapM123581c.put("entryPointType", type(this.entryPointTracker.getEntryPoint()));
        EntryPoint entryPoint = this.entryPointTracker.getEntryPoint();
        if (entryPoint != null) {
            mapM123581c.put("entryPointClass", entryPoint.getName());
        }
        mapM123581c.put("processImportance", this.processImportanceProvider.getImportance().getSimpleName());
        String strippedUri = this.entryPointTracker.getLaunchMethod().getStrippedUri();
        if (strippedUri != null) {
            mapM123581c.put("launchUrl", strippedUri);
        }
        if (this.clock.startupTime() != null) {
            mapM123581c.put("startTimeSinceLaunch", String.valueOf((this.clock.uptimeMillis() - r0.mo53284d()) / 1000.0d));
        }
        return C41076s.m123580b(mapM123581c);
    }
}
