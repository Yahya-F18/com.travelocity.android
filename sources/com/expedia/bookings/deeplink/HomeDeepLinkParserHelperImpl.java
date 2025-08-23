package com.expedia.bookings.deeplink;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeDeepLinkParserHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/HomeDeepLinkParserHelperImpl;", "Lcom/expedia/bookings/deeplink/HomeDeepLinkParserHelper;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "isHomeUniversalUrl", "", "url", "Lokhttp3/HttpUrl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HomeDeepLinkParserHelperImpl implements HomeDeepLinkParserHelper {
    public static final int $stable = 8;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    public HomeDeepLinkParserHelperImpl(@NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.pointOfSaleSource = pointOfSaleSource;
    }

    @Override // com.expedia.bookings.deeplink.HomeDeepLinkParserHelper
    public boolean isHomeUniversalUrl(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.m123810e(url.host(), this.pointOfSaleSource.getPointOfSale().getUrl())) {
            return new Regex(Constants.HOME_PATH_PATTERN).m130253h(StringsKt.m130358w1(url.encodedPath(), '/'));
        }
        return false;
    }
}
