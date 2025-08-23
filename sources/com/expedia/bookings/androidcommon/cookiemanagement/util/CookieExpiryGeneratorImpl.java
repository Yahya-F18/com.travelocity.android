package com.expedia.bookings.androidcommon.cookiemanagement.util;

import com.expedia.bookings.utils.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieExpiryGenerator.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/util/CookieExpiryGeneratorImpl;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/CookieExpiryGenerator;", "date", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/utils/DateTimeSource;)V", "getDate", "()Lcom/expedia/bookings/utils/DateTimeSource;", "getMaxCookieLifetime", "", "getExpiryInPast", "getExpiry", "millisFromNow", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CookieExpiryGeneratorImpl implements CookieExpiryGenerator {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource date;

    public CookieExpiryGeneratorImpl(@NotNull DateTimeSource date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.date = date;
    }

    @NotNull
    public final DateTimeSource getDate() {
        return this.date;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.util.CookieExpiryGenerator
    public long getExpiry(long millisFromNow) {
        return this.date.now().plus(millisFromNow).getMillis();
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.util.CookieExpiryGenerator
    public long getExpiryInPast() {
        return this.date.now().minusYears(50).getMillis();
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.util.CookieExpiryGenerator
    public long getMaxCookieLifetime() {
        return this.date.now().plusDays(400).getMillis();
    }
}
