package com.expedia.bookings.itin.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.utils.Constants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: POSInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J\b\u0010\u0017\u001a\u00020\rH\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\rH\u0016J\b\u0010\u001b\u001a\u00020\rH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010 \u001a\u00020\rH\u0016J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\"H\u0016J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0&H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/POSInfoProvider;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "context", "Landroid/content/Context;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "getContext", "()Landroid/content/Context;", "pos", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "dateFormat", "", "getDateFormat", "()Ljava/lang/String;", "getCountryFlagResId", "", "getThreeLetterCountryCode", "getEAPID", "getPOSUrl", "getAppInfoURL", "getFindItinURL", "getBookingSupportURL", "getSiteId", "getTpId", "getLocaleIdentifier", "getTwoLetterCountryCode", "getPrivacyPolicyUrl", "getTermsAndConditionsUrl", "getTermsOfBookingUrl", "getLoyaltyTermsAndConditionsUrl", "getSuggestLocaleIdentifier", "isSWPEnabledForHotels", "", "shouldShowCircleForRatings", "supportsVipAccess", "getFooterPosUrls", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class POSInfoProvider implements IPOSInfoProvider {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final IPointOfSale pos;

    public POSInfoProvider(@NotNull Context context, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.context = context;
        this.pos = pointOfSaleSource.getPointOfSale();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public String getAppInfoURL() {
        String appInfoUrl = this.pos.getAppInfoUrl();
        Intrinsics.checkNotNullExpressionValue(appInfoUrl, "getAppInfoUrl(...)");
        return appInfoUrl;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public String getBookingSupportURL() {
        String bookingSupportUrl = this.pos.getBookingSupportUrl();
        Intrinsics.checkNotNullExpressionValue(bookingSupportUrl, "getBookingSupportUrl(...)");
        return bookingSupportUrl;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public int getCountryFlagResId() {
        return this.pos.getCountryFlagResId();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public String getDateFormat() {
        String dateFormat = this.pos.getDateFormat();
        return dateFormat == null ? "MM/dd/yyyy" : dateFormat;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public int getEAPID() {
        return this.pos.getEAPID();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public String getFindItinURL() {
        String findItinUrl = this.pos.getFindItinUrl();
        Intrinsics.checkNotNullExpressionValue(findItinUrl, "getFindItinUrl(...)");
        return findItinUrl;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public Map<String, String> getFooterPosUrls() {
        HashMap map = new HashMap();
        String contactUsURL = this.pos.getPosLocale(Locale.getDefault()).getContactUsURL();
        if (contactUsURL == null) {
            contactUsURL = "";
        }
        map.put(Constants.ACCT_CONTACT_US_URL, contactUsURL);
        String deleteDataURL = this.pos.getPosLocale(Locale.getDefault()).getDeleteDataURL();
        map.put(Constants.ACCT_DELETE_DATA_URL, deleteDataURL != null ? deleteDataURL : "");
        return map;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public String getLocaleIdentifier() {
        String localeIdentifier = this.pos.getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        return localeIdentifier;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public String getLoyaltyTermsAndConditionsUrl() {
        return this.pos.getLoyaltyTermsAndConditionsUrl();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public String getPOSUrl() {
        String url = this.pos.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        return url;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public String getPrivacyPolicyUrl() {
        return this.pos.getPrivacyPolicyUrl();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public int getSiteId() {
        return this.pos.getSiteId();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public String getSuggestLocaleIdentifier() {
        String suggestLocaleIdentifier = PointOfSale.getSuggestLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(suggestLocaleIdentifier, "getSuggestLocaleIdentifier(...)");
        return suggestLocaleIdentifier;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public String getTermsAndConditionsUrl() {
        return this.pos.getTermsAndConditionsUrl();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public String getTermsOfBookingUrl() {
        return this.pos.getTermsOfBookingUrl();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public String getThreeLetterCountryCode() {
        String threeLetterCountryCode = this.pos.getThreeLetterCountryCode();
        Intrinsics.checkNotNullExpressionValue(threeLetterCountryCode, "getThreeLetterCountryCode(...)");
        return threeLetterCountryCode;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public int getTpId() {
        return this.pos.getTpid();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    @NotNull
    public String getTwoLetterCountryCode() {
        String twoLetterCountryCode = this.pos.getTwoLetterCountryCode();
        Intrinsics.checkNotNullExpressionValue(twoLetterCountryCode, "getTwoLetterCountryCode(...)");
        return twoLetterCountryCode;
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public boolean isSWPEnabledForHotels() {
        return this.pos.isSWPEnabledForHotels();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public boolean shouldShowCircleForRatings() {
        return this.pos.shouldShowCircleForRatings();
    }

    @Override // com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider
    public boolean supportsVipAccess() {
        return this.pos.supportsVipAccess();
    }
}
