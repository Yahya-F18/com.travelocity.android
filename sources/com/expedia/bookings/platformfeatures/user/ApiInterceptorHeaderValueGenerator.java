package com.expedia.bookings.platformfeatures.user;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApiInterceptorHeaderValueGenerator.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;", "", "generateUserAgentString", "", "generateXEbClientString", "generateClientId", "generateSourceType", "generateLangId", "generateSiteId", "generateXDevLocationString", "generateClientInfo", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ApiInterceptorHeaderValueGenerator {
    @NotNull
    String generateClientId();

    @NotNull
    String generateClientInfo();

    @NotNull
    String generateLangId();

    @NotNull
    String generateSiteId();

    @NotNull
    String generateSourceType();

    @NotNull
    String generateUserAgentString();

    String generateXDevLocationString();

    @NotNull
    String generateXEbClientString();
}
