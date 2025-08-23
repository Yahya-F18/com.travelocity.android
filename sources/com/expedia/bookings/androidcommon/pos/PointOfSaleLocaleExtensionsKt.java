package com.expedia.bookings.androidcommon.pos;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointOfSaleLocaleExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"getLocale", "Ljava/util/Locale;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleLocale;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PointOfSaleLocaleExtensionsKt {
    public static final Locale getLocale(@NotNull PointOfSaleLocale pointOfSaleLocale) {
        Intrinsics.checkNotNullParameter(pointOfSaleLocale, "<this>");
        String localeIdentifier = pointOfSaleLocale.getLocaleIdentifier();
        if (localeIdentifier == null) {
            return null;
        }
        if (!StringsKt.m130299T(localeIdentifier, '_', false, 2, null)) {
            return new Locale(localeIdentifier);
        }
        List listS0 = StringsKt.m130298S0(localeIdentifier, new char[]{'_'}, false, 0, 6, null);
        return new Locale((String) listS0.get(0), (String) listS0.get(1));
    }
}
