package com.expedia.bookings.androidcommon.cookiemanagement;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCookieStore.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\nH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH&J\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH&¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieStore;", "", "save", "", "cookies", "", "Lokhttp3/Cookie;", "cookie", "retrieve", CookieManagementEvent.COOKIE_KEY, "", "retrieveAll", "delete", "", "cookieKeys", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGCookieStore {
    boolean delete(@NotNull String cookieKey);

    boolean delete(@NotNull Set<String> cookieKeys);

    @NotNull
    List<Cookie> retrieve(@NotNull String cookieKey);

    @NotNull
    List<Cookie> retrieveAll();

    void save(@NotNull List<Cookie> cookies);

    void save(@NotNull Cookie cookie);
}
