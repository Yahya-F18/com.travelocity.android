package com.expedia.bookings.growth.utils;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.utils.GrowthAppContext;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GrowthAppContextImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/growth/utils/GrowthAppContextImpl;", "Lcom/expedia/bookings/utils/GrowthAppContext;", "posInfo", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", C20116a.f68531i, "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getEndpoint", "()Ljava/lang/String;", C20314k.a.f69542n, "getLocale", "brand", "getBrand", C20314k.a.f69530b, "getPlatform", "siteId", "getSiteId", "twoLetterCountryCode", "getTwoLetterCountryCode", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GrowthAppContextImpl implements GrowthAppContext {
    public static final int $stable = 0;

    @NotNull
    private final String brand;

    @NotNull
    private final String endpoint;

    @NotNull
    private final String locale;

    @NotNull
    private final String platform;

    @NotNull
    private final String siteId;

    @NotNull
    private final String twoLetterCountryCode;

    public GrowthAppContextImpl(@NotNull IPOSInfoProvider posInfo, @BexUrl(url = BexUrls.f49119E3) @NotNull String endpoint, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(posInfo, "posInfo");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.endpoint = endpoint;
        this.locale = posInfo.getLocaleIdentifier();
        this.brand = stringSource.fetch(C9869R.string.growth_share_service_brand);
        this.platform = "Android";
        this.siteId = String.valueOf(posInfo.getSiteId());
        this.twoLetterCountryCode = posInfo.getTwoLetterCountryCode();
    }

    @Override // com.expedia.bookings.utils.GrowthAppContext
    @NotNull
    public String getBrand() {
        return this.brand;
    }

    @Override // com.expedia.bookings.utils.GrowthAppContext
    @NotNull
    public String getEndpoint() {
        return this.endpoint;
    }

    @Override // com.expedia.bookings.utils.GrowthAppContext
    @NotNull
    public String getLocale() {
        return this.locale;
    }

    @Override // com.expedia.bookings.utils.GrowthAppContext
    @NotNull
    public String getPlatform() {
        return this.platform;
    }

    @Override // com.expedia.bookings.utils.GrowthAppContext
    @NotNull
    public String getSiteId() {
        return this.siteId;
    }

    @Override // com.expedia.bookings.utils.GrowthAppContext
    @NotNull
    public String getTwoLetterCountryCode() {
        return this.twoLetterCountryCode;
    }
}
