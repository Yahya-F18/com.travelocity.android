package com.expedia.android.design.component.datepicker;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.format.DateUtils;
import android.text.style.ForegroundColorSpan;
import com.expediagroup.egds.tokens.C18515R;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateStrings.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u001c\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u001c\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J%\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/DateStrings;", "", "<init>", "()V", "getYearMonth", "", "context", "Landroid/content/Context;", "timeInMillis", "", "getMonthDayOfWeekDay", C20314k.a.f69542n, "Ljava/util/Locale;", "getYearMonthDayOfWeekDay", "getHeaderDateDisplayText", "", "selectedItem", "placeholder", "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)Ljava/lang/CharSequence;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class DateStrings {

    @NotNull
    public static final DateStrings INSTANCE = new DateStrings();

    private DateStrings() {
    }

    @JvmStatic
    @NotNull
    public static final String getMonthDayOfWeekDay(long timeInMillis, Locale locale) {
        String str = UtcDates.getAbbrMonthWeekdayDayFormat(locale).format(new Date(timeInMillis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String getMonthDayOfWeekDay$default(long j14, Locale locale, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            locale = Locale.getDefault();
        }
        return getMonthDayOfWeekDay(j14, locale);
    }

    @JvmStatic
    @NotNull
    public static final String getYearMonth(@NotNull Context context, long timeInMillis) {
        Intrinsics.checkNotNullParameter(context, "context");
        String dateTime = DateUtils.formatDateTime(context, timeInMillis - TimeZone.getDefault().getOffset(timeInMillis), 36);
        Intrinsics.checkNotNullExpressionValue(dateTime, "formatDateTime(...)");
        return dateTime;
    }

    @JvmStatic
    @NotNull
    public static final String getYearMonthDayOfWeekDay(long timeInMillis, Locale locale) {
        String str = UtcDates.getYearAbbrMonthWeekdayDayFormat(locale).format(new Date(timeInMillis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String getYearMonthDayOfWeekDay$default(long j14, Locale locale, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            locale = Locale.getDefault();
        }
        return getYearMonthDayOfWeekDay(j14, locale);
    }

    @NotNull
    public final CharSequence getHeaderDateDisplayText(@NotNull Context context, Long selectedItem, @NotNull String placeholder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Pair pairM122991a = selectedItem == null ? TuplesKt.m122991a(placeholder, Integer.valueOf(C18515R.color.date_picker__toolbar__placeholder__text_color)) : TuplesKt.m122991a(getMonthDayOfWeekDay$default(selectedItem.longValue(), null, 2, null), Integer.valueOf(C18515R.color.date_picker__toolbar__filled__text_color));
        String str = (String) pairM122991a.m122967a();
        int iIntValue = ((Number) pairM122991a.m122968b()).intValue();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(context.getColor(iIntValue));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        return new SpannedString(spannableStringBuilder);
    }
}
