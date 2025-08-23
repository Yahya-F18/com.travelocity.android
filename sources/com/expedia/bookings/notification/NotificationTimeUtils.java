package com.expedia.bookings.notification;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;

/* compiled from: NotificationTimeUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotificationTimeUtils;", "", "<init>", "()V", "getTwelveHourFormatWithLeastAmountOfDigits", "", "dateTime", "Lorg/joda/time/DateTime;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationTimeUtils {
    public static final int $stable = 0;

    @NotNull
    public static final NotificationTimeUtils INSTANCE = new NotificationTimeUtils();

    private NotificationTimeUtils() {
    }

    @NotNull
    public final String getTwelveHourFormatWithLeastAmountOfDigits(@NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        String strPrint = DateTimeFormat.forPattern("h a").print(dateTime);
        Intrinsics.checkNotNullExpressionValue(strPrint, "print(...)");
        return strPrint;
    }
}
