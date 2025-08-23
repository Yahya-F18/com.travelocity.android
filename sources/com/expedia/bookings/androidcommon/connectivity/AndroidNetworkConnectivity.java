package com.expedia.bookings.androidcommon.connectivity;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidNetworkConnectivity.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0017J\b\u0010\u000f\u001a\u00020\u000eH\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/connectivity/AndroidNetworkConnectivity;", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "connectivityManager", "Landroid/net/ConnectivityManager;", "systemServiceProvider", "Lcom/expedia/bookings/androidcommon/connectivity/SystemServiceProvider;", "permissionsCheckSource", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "<init>", "(Landroid/net/ConnectivityManager;Lcom/expedia/bookings/androidcommon/connectivity/SystemServiceProvider;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;)V", "hasInternetCapability", "", "isBackgroundDataRestricted", "connectionType", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectionType;", "getCellularConnectionDetail", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AndroidNetworkConnectivity implements NetworkConnectivity {
    public static final int $stable = 8;

    @NotNull
    private final ConnectivityManager connectivityManager;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    @NotNull
    private final SystemServiceProvider systemServiceProvider;

    public AndroidNetworkConnectivity(@NotNull ConnectivityManager connectivityManager, @NotNull SystemServiceProvider systemServiceProvider, @NotNull PermissionsCheckSource permissionsCheckSource) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(systemServiceProvider, "systemServiceProvider");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        this.connectivityManager = connectivityManager;
        this.systemServiceProvider = systemServiceProvider;
        this.permissionsCheckSource = permissionsCheckSource;
    }

    private final NetworkConnectionType getCellularConnectionDetail() {
        if (Build.VERSION.SDK_INT < 33 || !this.permissionsCheckSource.checkBasicReadPermission()) {
            return NetworkConnectionType.CELLULAR;
        }
        TelephonyManager telephonyManager = this.systemServiceProvider.getTelephonyManager();
        Integer numValueOf = telephonyManager != null ? Integer.valueOf(telephonyManager.getDataNetworkType()) : null;
        return ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 2) || ((numValueOf != null && numValueOf.intValue() == 4) || ((numValueOf != null && numValueOf.intValue() == 7) || ((numValueOf != null && numValueOf.intValue() == 11) || (numValueOf != null && numValueOf.intValue() == 16))))) ? NetworkConnectionType.CELLULAR2G : ((numValueOf != null && numValueOf.intValue() == 3) || (numValueOf != null && numValueOf.intValue() == 5) || ((numValueOf != null && numValueOf.intValue() == 6) || ((numValueOf != null && numValueOf.intValue() == 8) || ((numValueOf != null && numValueOf.intValue() == 9) || ((numValueOf != null && numValueOf.intValue() == 10) || ((numValueOf != null && numValueOf.intValue() == 12) || ((numValueOf != null && numValueOf.intValue() == 14) || ((numValueOf != null && numValueOf.intValue() == 15) || (numValueOf != null && numValueOf.intValue() == 17))))))))) ? NetworkConnectionType.CELLULAR3G : ((numValueOf != null && numValueOf.intValue() == 13) || (numValueOf != null && numValueOf.intValue() == 18) || (numValueOf != null && numValueOf.intValue() == 19)) ? NetworkConnectionType.CELLULAR4G : (numValueOf != null && numValueOf.intValue() == 20) ? NetworkConnectionType.CELLULAR5G : NetworkConnectionType.UNKNOWN;
    }

    @Override // com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity
    @NotNull
    public NetworkConnectionType connectionType() {
        Network activeNetwork = this.connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return NetworkConnectionType.NONE;
        }
        NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(activeNetwork);
        return networkCapabilities == null ? NetworkConnectionType.NONE : networkCapabilities.hasTransport(0) ? getCellularConnectionDetail() : networkCapabilities.hasTransport(1) ? NetworkConnectionType.WIFI : networkCapabilities.hasTransport(2) ? NetworkConnectionType.BLUETOOTH : networkCapabilities.hasTransport(3) ? NetworkConnectionType.ETHERNET : networkCapabilities.hasTransport(4) ? NetworkConnectionType.VPN : NetworkConnectionType.OTHER;
    }

    @Override // com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity
    public boolean hasInternetCapability() {
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = this.connectivityManager.getActiveNetwork();
        return activeNetwork != null && (networkCapabilities = this.connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
    }

    @Override // com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity
    public boolean isBackgroundDataRestricted() {
        return this.connectivityManager.getRestrictBackgroundStatus() == 3;
    }
}
