package com.expedia.bookings.cruise.utils;

import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.pos.CruiseSupportedLocale;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CruiseFallBackUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/cruise/utils/CruiseFallBackUtil;", "", "<init>", "()V", "getFinalURL", "", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "url", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CruiseFallBackUtil {
    public static final int $stable = 0;

    @NotNull
    public static final CruiseFallBackUtil INSTANCE = new CruiseFallBackUtil();

    private CruiseFallBackUtil() {
    }

    @NotNull
    public final String getFinalURL(@NotNull IPointOfSale pointOfSale, @NotNull String url) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(url, "url");
        CruiseSupportedLocale cruiseSupportedLocales = pointOfSale.getCruiseSupportedLocales();
        if (cruiseSupportedLocales != null) {
            String localeIdentifier = pointOfSale.getPosLocale(Locale.getDefault()).getLocaleIdentifier();
            if (localeIdentifier == null) {
                localeIdentifier = "";
            }
            boolValueOf = Boolean.valueOf(cruiseSupportedLocales.has(localeIdentifier));
        } else {
            boolValueOf = null;
        }
        if (BoolExtensionsKt.orFalse(boolValueOf)) {
            return url;
        }
        return url + "&fallbacklangid=1033";
    }
}
