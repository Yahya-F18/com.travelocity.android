package com.expedia.bookings.utils;

import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NumberUtils.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0007R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/utils/NumberUtils;", "", "<init>", "()V", "localeToNumberFormatMap", "Ljava/util/HashMap;", "", "Ljava/text/NumberFormat;", "Lkotlin/collections/HashMap;", "parseDoubleSafe", "", "str", "", "(Ljava/lang/String;)Ljava/lang/Double;", "round", "", "number", "precision", "localeBasedFormattedNumber", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NumberUtils {

    @NotNull
    public static final NumberUtils INSTANCE = new NumberUtils();

    @NotNull
    private static HashMap<Integer, NumberFormat> localeToNumberFormatMap = new HashMap<>();

    private NumberUtils() {
    }

    @JvmStatic
    @NotNull
    public static final String localeBasedFormattedNumber(@NotNull Number number) {
        Intrinsics.checkNotNullParameter(number, "number");
        Locale locale = Locale.getDefault();
        int iHashCode = locale.hashCode();
        NumberFormat numberFormat = localeToNumberFormatMap.get(Integer.valueOf(iHashCode));
        if (numberFormat == null) {
            numberFormat = NumberFormat.getInstance(locale);
            Intrinsics.m123813h(numberFormat, "null cannot be cast to non-null type java.text.NumberFormat");
            localeToNumberFormatMap.put(Integer.valueOf(iHashCode), numberFormat);
        }
        String str = numberFormat.format(number);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final Double parseDoubleSafe(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (Strings.isEmpty(str)) {
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @JvmStatic
    public static final float round(float number, int precision) {
        return Math.round(number * r5) / ((float) Math.pow(10.0d, precision));
    }
}
