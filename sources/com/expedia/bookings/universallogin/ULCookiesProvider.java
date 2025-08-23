package com.expedia.bookings.universallogin;

import java.util.List;
import kotlin.Metadata;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULCookieProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/ULCookiesProvider;", "", "getCookies", "", "Lokhttp3/Cookie;", "setCookies", "", "cookies", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ULCookiesProvider {
    @NotNull
    List<Cookie> getCookies();

    void setCookies(@NotNull List<Cookie> cookies);
}
