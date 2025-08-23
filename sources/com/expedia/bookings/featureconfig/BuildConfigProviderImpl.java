package com.expedia.bookings.featureconfig;

import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BuildConfigProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/featureconfig/BuildConfigProviderImpl;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "<init>", "()V", "isDebug", "", "()Z", "flavor", "", "getFlavor", "()Ljava/lang/String;", "versionName", "getVersionName", "userAgent", "getUserAgent", "deepLinkScheme", "getDeepLinkScheme", C20312i.a.f69502e, "getMediaUrl", "clientInfo", "getClientInfo", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BuildConfigProviderImpl implements BuildConfigProvider {
    public static final int $stable = 0;
    private final boolean isDebug;

    @NotNull
    private final String flavor = "travelocity";

    @NotNull
    private final String versionName = BuildConfig.VERSION_NAME;

    @NotNull
    private final String userAgent = BuildConfig.USER_AGENT;

    @NotNull
    private final String deepLinkScheme = "tvly";

    @NotNull
    private final String mediaUrl = BuildConfig.MEDIA_URL;

    @NotNull
    private final String clientInfo = "android.com.travelocity.android,2025.31.0,external";

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NotNull
    public String getClientInfo() {
        return this.clientInfo;
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NotNull
    public String getDeepLinkScheme() {
        return this.deepLinkScheme;
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NotNull
    public String getFlavor() {
        return this.flavor;
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NotNull
    public String getMediaUrl() {
        return this.mediaUrl;
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NotNull
    public String getUserAgent() {
        return this.userAgent;
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    @NotNull
    public String getVersionName() {
        return this.versionName;
    }

    @Override // com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider
    /* renamed from: isDebug, reason: from getter */
    public boolean getIsDebug() {
        return this.isDebug;
    }
}
