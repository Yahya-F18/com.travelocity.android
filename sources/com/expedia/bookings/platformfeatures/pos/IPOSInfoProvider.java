package com.expedia.bookings.platformfeatures.pos;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IPOSInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\tH&J\b\u0010\u000f\u001a\u00020\tH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u0018H&J\b\u0010\u001a\u001a\u00020\u0018H&J\u0014\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001cH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "", "dateFormat", "", "getDateFormat", "()Ljava/lang/String;", "getAppInfoURL", "getFindItinURL", "getCountryFlagResId", "", "getThreeLetterCountryCode", "getPOSUrl", "getSiteId", "getBookingSupportURL", "getTpId", "getEAPID", "getLocaleIdentifier", "getTwoLetterCountryCode", "getPrivacyPolicyUrl", "getTermsAndConditionsUrl", "getTermsOfBookingUrl", "getLoyaltyTermsAndConditionsUrl", "getSuggestLocaleIdentifier", "isSWPEnabledForHotels", "", "shouldShowCircleForRatings", "supportsVipAccess", "getFooterPosUrls", "", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IPOSInfoProvider {
    @NotNull
    String getAppInfoURL();

    @NotNull
    String getBookingSupportURL();

    int getCountryFlagResId();

    @NotNull
    String getDateFormat();

    int getEAPID();

    @NotNull
    String getFindItinURL();

    @NotNull
    Map<String, String> getFooterPosUrls();

    @NotNull
    String getLocaleIdentifier();

    String getLoyaltyTermsAndConditionsUrl();

    @NotNull
    String getPOSUrl();

    String getPrivacyPolicyUrl();

    int getSiteId();

    @NotNull
    String getSuggestLocaleIdentifier();

    String getTermsAndConditionsUrl();

    String getTermsOfBookingUrl();

    @NotNull
    String getThreeLetterCountryCode();

    int getTpId();

    @NotNull
    String getTwoLetterCountryCode();

    boolean isSWPEnabledForHotels();

    boolean shouldShowCircleForRatings();

    boolean supportsVipAccess();
}
