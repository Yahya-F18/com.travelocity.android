package com.expedia.bookings.universallogin;

import com.expedia.bookings.utils.DateTimeSource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Cookie;
import okhttp3.internal.http.DatesKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: ULCookieProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016J\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016J\f\u0010\u000f\u001a\u00020\u0010*\u00020\tH\u0002J\f\u0010\u0011\u001a\u00020\u0010*\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/ULCookieProviderImpl;", "Lcom/expedia/bookings/universallogin/ULCookiesProvider;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/utils/DateTimeSource;)V", "cookiesMap", "", "", "Lokhttp3/Cookie;", "getCookies", "", "setCookies", "", "cookies", "isExpired", "", "isExpiredPersistentEGSessionToken", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ULCookieProviderImpl implements ULCookiesProvider {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, Cookie> cookiesMap;

    @NotNull
    private final DateTimeSource dateTimeSource;

    public ULCookieProviderImpl(@NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.dateTimeSource = dateTimeSource;
        this.cookiesMap = new LinkedHashMap();
    }

    private final boolean isExpired(Cookie cookie) {
        return this.dateTimeSource.isInThePast(new DateTime(cookie.expiresAt())) || isExpiredPersistentEGSessionToken(cookie);
    }

    private final boolean isExpiredPersistentEGSessionToken(Cookie cookie) {
        return Intrinsics.m123810e(cookie.name(), "EG_SESSIONTOKEN") && cookie.expiresAt() == DatesKt.MAX_DATE;
    }

    @Override // com.expedia.bookings.universallogin.ULCookiesProvider
    @NotNull
    public List<Cookie> getCookies() {
        Map<String, Cookie> map = this.cookiesMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Cookie> entry : map.entrySet()) {
            if (!isExpired(entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return CollectionsKt.m123352q1(linkedHashMap.values());
    }

    @Override // com.expedia.bookings.universallogin.ULCookiesProvider
    public void setCookies(@NotNull List<Cookie> cookies) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        for (Cookie cookie : cookies) {
            this.cookiesMap.put(cookie.name(), cookie);
        }
    }
}
