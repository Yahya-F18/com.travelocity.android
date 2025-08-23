package com.expedia.bookings.androidcommon.cookiemanagement;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCookieHandler.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "", "setCookie", "", CookieManagementEvent.COOKIE_KEY, "", CookieManagementEvent.COOKIE_VALUE, "cookieExpiry", "", "removeCookie", "", "removeCookies", "cookieKeys", "", "getCookie", "", "Lokhttp3/Cookie;", "getCookies", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGCookieHandler {
    @NotNull
    List<Cookie> getCookie(@NotNull String cookieKey);

    @NotNull
    List<Cookie> getCookies();

    void removeCookie(@NotNull String cookieKey);

    void removeCookies(@NotNull Set<String> cookieKeys);

    boolean setCookie(@NotNull String cookieKey, @NotNull String cookieValue);

    boolean setCookie(@NotNull String cookieKey, @NotNull String cookieValue, long cookieExpiry);
}
