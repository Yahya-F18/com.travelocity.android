package com.datadog.android.core.internal.net.info;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import cf0.NetworkInfo;
import cg0.InterfaceC8154c;
import com.datadog.android.core.internal.receiver.ThreadSafeReceiver;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import tf0.InterfaceC72510c;
import uf0.InterfaceC75584i;

/* compiled from: BroadcastReceiverNetworkInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0001\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001)B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R$\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00048\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, m122960d2 = {"Lcom/datadog/android/core/internal/net/info/BroadcastReceiverNetworkInfoProvider;", "Lcom/datadog/android/core/internal/receiver/ThreadSafeReceiver;", "Ltf0/c;", "Luf0/i;", "Lcf0/d;", "dataWriter", "Lcg0/c;", "buildSdkVersionProvider", "<init>", "(Luf0/i;Lcg0/c;)V", "Landroid/content/Context;", "context", "Landroid/net/NetworkInfo;", "activeNetworkInfo", "buildNetworkInfo", "(Landroid/content/Context;Landroid/net/NetworkInfo;)Lcf0/d;", "", "subtype", "buildMobileNetworkInfo", "(Landroid/content/Context;I)Lcf0/d;", "", "getCellularTechnology", "(I)Ljava/lang/String;", "Landroid/content/Intent;", CancelUrlParams.intent, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "register", "(Landroid/content/Context;)V", "unregister", "getLatestNetworkInfo", "()Lcf0/d;", "Luf0/i;", "Lcg0/c;", "value", "networkInfo", "Lcf0/d;", "setNetworkInfo", "(Lcf0/d;)V", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SuppressLint({"InlinedApi"})
/* loaded from: classes17.dex */
public final class BroadcastReceiverNetworkInfoProvider extends ThreadSafeReceiver implements InterfaceC72510c {
    public static final int NETWORK_TYPE_LTE_CA = 19;

    @NotNull
    private static final String UNKNOWN_CARRIER_NAME = "Unknown Carrier Name";

    @NotNull
    private final InterfaceC8154c buildSdkVersionProvider;

    @NotNull
    private final InterfaceC75584i<NetworkInfo> dataWriter;

    @NotNull
    private NetworkInfo networkInfo;

    @NotNull
    private static final Set<Integer> knownMobileTypes = C41081x.m123634j(0, 4, 5, 2, 3);

    @NotNull
    private static final Set<Integer> known2GSubtypes = C41081x.m123634j(1, 2, 4, 7, 11, 16);

    @NotNull
    private static final Set<Integer> known3GSubtypes = C41081x.m123634j(3, 5, 6, 8, 9, 10, 12, 14, 15, 17);

    @NotNull
    private static final Set<Integer> known4GSubtypes = C41081x.m123634j(13, 18, 19);

    @NotNull
    private static final Set<Integer> known5GSubtypes = C41080w.m123628d(20);

    public /* synthetic */ BroadcastReceiverNetworkInfoProvider(InterfaceC75584i interfaceC75584i, InterfaceC8154c interfaceC8154c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC75584i, (i14 & 2) != 0 ? InterfaceC8154c.INSTANCE.m33467a() : interfaceC8154c);
    }

    private final NetworkInfo buildMobileNetworkInfo(Context context, int subtype) {
        CharSequence simCarrierIdName;
        NetworkInfo.b bVar = known2GSubtypes.contains(Integer.valueOf(subtype)) ? NetworkInfo.b.NETWORK_2G : known3GSubtypes.contains(Integer.valueOf(subtype)) ? NetworkInfo.b.NETWORK_3G : known4GSubtypes.contains(Integer.valueOf(subtype)) ? NetworkInfo.b.NETWORK_4G : known5GSubtypes.contains(Integer.valueOf(subtype)) ? NetworkInfo.b.NETWORK_5G : NetworkInfo.b.NETWORK_MOBILE_OTHER;
        String cellularTechnology = getCellularTechnology(subtype);
        if (this.buildSdkVersionProvider.getVersion() < 28) {
            return new NetworkInfo(bVar, null, null, null, null, null, cellularTechnology, 62, null);
        }
        Object systemService = context.getSystemService(ULScreensKt.PHONE);
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null || (simCarrierIdName = telephonyManager.getSimCarrierIdName()) == null) {
            simCarrierIdName = UNKNOWN_CARRIER_NAME;
        }
        return new NetworkInfo(bVar, simCarrierIdName.toString(), telephonyManager != null ? Long.valueOf(telephonyManager.getSimCarrierId()) : null, null, null, null, cellularTechnology, 56, null);
    }

    private final NetworkInfo buildNetworkInfo(Context context, android.net.NetworkInfo activeNetworkInfo) {
        return (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) ? new NetworkInfo(NetworkInfo.b.NETWORK_NOT_CONNECTED, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null) : activeNetworkInfo.getType() == 1 ? new NetworkInfo(NetworkInfo.b.NETWORK_WIFI, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null) : activeNetworkInfo.getType() == 9 ? new NetworkInfo(NetworkInfo.b.NETWORK_ETHERNET, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null) : knownMobileTypes.contains(Integer.valueOf(activeNetworkInfo.getType())) ? buildMobileNetworkInfo(context, activeNetworkInfo.getSubtype()) : new NetworkInfo(NetworkInfo.b.NETWORK_OTHER, null, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    private final String getCellularTechnology(int subtype) {
        switch (subtype) {
            case 1:
                return "GPRS";
            case 2:
                return "Edge";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "CDMAEVDORev0";
            case 6:
                return "CDMAEVDORevA";
            case 7:
                return "CDMA1x";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "iDen";
            case 12:
                return "CDMAEVDORevB";
            case 13:
                return "LTE";
            case 14:
                return "eHRPD";
            case 15:
                return "HSPA+";
            case 16:
                return "GSM";
            case 17:
                return "TD_SCDMA";
            case 18:
                return "IWLAN";
            case 19:
                return "LTE_CA";
            case 20:
                return "New Radio";
            default:
                return null;
        }
    }

    private final void setNetworkInfo(NetworkInfo networkInfo) {
        this.networkInfo = networkInfo;
        this.dataWriter.mo236870a(networkInfo);
    }

    @Override // tf0.InterfaceC72510c
    @NotNull
    /* renamed from: getLatestNetworkInfo, reason: from getter */
    public NetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        setNetworkInfo(buildNetworkInfo(context, connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null));
    }

    @Override // tf0.InterfaceC72510c
    public void register(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        onReceive(context, registerReceiver(context, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE")));
    }

    @Override // tf0.InterfaceC72510c
    public void unregister(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        unregisterReceiver(context);
    }

    public BroadcastReceiverNetworkInfoProvider(@NotNull InterfaceC75584i<NetworkInfo> dataWriter, @NotNull InterfaceC8154c buildSdkVersionProvider) {
        Intrinsics.checkNotNullParameter(dataWriter, "dataWriter");
        Intrinsics.checkNotNullParameter(buildSdkVersionProvider, "buildSdkVersionProvider");
        this.dataWriter = dataWriter;
        this.buildSdkVersionProvider = buildSdkVersionProvider;
        this.networkInfo = new NetworkInfo(null, null, null, null, null, null, null, 127, null);
    }
}
