package com.expedia.bookings.dagger;

import android.content.IntentFilter;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.androidcommon.receiver.TcfBroadcastReceiver;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: BroadcastReceiverModule.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/dagger/BroadcastReceiverModule;", "", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "manager", "Lxv3/o0;", "scope", "Lcom/expedia/bookings/androidcommon/receiver/TcfBroadcastReceiver;", "provideBroadcastReceiver", "(Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;Lxv3/o0;)Lcom/expedia/bookings/androidcommon/receiver/TcfBroadcastReceiver;", "Landroid/content/IntentFilter;", "provideTcfIntentFilter", "()Landroid/content/IntentFilter;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BroadcastReceiverModule {
    public static final int $stable = 0;

    @NotNull
    public static final BroadcastReceiverModule INSTANCE = new BroadcastReceiverModule();

    private BroadcastReceiverModule() {
    }

    @NotNull
    public final TcfBroadcastReceiver provideBroadcastReceiver(@NotNull GdprConsentManager manager, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        TcfBroadcastReceiver tcfBroadcastReceiver = new TcfBroadcastReceiver();
        tcfBroadcastReceiver.setGdprConsentManager(manager);
        tcfBroadcastReceiver.setCoroutineScope(scope);
        return tcfBroadcastReceiver;
    }

    @NotNull
    public final IntentFilter provideTcfIntentFilter() {
        return new IntentFilter(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
    }
}
