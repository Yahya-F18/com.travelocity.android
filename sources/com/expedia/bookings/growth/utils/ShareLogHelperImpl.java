package com.expedia.bookings.growth.utils;

import com.expedia.bookings.androidcommon.growth.ShareLogHelper;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthShareLogData;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.BranchConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareLogHelperImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl;", "Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "logShareResponseGrowthVM", "", "shareResponse", "Lcom/expedia/bookings/data/ShareResponse;", "logShareRequestNewGrowthVM", "screenData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "error", "", "logShareRequestGrowthVM", "growthShareLogData", "Lcom/expedia/bookings/androidcommon/socialshare/data/GrowthShareLogData;", "logBranchError", "errorCode", "InAppShareResponseEvent", "InAppShareRequestEvent", "BranchErrorEvent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ShareLogHelperImpl implements ShareLogHelper {
    public static final int $stable = 8;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: ShareLogHelperImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl$BranchErrorEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class BranchErrorEvent implements SystemEvent {
        public static final int $stable = 0;

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.ERROR;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    /* compiled from: ShareLogHelperImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl$InAppShareRequestEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class InAppShareRequestEvent implements SystemEvent {
        public static final int $stable = 0;

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    /* compiled from: ShareLogHelperImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/growth/utils/ShareLogHelperImpl$InAppShareResponseEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class InAppShareResponseEvent implements SystemEvent {
        public static final int $stable = 0;

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    public ShareLogHelperImpl(@NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    @Override // com.expedia.bookings.androidcommon.growth.ShareLogHelper
    public void logBranchError(@NotNull String error, @NotNull String errorCode) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        String str = StringsKt.m130339n0(error) ? ShareLogConstants.GENERIC_BRANCH_ERROR : error;
        if (StringsKt.m130339n0(error)) {
            errorCode = "0";
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new BranchErrorEvent(), C41077t.m123594n(TuplesKt.m122991a(ShareLogConstants.BRANCH_ERROR, str), TuplesKt.m122991a(ShareLogConstants.BRANCH_ERROR_CODE, errorCode)), null, 4, null);
    }

    @Override // com.expedia.bookings.androidcommon.growth.ShareLogHelper
    public void logShareRequestGrowthVM(@NotNull GrowthShareLogData growthShareLogData, @NotNull String error) {
        Intrinsics.checkNotNullParameter(growthShareLogData, "growthShareLogData");
        Intrinsics.checkNotNullParameter(error, "error");
        Map<String, String> deeplinkParams = growthShareLogData.getDeeplinkParams();
        Pair pairM122991a = TuplesKt.m122991a(ShareLogConstants.ENDPOINT_REQUEST, growthShareLogData.getEndpoint());
        Pair pairM122991a2 = TuplesKt.m122991a(ShareLogConstants.SCREEN_TYPE_REQUEST, growthShareLogData.getScreenType());
        Pair pairM122991a3 = TuplesKt.m122991a(ShareLogConstants.LOCALE_REQUEST, growthShareLogData.getLocale());
        String title = growthShareLogData.getTitle();
        if (title == null) {
            title = "";
        }
        Pair pairM122991a4 = TuplesKt.m122991a(ShareLogConstants.TITLE_REQUEST, title);
        Pair pairM122991a5 = TuplesKt.m122991a(ShareLogConstants.BRAND_REQUEST, growthShareLogData.getBrand());
        String message = growthShareLogData.getMessage();
        if (message == null) {
            message = "";
        }
        Pair pairM122991a6 = TuplesKt.m122991a(ShareLogConstants.MESSAGE_REQUEST, message);
        Pair pairM122991a7 = TuplesKt.m122991a(ShareLogConstants.IMAGE_URL_REQUEST, growthShareLogData.getImageUrl());
        String urlParams = growthShareLogData.getUrlParams();
        if (urlParams == null) {
            urlParams = "";
        }
        Pair pairM122991a8 = TuplesKt.m122991a(ShareLogConstants.URL_PARAMS_REQUEST, urlParams);
        String mcicidParams = growthShareLogData.getMcicidParams();
        if (mcicidParams == null) {
            mcicidParams = "";
        }
        Pair pairM122991a9 = TuplesKt.m122991a(ShareLogConstants.MCICID_PARAMS_REQUEST, mcicidParams);
        String str = deeplinkParams.get("startDate");
        if (str == null) {
            str = "";
        }
        Pair pairM122991a10 = TuplesKt.m122991a(ShareLogConstants.START_DATE_REQUEST, str);
        String str2 = deeplinkParams.get("endDate");
        if (str2 == null) {
            str2 = "";
        }
        Pair pairM122991a11 = TuplesKt.m122991a(ShareLogConstants.END_DATE_REQUEST, str2);
        String str3 = deeplinkParams.get("location");
        if (str3 == null) {
            str3 = "";
        }
        Pair pairM122991a12 = TuplesKt.m122991a(ShareLogConstants.LOCATION_REQUEST, str3);
        String str4 = deeplinkParams.get("regionId");
        if (str4 == null) {
            str4 = "";
        }
        Pair pairM122991a13 = TuplesKt.m122991a(ShareLogConstants.REGION_ID_REQUEST, str4);
        Pair pairM122991a14 = TuplesKt.m122991a(ShareLogConstants.HAS_SCREENSHOT_REQUEST, String.valueOf(growthShareLogData.getHasScreenshot()));
        Pair pairM122991a15 = TuplesKt.m122991a(ShareLogConstants.LOB_REQUEST, growthShareLogData.getLob());
        Pair pairM122991a16 = TuplesKt.m122991a(ShareLogConstants.PLATFORM_REQUEST, growthShareLogData.getPlatform());
        Pair pairM122991a17 = TuplesKt.m122991a(ShareLogConstants.SITE_ID_REQUEST, growthShareLogData.getSiteId());
        Pair pairM122991a18 = TuplesKt.m122991a(ShareLogConstants.POS_REQUEST, growthShareLogData.getPos());
        String evaluatedBucketId = growthShareLogData.getEvaluatedBucketId();
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new InAppShareRequestEvent(), C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, pairM122991a11, pairM122991a12, pairM122991a13, pairM122991a14, pairM122991a15, pairM122991a16, pairM122991a17, pairM122991a18, TuplesKt.m122991a(ShareLogConstants.EVALUATED_BUCKET_ID_REQUEST, evaluatedBucketId != null ? evaluatedBucketId : ""), TuplesKt.m122991a(ShareLogConstants.SHARE_ERROR, error)), null, 4, null);
    }

    @Override // com.expedia.bookings.androidcommon.growth.ShareLogHelper
    public void logShareRequestNewGrowthVM(@NotNull ShareData screenData, @NotNull String error) {
        Intrinsics.checkNotNullParameter(screenData, "screenData");
        Intrinsics.checkNotNullParameter(error, "error");
        Map<String, String> deeplinkParams = screenData.getDeeplinkParams();
        Pair pairM122991a = TuplesKt.m122991a(ShareLogConstants.TRACKING_LINK_NAME_REQUEST, screenData.getTrackingLinkName());
        Pair pairM122991a2 = TuplesKt.m122991a(ShareLogConstants.LOB_REQUEST, screenData.getLob().name());
        Pair pairM122991a3 = TuplesKt.m122991a(ShareLogConstants.PAGE_NAME_REQUEST, screenData.getPageName());
        Pair pairM122991a4 = TuplesKt.m122991a(ShareLogConstants.TITLE_REQUEST, screenData.getTitle());
        Pair pairM122991a5 = TuplesKt.m122991a(ShareLogConstants.MESSAGE_REQUEST, screenData.getMessage());
        String imageUrl = screenData.getImageUrl();
        if (imageUrl == null) {
            imageUrl = "";
        }
        Pair pairM122991a6 = TuplesKt.m122991a(ShareLogConstants.IMAGE_URL_REQUEST, imageUrl);
        String urlParams = screenData.getUrlParams();
        if (urlParams == null) {
            urlParams = "";
        }
        Pair pairM122991a7 = TuplesKt.m122991a(ShareLogConstants.URL_PARAMS_REQUEST, urlParams);
        String mcicidParams = screenData.getMcicidParams();
        if (mcicidParams == null) {
            mcicidParams = "";
        }
        Pair pairM122991a8 = TuplesKt.m122991a(ShareLogConstants.MCICID_PARAMS_REQUEST, mcicidParams);
        String str = deeplinkParams.get("startDate");
        if (str == null) {
            str = "";
        }
        Pair pairM122991a9 = TuplesKt.m122991a(ShareLogConstants.START_DATE_REQUEST, str);
        String str2 = deeplinkParams.get("endDate");
        if (str2 == null) {
            str2 = "";
        }
        Pair pairM122991a10 = TuplesKt.m122991a(ShareLogConstants.END_DATE_REQUEST, str2);
        String str3 = deeplinkParams.get(ShareLogConstants.ROOMS);
        if (str3 == null) {
            str3 = "";
        }
        Pair pairM122991a11 = TuplesKt.m122991a(ShareLogConstants.ROOMS_REQUEST, str3);
        String str4 = deeplinkParams.get("regionId");
        if (str4 == null) {
            str4 = "";
        }
        Pair pairM122991a12 = TuplesKt.m122991a(ShareLogConstants.REGION_ID_REQUEST, str4);
        String str5 = deeplinkParams.get(ShareLogConstants.SORT_TYPE);
        if (str5 == null) {
            str5 = "";
        }
        Pair pairM122991a13 = TuplesKt.m122991a(ShareLogConstants.SORT_TYPE_REQUEST, str5);
        String str6 = deeplinkParams.get("children");
        if (str6 == null) {
            str6 = "";
        }
        Pair pairM122991a14 = TuplesKt.m122991a(ShareLogConstants.CHILDREN_REQUEST, str6);
        String str7 = deeplinkParams.get("adults");
        if (str7 == null) {
            str7 = "";
        }
        Pair pairM122991a15 = TuplesKt.m122991a(ShareLogConstants.ADULTS_REQUEST, str7);
        String str8 = deeplinkParams.get("destination");
        if (str8 == null) {
            str8 = "";
        }
        Pair pairM122991a16 = TuplesKt.m122991a(ShareLogConstants.DESTINATION_REQUEST, str8);
        String str9 = deeplinkParams.get("guestRating");
        if (str9 == null) {
            str9 = "";
        }
        Pair pairM122991a17 = TuplesKt.m122991a(ShareLogConstants.GUEST_RATING_REQUEST, str9);
        Pair pairM122991a18 = TuplesKt.m122991a(ShareLogConstants.SCREENSTATE_PRODUCT_STRING_REQUEST, screenData.getScreenState().getProductString());
        String evaluatedBucketId = screenData.getEvaluatedBucketId();
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new InAppShareRequestEvent(), C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, pairM122991a11, pairM122991a12, pairM122991a13, pairM122991a14, pairM122991a15, pairM122991a16, pairM122991a17, pairM122991a18, TuplesKt.m122991a(ShareLogConstants.EVALUATED_BUCKET_ID_REQUEST, evaluatedBucketId != null ? evaluatedBucketId : ""), TuplesKt.m122991a(ShareLogConstants.SHARE_ERROR, error)), null, 4, null);
    }

    @Override // com.expedia.bookings.androidcommon.growth.ShareLogHelper
    public void logShareResponseGrowthVM(@NotNull ShareResponse shareResponse) {
        Intrinsics.checkNotNullParameter(shareResponse, "shareResponse");
        Map<String, String> controlParameters = shareResponse.getControlParameters();
        Pair pairM122991a = TuplesKt.m122991a(ShareLogConstants.DEEPLINK_RESPONSE, shareResponse.getDeeplinkURL());
        Pair pairM122991a2 = TuplesKt.m122991a(ShareLogConstants.IMAGE_URL_RESPONSE, shareResponse.getImageURL());
        Pair pairM122991a3 = TuplesKt.m122991a(ShareLogConstants.MESSAGE_RESPONSE, shareResponse.getMessage());
        Pair pairM122991a4 = TuplesKt.m122991a(ShareLogConstants.TITLE_RESPONSE, shareResponse.getTitle());
        Pair pairM122991a5 = TuplesKt.m122991a(ShareLogConstants.ABSOLUTE_DEEPLINK_RESPONSE, shareResponse.getAbsoluteDeeplinkURL());
        String str = controlParameters.get("~customer_ad_name");
        if (str == null) {
            str = "";
        }
        Pair pairM122991a6 = TuplesKt.m122991a(ShareLogConstants.CUSTOMER_AD_NAME_RESPONSE, str);
        String str2 = controlParameters.get("$desktop_url");
        if (str2 == null) {
            str2 = "";
        }
        Pair pairM122991a7 = TuplesKt.m122991a(ShareLogConstants.DESKTOP_URL_RESPONSE, str2);
        String str3 = controlParameters.get("~customer_ad_set_name");
        if (str3 == null) {
            str3 = "";
        }
        Pair pairM122991a8 = TuplesKt.m122991a(ShareLogConstants.CUSTOMER_AD_SET_NAME_RESPONSE, str3);
        String str4 = controlParameters.get("$canonical_url");
        if (str4 == null) {
            str4 = "";
        }
        Pair pairM122991a9 = TuplesKt.m122991a(ShareLogConstants.CANONICAL_URL_RESPONSE, str4);
        String str5 = controlParameters.get(ShareLogConstants.CUSTOMER_CAMPAIGN);
        if (str5 == null) {
            str5 = "";
        }
        Pair pairM122991a10 = TuplesKt.m122991a(ShareLogConstants.CUSTOMER_CAMPAIGN_RESPONSE, str5);
        String str6 = controlParameters.get("~customer_placement");
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new InAppShareResponseEvent(), C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, TuplesKt.m122991a(ShareLogConstants.CUSTOMER_PLACEMENT_RESPONSE, str6 != null ? str6 : "")), null, 4, null);
    }
}
