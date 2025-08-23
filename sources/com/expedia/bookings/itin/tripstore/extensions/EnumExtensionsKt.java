package com.expedia.bookings.itin.tripstore.extensions;

import android.annotation.SuppressLint;
import com.expedia.bookings.androidcommon.extensions.StringExtensionsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EnumExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0010\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0007¨\u0006\u0003"}, m122960d2 = {"getCapitalizedName", "", "", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EnumExtensionsKt {
    @SuppressLint({"DefaultLocale"})
    @NotNull
    public static final String getCapitalizedName(@NotNull Enum<?> r24) {
        Intrinsics.checkNotNullParameter(r24, "<this>");
        String strName = r24.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        return StringExtensionsKt.capitalizeString(lowerCase, locale2);
    }
}
