package com.expedia.bookings.packages.util;

import com.expedia.bookings.androidcommon.extensions.MapExtensionsKt;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Package3PIAndMultiSourceUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/packages/util/Package3PIAndMultiSourceUtil;", "", "<init>", "()V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class Package3PIAndMultiSourceUtil {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: Package3PIAndMultiSourceUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/packages/util/Package3PIAndMultiSourceUtil$Companion;", "", "<init>", "()V", "getNumberOfHotelOffersForEachTSPID", "", "inventoryTypes", "", "getTSPIDFromInventoryType", "inventoryType", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getNumberOfHotelOffersForEachTSPID(@NotNull List<String> inventoryTypes) {
            Intrinsics.checkNotNullParameter(inventoryTypes, "inventoryTypes");
            HashMap map = new HashMap();
            for (String str : inventoryTypes) {
                if (str != null) {
                    Companion companion = Package3PIAndMultiSourceUtil.INSTANCE;
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String tSPIDFromInventoryType = companion.getTSPIDFromInventoryType(lowerCase);
                    Integer num = (Integer) map.get(tSPIDFromInventoryType);
                    map.put(tSPIDFromInventoryType, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
            }
            return MapExtensionsKt.joinToString$default(map, "|", ":", null, null, 12, null);
        }

        @NotNull
        public final String getTSPIDFromInventoryType(@NotNull String inventoryType) {
            Intrinsics.checkNotNullParameter(inventoryType, "inventoryType");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = inventoryType.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -1134367427:
                    return !lowerCase.equals("tourico") ? "0" : "86";
                case -691068055:
                    return !lowerCase.equals("thomascook_uk") ? "0" : "85";
                case -505296440:
                    return !lowerCase.equals("merchant") ? "0" : "24";
                case 51711823:
                    return !lowerCase.equals("thomascook_eur") ? "0" : "93";
                case 682830380:
                    return !lowerCase.equals("jumbotours") ? "0" : "81";
                case 907279293:
                    return !lowerCase.equals("hotel_beds") ? "0" : "82";
                case 1029830641:
                    return !lowerCase.equals("despegar") ? "0" : "84";
                default:
                    return "0";
            }
        }

        private Companion() {
        }
    }
}
