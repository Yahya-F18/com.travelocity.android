package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: VrboDeepLinkParserHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/VrboDeepLinkParserHelper;", "", "isVrboDeeplink", "", "url", "Lokhttp3/HttpUrl;", "isVrboSearchDeeplink", "isVrboPdpDeeplink", "convertVrboDeeplink", "isStayBotDeepLink", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface VrboDeepLinkParserHelper {
    @NotNull
    HttpUrl convertVrboDeeplink(@NotNull HttpUrl url);

    boolean isStayBotDeepLink(@NotNull HttpUrl url);

    boolean isVrboDeeplink(HttpUrl url);

    boolean isVrboPdpDeeplink(@NotNull HttpUrl url);

    boolean isVrboSearchDeeplink(@NotNull HttpUrl url);
}
