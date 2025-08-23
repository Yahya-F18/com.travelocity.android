package com.expedia.bookings.utils;

import java.net.HttpCookie;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieParser.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/utils/CookieParser;", "", "<init>", "()V", "parseAll", "", "Lokhttp3/Cookie;", "url", "Lokhttp3/HttpUrl;", "headers", "Lokhttp3/Headers;", "parse", "Ljava/net/HttpCookie;", "header", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CookieParser {
    public static final int $stable = 0;

    @NotNull
    public final List<HttpCookie> parse(@NotNull String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        List<HttpCookie> list = HttpCookie.parse(header);
        Intrinsics.checkNotNullExpressionValue(list, "parse(...)");
        return list;
    }

    @NotNull
    public final List<Cookie> parseAll(@NotNull HttpUrl url, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return Cookie.INSTANCE.parseAll(url, headers);
    }
}
