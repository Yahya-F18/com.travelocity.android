package com.expedia.deeplink.handler;

import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.Metadata;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingDeepLinkHandler.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "", "parseDeepLink", "Lcom/expedia/bookings/deeplink/DeepLink;", "url", "Lokhttp3/HttpUrl;", "isFromSEODeepLink", "", "sanitizeDeeplink", "deepLink", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "extractLineOfBusiness", "extractDeepLinkRoute", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkRoute;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ShoppingDeepLinkHandler {
    ShoppingDeepLinkRoute extractDeepLinkRoute(@NotNull DeepLink deepLink, @NotNull LineOfBusiness lob);

    ShoppingDeepLinkRoute extractDeepLinkRoute(@NotNull HttpUrl url, @NotNull LineOfBusiness lob);

    LineOfBusiness extractLineOfBusiness(@NotNull HttpUrl url);

    DeepLink parseDeepLink(@NotNull HttpUrl url, boolean isFromSEODeepLink);

    @NotNull
    DeepLink sanitizeDeeplink(@NotNull DeepLink deepLink, @NotNull LineOfBusiness lob);
}
