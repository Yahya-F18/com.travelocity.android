package com.expedia.bookings.tracking;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.analytics.legacy.omnitureData.OmnitureDataFactory;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.LoyaltyMembershipTierUtilsKt;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.LoyaltyMembershipTier;
import com.expedia.bookings.platformfeatures.user.SignInType;
import com.expedia.bookings.platformfeatures.user.UserLoyaltyMembershipInfo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.p063eg.clickstream.Tracker;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* compiled from: AppAnalyticsFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001bH\u0002J\b\u0010#\u001a\u00020$H\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020'H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010$2\u0006\u0010\"\u001a\u00020$H\u0002J\b\u0010)\u001a\u00020!H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001c\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/tracking/AppAnalyticsFactoryImpl;", "Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "context", "Landroid/content/Context;", "cescTrackingUtil", "Lcom/expedia/analytics/legacy/cesc/CESCTrackingUtil;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "userAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "loggingProvider", "Lcom/expedia/analytics/legacy/LoggingProvider;", "uisPrimeProvider", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "clickStreamProvider", "Lcom/eg/clickstream/Tracker;", "omnitureDataFactory", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureDataFactory;", "locationProvider", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Landroid/content/Context;Lcom/expedia/analytics/legacy/cesc/CESCTrackingUtil;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/analytics/legacy/LoggingProvider;Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;Lcom/eg/clickstream/Tracker;Lcom/expedia/analytics/legacy/omnitureData/OmnitureDataFactory;Lcom/expedia/bookings/androidcommon/location/LocationProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "build", "Lcom/expedia/analytics/legacy/AppAnalytics;", "sFormatter", "Lorg/joda/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "Lorg/joda/time/format/DateTimeFormatter;", "addStandardFields", "", "s", "getStringForSignInType", "", "getRewardsStatusString", RewardsTrackingProviderFactoryKt.USER, "Lcom/expedia/bookings/platformfeatures/user/IUser;", "hashEmail", "setMatchValueToCescCookieAppOpenManually", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AppAnalyticsFactoryImpl implements AppAnalyticsFactory {
    public static final int $stable = 8;

    @NotNull
    private final CESCTrackingUtil cescTrackingUtil;

    @NotNull
    private final Tracker clickStreamProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final LocationProvider locationProvider;

    @NotNull
    private final LoggingProvider loggingProvider;

    @NotNull
    private final OmnitureDataFactory omnitureDataFactory;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;
    private final DateTimeFormatter sFormatter;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final LegacyUISPrimeProvider uisPrimeProvider;

    @NotNull
    private final DeviceUserAgentIdProvider userAgentIdProvider;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: AppAnalyticsFactoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SignInType.values().length];
            try {
                iArr[SignInType.BRAND_SIGN_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SignInType.FACEBOOK_SIGN_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SignInType.GOOGLE_SIGN_IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AppAnalyticsFactoryImpl(@NotNull Context context, @NotNull CESCTrackingUtil cescTrackingUtil, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull IUserStateManager userStateManager, @NotNull DeviceUserAgentIdProvider userAgentIdProvider, @NotNull LoggingProvider loggingProvider, @NotNull LegacyUISPrimeProvider uisPrimeProvider, @NotNull Tracker clickStreamProvider, @NotNull OmnitureDataFactory omnitureDataFactory, @NotNull LocationProvider locationProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cescTrackingUtil, "cescTrackingUtil");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(userAgentIdProvider, "userAgentIdProvider");
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        Intrinsics.checkNotNullParameter(uisPrimeProvider, "uisPrimeProvider");
        Intrinsics.checkNotNullParameter(clickStreamProvider, "clickStreamProvider");
        Intrinsics.checkNotNullParameter(omnitureDataFactory, "omnitureDataFactory");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.context = context;
        this.cescTrackingUtil = cescTrackingUtil;
        this.pointOfSaleSource = pointOfSaleSource;
        this.userStateManager = userStateManager;
        this.userAgentIdProvider = userAgentIdProvider;
        this.loggingProvider = loggingProvider;
        this.uisPrimeProvider = uisPrimeProvider;
        this.clickStreamProvider = clickStreamProvider;
        this.omnitureDataFactory = omnitureDataFactory;
        this.locationProvider = locationProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.sFormatter = DateTimeFormat.forPattern("E|hh:mma");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void addStandardFields(com.expedia.analytics.legacy.AppAnalytics r8) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.tracking.AppAnalyticsFactoryImpl.addStandardFields(com.expedia.analytics.legacy.AppAnalytics):void");
    }

    private final String getRewardsStatusString(IUser user) {
        String apiValue;
        UserLoyaltyMembershipInfo loyaltyMembershipInformation = user.getLoyaltyMembershipInformation();
        LoyaltyMembershipTier loyaltyMembershipTier = loyaltyMembershipInformation != null ? loyaltyMembershipInformation.getLoyaltyMembershipTier() : null;
        if (loyaltyMembershipTier == null || (apiValue = LoyaltyMembershipTierUtilsKt.toApiValue(loyaltyMembershipTier)) == null) {
            return null;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = apiValue.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final String getStringForSignInType() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.userStateManager.getSignInType().ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? "anonymous" : "authenticated | full | GOOGLE" : "authenticated | full | FACEBOOK" : "authenticated | full | EMAIL";
    }

    private final String hashEmail(String s14) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = s14.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb4 = new StringBuilder();
            for (byte b14 : bArrDigest) {
                String hexString = Integer.toHexString(b14 & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                sb4.append(hexString);
            }
            return sb4.toString();
        } catch (NoSuchAlgorithmException e14) {
            e14.printStackTrace();
            return null;
        }
    }

    @Override // com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory
    @NotNull
    public AppAnalytics build() {
        AppAnalytics appAnalytics = new AppAnalytics(this.loggingProvider, this.uisPrimeProvider, this.clickStreamProvider, this.omnitureDataFactory);
        addStandardFields(appAnalytics);
        return appAnalytics;
    }

    @Override // com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory
    public void setMatchValueToCescCookieAppOpenManually() throws IOException {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.MATCH_SUPPORT_CESC_COOKIE, false, 2, null)) {
            this.cescTrackingUtil.setMatchValueToCescCookieAppOpenManually();
        }
    }
}
