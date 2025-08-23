package com.expedia.bookings.utils;

import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GrowthAppContext.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/utils/GrowthAppContext;", "", C20116a.f68531i, "", "getEndpoint", "()Ljava/lang/String;", C20314k.a.f69542n, "getLocale", "brand", "getBrand", C20314k.a.f69530b, "getPlatform", "siteId", "getSiteId", "twoLetterCountryCode", "getTwoLetterCountryCode", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface GrowthAppContext {
    @NotNull
    String getBrand();

    @NotNull
    String getEndpoint();

    @NotNull
    String getLocale();

    @NotNull
    String getPlatform();

    @NotNull
    String getSiteId();

    @NotNull
    String getTwoLetterCountryCode();
}
