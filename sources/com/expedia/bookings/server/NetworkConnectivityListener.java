package com.expedia.bookings.server;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.startup.EntryPoint;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.utils.BroadCastReceiverUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkConnectivityListener.kt */
@Metadata(m122959d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u000f\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/server/NetworkConnectivityListener;", "", "networkConnectivityDispatcher", "Lcom/expedia/bookings/server/NetworkConnectivityDispatcher;", "networkConnectivity", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "context", "Landroid/content/Context;", "receiverUtil", "Lcom/expedia/bookings/utils/BroadCastReceiverUtil;", "entryPointTracker", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "<init>", "(Lcom/expedia/bookings/server/NetworkConnectivityDispatcher;Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;Landroid/content/Context;Lcom/expedia/bookings/utils/BroadCastReceiverUtil;Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;)V", "broadcastReceiver", "com/expedia/bookings/server/NetworkConnectivityListener$broadcastReceiver$1", "Lcom/expedia/bookings/server/NetworkConnectivityListener$broadcastReceiver$1;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NetworkConnectivityListener {
    public static final int $stable = 8;

    @NotNull
    private final NetworkConnectivityListener$broadcastReceiver$1 broadcastReceiver;

    @NotNull
    private final EntryPointTracker entryPointTracker;

    @NotNull
    private final NetworkConnectivity networkConnectivity;

    @NotNull
    private final NetworkConnectivityDispatcher networkConnectivityDispatcher;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.BroadcastReceiver, com.expedia.bookings.server.NetworkConnectivityListener$broadcastReceiver$1] */
    public NetworkConnectivityListener(@NotNull NetworkConnectivityDispatcher networkConnectivityDispatcher, @NotNull NetworkConnectivity networkConnectivity, @NotNull Context context, @NotNull BroadCastReceiverUtil receiverUtil, @NotNull EntryPointTracker entryPointTracker) {
        Intrinsics.checkNotNullParameter(networkConnectivityDispatcher, "networkConnectivityDispatcher");
        Intrinsics.checkNotNullParameter(networkConnectivity, "networkConnectivity");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiverUtil, "receiverUtil");
        Intrinsics.checkNotNullParameter(entryPointTracker, "entryPointTracker");
        this.networkConnectivityDispatcher = networkConnectivityDispatcher;
        this.networkConnectivity = networkConnectivity;
        this.entryPointTracker = entryPointTracker;
        ?? r24 = new BroadcastReceiver() { // from class: com.expedia.bookings.server.NetworkConnectivityListener$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                EntryPointTracker entryPointTracker2 = this.this$0.entryPointTracker;
                String simpleName = this.this$0.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                entryPointTracker2.record(new EntryPoint.BroadcastReceiver(simpleName, intent));
                this.this$0.networkConnectivityDispatcher.networkConnectivityChange(this.this$0.networkConnectivity.hasInternetCapability());
            }
        };
        this.broadcastReceiver = r24;
        receiverUtil.registerReceiver(context, r24, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), 4);
    }
}
