package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingCampaignDeepLinkParserHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/MerchandisingCampaignDeepLinkParserHelperImpl;", "Lcom/expedia/bookings/deeplink/MerchandisingCampaignDeepLinkParserHelper;", "<init>", "()V", "merchCampaignUrlRegex", "Lkotlin/text/Regex;", "isMerchandisingCampaignUrl", "", "url", "Lokhttp3/HttpUrl;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingCampaignDeepLinkParserHelperImpl implements MerchandisingCampaignDeepLinkParserHelper {

    @NotNull
    private final Regex merchCampaignUrlRegex = new Regex("/gmp/[0-9]+");

    @Override // com.expedia.bookings.deeplink.MerchandisingCampaignDeepLinkParserHelper
    public boolean isMerchandisingCampaignUrl(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.merchCampaignUrlRegex.m130253h(url.encodedPath());
    }
}
