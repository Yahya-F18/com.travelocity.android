package com.datadog.android.core.internal.system;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import bf0.InterfaceC6448a;
import cg0.InterfaceC8160i;
import com.datadog.android.core.internal.receiver.ThreadSafeReceiver;
import com.datadog.android.core.internal.system.SystemInfo;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BroadcastReceiverSystemInfoProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m122960d2 = {"Lcom/datadog/android/core/internal/system/BroadcastReceiverSystemInfoProvider;", "Lcom/datadog/android/core/internal/receiver/ThreadSafeReceiver;", "Lcg0/i;", "Lbf0/a;", "internalLogger", "<init>", "(Lbf0/a;)V", "Landroid/content/Context;", "context", "", "action", "", "registerIntentFilter", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/content/Intent;", CancelUrlParams.intent, "handleBatteryIntent", "(Landroid/content/Intent;)V", "handlePowerSaveIntent", "(Landroid/content/Context;)V", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "register", "unregister", "Lcom/datadog/android/core/internal/system/a;", "getLatestSystemInfo", "()Lcom/datadog/android/core/internal/system/a;", "Lbf0/a;", "systemInfo", "Lcom/datadog/android/core/internal/system/a;", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes17.dex */
public final class BroadcastReceiverSystemInfoProvider extends ThreadSafeReceiver implements InterfaceC8160i {
    private static final int BATTERY_LEVEL_UNKNOWN = -1;
    private static final int BATTERY_UNPLUGGED = -1;
    private static final int DEFAULT_BATTERY_SCALE = 100;

    @NotNull
    private static final String ERROR_HANDLING_BROADCAST_INTENT = "Error handling system info broadcast intent.";

    @NotNull
    private final InterfaceC6448a internalLogger;

    @NotNull
    private SystemInfo systemInfo;

    @NotNull
    private static final Set<SystemInfo.a> batteryFullOrChargingStatus = C41081x.m123634j(SystemInfo.a.CHARGING, SystemInfo.a.FULL);

    @NotNull
    private static final Set<Integer> PLUGGED_IN_STATUS_VALUES = C41081x.m123634j(1, 4, 2);

    /* compiled from: BroadcastReceiverSystemInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: com.datadog.android.core.internal.system.BroadcastReceiverSystemInfoProvider$b */
    public static final class C8851b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f44256d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8851b(String str) {
            super(0);
            this.f44256d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Received unknown broadcast intent: [" + this.f44256d + "]";
        }
    }

    /* compiled from: BroadcastReceiverSystemInfoProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: com.datadog.android.core.internal.system.BroadcastReceiverSystemInfoProvider$c */
    public static final class C8852c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final C8852c f44257d = new C8852c();

        public C8852c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return BroadcastReceiverSystemInfoProvider.ERROR_HANDLING_BROADCAST_INTENT;
        }
    }

    public BroadcastReceiverSystemInfoProvider(@NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.internalLogger = internalLogger;
        this.systemInfo = new SystemInfo(false, 0, false, false, 15, null);
    }

    private final void handleBatteryIntent(Intent intent) {
        boolean z14 = true;
        int intExtra = intent.getIntExtra("status", 1);
        int intExtra2 = intent.getIntExtra(BranchConstants.BRANCH_EVENT_LEVEL, -1);
        int intExtra3 = intent.getIntExtra("scale", 100);
        int intExtra4 = intent.getIntExtra("plugged", -1);
        SystemInfo.a aVarM35485a = SystemInfo.a.INSTANCE.m35485a(intExtra);
        boolean booleanExtra = intent.getBooleanExtra("present", true);
        int iM114355d = C38171b.m114355d((intExtra2 * 100.0f) / intExtra3);
        if (!PLUGGED_IN_STATUS_VALUES.contains(Integer.valueOf(intExtra4)) && booleanExtra) {
            z14 = false;
        }
        this.systemInfo = SystemInfo.m35478b(this.systemInfo, batteryFullOrChargingStatus.contains(aVarM35485a), iM114355d, false, z14, 4, null);
    }

    private final void handlePowerSaveIntent(Context context) {
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        this.systemInfo = SystemInfo.m35478b(this.systemInfo, false, 0, powerManager != null ? powerManager.isPowerSaveMode() : false, false, 11, null);
    }

    private final void registerIntentFilter(Context context, String action) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(action);
        Intent intentRegisterReceiver = registerReceiver(context, intentFilter);
        if (intentRegisterReceiver != null) {
            onReceive(context, intentRegisterReceiver);
        }
    }

    @Override // cg0.InterfaceC8160i
    @NotNull
    /* renamed from: getLatestSystemInfo, reason: from getter */
    public SystemInfo getSystemInfo() {
        return this.systemInfo;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, Intent intent) {
        String action;
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent != null) {
            try {
                action = intent.getAction();
            } catch (RuntimeException e14) {
                InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), C8852c.f44257d, e14, false, null, 48, null);
                return;
            }
        } else {
            action = null;
        }
        if (Intrinsics.m123810e(action, "android.intent.action.BATTERY_CHANGED")) {
            handleBatteryIntent(intent);
        } else if (Intrinsics.m123810e(action, "android.os.action.POWER_SAVE_MODE_CHANGED")) {
            handlePowerSaveIntent(context);
        } else {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.DEBUG, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new C8851b(action), null, false, null, 56, null);
        }
    }

    @Override // cg0.InterfaceC8160i
    @SuppressLint({"InlinedApi"})
    public void register(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        registerIntentFilter(context, "android.intent.action.BATTERY_CHANGED");
        registerIntentFilter(context, "android.os.action.POWER_SAVE_MODE_CHANGED");
    }

    @Override // cg0.InterfaceC8160i
    public void unregister(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        unregisterReceiver(context);
    }
}
