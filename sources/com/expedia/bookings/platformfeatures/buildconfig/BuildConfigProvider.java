package com.expedia.bookings.platformfeatures.buildconfig;

import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BuildConfigProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0012\u0010\u000b\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0012\u0010\r\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u0012\u0010\u000f\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\bR\u0012\u0010\u0011\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "", "isDebug", "", "()Z", "flavor", "", "getFlavor", "()Ljava/lang/String;", "versionName", "getVersionName", "userAgent", "getUserAgent", "deepLinkScheme", "getDeepLinkScheme", C20312i.a.f69502e, "getMediaUrl", "clientInfo", "getClientInfo", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface BuildConfigProvider {
    @NotNull
    String getClientInfo();

    @NotNull
    String getDeepLinkScheme();

    @NotNull
    String getFlavor();

    @NotNull
    String getMediaUrl();

    @NotNull
    String getUserAgent();

    @NotNull
    String getVersionName();

    boolean isDebug();
}
