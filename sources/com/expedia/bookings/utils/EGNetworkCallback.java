package com.expedia.bookings.utils;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGNetworkCallback.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/utils/EGNetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkStatusObserver", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusObserver;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusObserver;)V", "onLost", "", "network", "Landroid/net/Network;", "onUnavailable", "onAvailable", "onCapabilitiesChanged", "networkCapabilities", "Landroid/net/NetworkCapabilities;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EGNetworkCallback extends ConnectivityManager.NetworkCallback {
    public static final int $stable = 8;

    @NotNull
    private final EGNetworkStatusObserver networkStatusObserver;

    public EGNetworkCallback(@NotNull EGNetworkStatusObserver networkStatusObserver) {
        Intrinsics.checkNotNullParameter(networkStatusObserver, "networkStatusObserver");
        this.networkStatusObserver = networkStatusObserver;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(@NotNull Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        this.networkStatusObserver.onAvailable();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        this.networkStatusObserver.setIsOnline(networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(@NotNull Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        this.networkStatusObserver.onLost();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        this.networkStatusObserver.onUnavailable();
    }
}
