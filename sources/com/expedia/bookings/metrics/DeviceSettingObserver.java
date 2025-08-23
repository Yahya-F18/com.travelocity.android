package com.expedia.bookings.metrics;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.receiver.BaseReceiver;
import com.expedia.bookings.utils.BroadCastReceiverUtil;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceSettingObserver.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/metrics/DeviceSettingObserver;", "Landroidx/lifecycle/u;", "Lcom/expedia/bookings/androidcommon/receiver/BaseReceiver;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/utils/BroadCastReceiverUtil;", "receiverUtil", "Lcom/expedia/bookings/metrics/CustomAttributesTracker;", "customAttributesTracker", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/utils/BroadCastReceiverUtil;Lcom/expedia/bookings/metrics/CustomAttributesTracker;)V", "Landroid/content/Intent;", CancelUrlParams.intent, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "Landroid/content/Context;", "Lcom/expedia/bookings/utils/BroadCastReceiverUtil;", "Lcom/expedia/bookings/metrics/CustomAttributesTracker;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeviceSettingObserver extends BaseReceiver implements InterfaceC4139u {

    @NotNull
    public static final String ON_CONFIGURATION_CHANGED = "com.expedia.bookings.ON_CONFIGURATION_CHANGED";

    @NotNull
    private final Context context;

    @NotNull
    private final CustomAttributesTracker customAttributesTracker;

    @NotNull
    private final BroadCastReceiverUtil receiverUtil;
    public static final int $stable = 8;

    /* compiled from: DeviceSettingObserver.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC4126q.a.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DeviceSettingObserver(@NotNull Context context, @NotNull BroadCastReceiverUtil receiverUtil, @NotNull CustomAttributesTracker customAttributesTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiverUtil, "receiverUtil");
        Intrinsics.checkNotNullParameter(customAttributesTracker, "customAttributesTracker");
        this.context = context;
        this.receiverUtil = receiverUtil;
        this.customAttributesTracker = customAttributesTracker;
    }

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onReceive(context, intent);
        if (Intrinsics.m123810e(intent != null ? intent.getAction() : null, ON_CONFIGURATION_CHANGED)) {
            this.customAttributesTracker.trackDeviceSettingsCustomAttributes();
        }
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i14 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i14 == 1) {
            this.receiverUtil.registerReceiver(this.context, this, new IntentFilter(ON_CONFIGURATION_CHANGED), 2);
        } else if (i14 == 2) {
            this.customAttributesTracker.trackDeviceSettingsCustomAttributes();
        } else {
            if (i14 != 3) {
                return;
            }
            this.context.unregisterReceiver(this);
        }
    }
}
