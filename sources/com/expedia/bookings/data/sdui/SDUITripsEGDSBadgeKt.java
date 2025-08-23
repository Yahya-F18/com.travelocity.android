package com.expedia.bookings.data.sdui;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsEGDSBadge.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002¨\u0006\u0005"}, m122960d2 = {"toSDUITripsEGDSBadgeTheme", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme;", "", "toSDUITripsEGDSBadgeSize", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsEGDSBadgeKt {
    public static final SDUITripsEGDSBadgeSize toSDUITripsEGDSBadgeSize(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (Intrinsics.m123810e(str, "large")) {
            return SDUITripsEGDSBadgeSize.LARGE;
        }
        if (Intrinsics.m123810e(str, "small")) {
            return SDUITripsEGDSBadgeSize.SMALL;
        }
        return null;
    }

    public static final SDUITripsEGDSBadgeTheme toSDUITripsEGDSBadgeTheme(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1684304252:
                if (lowerCase.equals("hightier")) {
                    return SDUITripsEGDSBadgeTheme.HIGHTIER;
                }
                return null;
            case -1633558776:
                if (lowerCase.equals("utilityEmphasis")) {
                    return SDUITripsEGDSBadgeTheme.EMPHASIS;
                }
                return null;
            case -290659282:
                if (lowerCase.equals("featured")) {
                    return SDUITripsEGDSBadgeTheme.FEATURED;
                }
                return null;
            case 116765:
                if (lowerCase.equals("vip")) {
                    return SDUITripsEGDSBadgeTheme.VIP;
                }
                return null;
            case 3237038:
                if (lowerCase.equals("info")) {
                    return SDUITripsEGDSBadgeTheme.INFO;
                }
                return null;
            case 93997959:
                if (lowerCase.equals("brand")) {
                    return SDUITripsEGDSBadgeTheme.BRAND;
                }
                return null;
            case 357444406:
                if (lowerCase.equals("lowtier")) {
                    return SDUITripsEGDSBadgeTheme.LOWTIER;
                }
                return null;
            case 747805177:
                if (lowerCase.equals("positive")) {
                    return SDUITripsEGDSBadgeTheme.POSITIVE;
                }
                return null;
            case 1055626282:
                if (lowerCase.equals("midtier")) {
                    return SDUITripsEGDSBadgeTheme.MIDTIER;
                }
                return null;
            case 1124446108:
                if (lowerCase.equals("warning")) {
                    return SDUITripsEGDSBadgeTheme.WARNING;
                }
                return null;
            case 1312628413:
                if (lowerCase.equals("standard")) {
                    return SDUITripsEGDSBadgeTheme.STANDARD;
                }
                return null;
            default:
                return null;
        }
    }
}
