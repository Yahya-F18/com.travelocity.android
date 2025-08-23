package com.expedia.bookings.androidcommon.cookiemanagement;

import java.util.List;
import kotlin.Metadata;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: OkHttpCookieStore.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/OkHttpCookieStore;", "", "saveAll", "", "cookies", "", "Lokhttp3/Cookie;", "httpUrl", "Lokhttp3/HttpUrl;", "retrieveAll", "url", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface OkHttpCookieStore {
    @NotNull
    List<Cookie> retrieveAll(@NotNull HttpUrl url);

    void saveAll(@NotNull List<Cookie> cookies, @NotNull HttpUrl httpUrl);
}
