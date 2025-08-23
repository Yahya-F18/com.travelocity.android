package com.expedia.bookings.androidcommon.cookiemanagement;

import kotlin.Metadata;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactory;", "", "createCookie", "Lokhttp3/Cookie;", CookieManagementEvent.COOKIE_KEY, "", CookieManagementEvent.COOKIE_VALUE, "domain", "expiry", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CookieFactory {
    Cookie createCookie(@NotNull String cookieKey, @NotNull String cookieValue, @NotNull String domain, long expiry);
}
