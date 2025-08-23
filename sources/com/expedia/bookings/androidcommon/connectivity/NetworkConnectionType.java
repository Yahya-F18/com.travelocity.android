package com.expedia.bookings.androidcommon.connectivity;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NetworkConnectivity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectionType;", "", "<init>", "(Ljava/lang/String;I)V", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "CELLULAR", "WIFI", "BLUETOOTH", "ETHERNET", "VPN", "OTHER", "CELLULAR2G", "CELLULAR3G", "CELLULAR4G", "CELLULAR5G", "UNKNOWN", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NetworkConnectionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NetworkConnectionType[] $VALUES;
    public static final NetworkConnectionType NONE = new NetworkConnectionType(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);
    public static final NetworkConnectionType CELLULAR = new NetworkConnectionType("CELLULAR", 1);
    public static final NetworkConnectionType WIFI = new NetworkConnectionType("WIFI", 2);
    public static final NetworkConnectionType BLUETOOTH = new NetworkConnectionType("BLUETOOTH", 3);
    public static final NetworkConnectionType ETHERNET = new NetworkConnectionType("ETHERNET", 4);
    public static final NetworkConnectionType VPN = new NetworkConnectionType("VPN", 5);
    public static final NetworkConnectionType OTHER = new NetworkConnectionType("OTHER", 6);
    public static final NetworkConnectionType CELLULAR2G = new NetworkConnectionType("CELLULAR2G", 7);
    public static final NetworkConnectionType CELLULAR3G = new NetworkConnectionType("CELLULAR3G", 8);
    public static final NetworkConnectionType CELLULAR4G = new NetworkConnectionType("CELLULAR4G", 9);
    public static final NetworkConnectionType CELLULAR5G = new NetworkConnectionType("CELLULAR5G", 10);
    public static final NetworkConnectionType UNKNOWN = new NetworkConnectionType("UNKNOWN", 11);

    private static final /* synthetic */ NetworkConnectionType[] $values() {
        return new NetworkConnectionType[]{NONE, CELLULAR, WIFI, BLUETOOTH, ETHERNET, VPN, OTHER, CELLULAR2G, CELLULAR3G, CELLULAR4G, CELLULAR5G, UNKNOWN};
    }

    static {
        NetworkConnectionType[] networkConnectionTypeArr$values = $values();
        $VALUES = networkConnectionTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(networkConnectionTypeArr$values);
    }

    private NetworkConnectionType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<NetworkConnectionType> getEntries() {
        return $ENTRIES;
    }

    public static NetworkConnectionType valueOf(String str) {
        return (NetworkConnectionType) Enum.valueOf(NetworkConnectionType.class, str);
    }

    public static NetworkConnectionType[] values() {
        return (NetworkConnectionType[]) $VALUES.clone();
    }
}
