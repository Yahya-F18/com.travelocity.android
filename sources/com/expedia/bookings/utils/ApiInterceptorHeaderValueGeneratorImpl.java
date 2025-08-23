package com.expedia.bookings.utils;

import android.content.Context;
import android.location.Location;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.utils.UserAgentStringProvider;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApiInterceptorHeaderValueGeneratorImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/utils/ApiInterceptorHeaderValueGeneratorImpl;", "Lcom/expedia/bookings/platformfeatures/user/ApiInterceptorHeaderValueGenerator;", "context", "Landroid/content/Context;", "locationProvider", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "userAgentStringProvider", "Lcom/expedia/bookings/androidcommon/utils/UserAgentStringProvider;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/location/LocationProvider;Lcom/expedia/bookings/androidcommon/utils/UserAgentStringProvider;)V", "generateUserAgentString", "", "generateXEbClientString", "generateClientId", "generateSourceType", "generateLangId", "generateSiteId", "generateXDevLocationString", "generateClientInfo", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ApiInterceptorHeaderValueGeneratorImpl implements ApiInterceptorHeaderValueGenerator {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final LocationProvider locationProvider;

    @NotNull
    private final UserAgentStringProvider userAgentStringProvider;

    public ApiInterceptorHeaderValueGeneratorImpl(@NotNull Context context, @NotNull LocationProvider locationProvider, @NotNull UserAgentStringProvider userAgentStringProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        Intrinsics.checkNotNullParameter(userAgentStringProvider, "userAgentStringProvider");
        this.context = context;
        this.locationProvider = locationProvider;
        this.userAgentStringProvider = userAgentStringProvider;
    }

    @Override // com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator
    @NotNull
    public String generateClientId() {
        String strGenerateClientId = ServicesUtil.generateClientId();
        Intrinsics.checkNotNullExpressionValue(strGenerateClientId, "generateClientId(...)");
        return strGenerateClientId;
    }

    @Override // com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator
    @NotNull
    public String generateClientInfo() {
        return "android.com.travelocity.android,2025.31.0,external";
    }

    @Override // com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator
    @NotNull
    public String generateLangId() {
        String strGenerateLangId = ServicesUtil.generateLangId(this.context);
        Intrinsics.checkNotNullExpressionValue(strGenerateLangId, "generateLangId(...)");
        return strGenerateLangId;
    }

    @Override // com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator
    @NotNull
    public String generateSiteId() {
        String strGenerateSiteId = ServicesUtil.generateSiteId(this.context);
        Intrinsics.checkNotNullExpressionValue(strGenerateSiteId, "generateSiteId(...)");
        return strGenerateSiteId;
    }

    @Override // com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator
    @NotNull
    public String generateSourceType() {
        String strGenerateSourceType = ServicesUtil.generateSourceType();
        Intrinsics.checkNotNullExpressionValue(strGenerateSourceType, "generateSourceType(...)");
        return strGenerateSourceType;
    }

    @Override // com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator
    @NotNull
    public String generateUserAgentString() {
        return this.userAgentStringProvider.userAgentString();
    }

    @Override // com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator
    public String generateXDevLocationString() {
        Location value = this.locationProvider.getLastLocation().getValue();
        if (value != null) {
            return ServicesUtil.generateXDevLocationString(value);
        }
        return null;
    }

    @Override // com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator
    @NotNull
    public String generateXEbClientString() {
        String strGenerateXEbClientString = ServicesUtil.generateXEbClientString(this.context);
        Intrinsics.checkNotNullExpressionValue(strGenerateXEbClientString, "generateXEbClientString(...)");
        return strGenerateXEbClientString;
    }
}
