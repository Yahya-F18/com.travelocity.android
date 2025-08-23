package com.expedia.bookings.androidcommon.tracking;

import kotlin.Metadata;

/* compiled from: InAppReviewTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b \bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/tracking/InAppReviewTracking;", "", "trackPromptShownInHomeScreen", "", "trackClickCancelInHomeScreen", "trackClickSubmitInHomeScreen", "trackClickOneStarInHomeScreen", "trackClickTwoStarInHomeScreen", "trackClickThreeStarInHomeScreen", "trackClickFourStarInHomeScreen", "trackClickFiveStarInHomeScreen", "trackPromptShownInPostPurchase", "trackClickCancelInPostPurchase", "trackClickSubmitInPostPurchase", "trackClickOneStarInPostPurchase", "trackClickTwoStarInPostPurchase", "trackClickThreeStarInPostPurchase", "trackClickFourStarInPostPurchase", "trackClickFiveStarInPostPurchase", "trackPromptShownInTripBoardCreation", "trackClickCancelInTripBoardCreation", "trackClickSubmitInTripBoardCreation", "trackClickOneStarInTripBoardCreation", "trackClickTwoStarInTripBoardCreation", "trackClickThreeStarInTripBoardCreation", "trackClickFourStarInTripBoardCreation", "trackClickFiveStarInTripBoardCreation", "trackPromptShownInFlightPriceTracking", "trackClickCancelInFlightPriceTracking", "trackClickSubmitInFlightPriceTracking", "trackClickOneStarInFlightPriceTracking", "trackClickTwoStarInFlightPriceTracking", "trackClickThreeStarInFlightPriceTracking", "trackClickFourStarInFlightPriceTracking", "trackClickFiveStarInFlightPriceTracking", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface InAppReviewTracking {
    void trackClickCancelInFlightPriceTracking();

    void trackClickCancelInHomeScreen();

    void trackClickCancelInPostPurchase();

    void trackClickCancelInTripBoardCreation();

    void trackClickFiveStarInFlightPriceTracking();

    void trackClickFiveStarInHomeScreen();

    void trackClickFiveStarInPostPurchase();

    void trackClickFiveStarInTripBoardCreation();

    void trackClickFourStarInFlightPriceTracking();

    void trackClickFourStarInHomeScreen();

    void trackClickFourStarInPostPurchase();

    void trackClickFourStarInTripBoardCreation();

    void trackClickOneStarInFlightPriceTracking();

    void trackClickOneStarInHomeScreen();

    void trackClickOneStarInPostPurchase();

    void trackClickOneStarInTripBoardCreation();

    void trackClickSubmitInFlightPriceTracking();

    void trackClickSubmitInHomeScreen();

    void trackClickSubmitInPostPurchase();

    void trackClickSubmitInTripBoardCreation();

    void trackClickThreeStarInFlightPriceTracking();

    void trackClickThreeStarInHomeScreen();

    void trackClickThreeStarInPostPurchase();

    void trackClickThreeStarInTripBoardCreation();

    void trackClickTwoStarInFlightPriceTracking();

    void trackClickTwoStarInHomeScreen();

    void trackClickTwoStarInPostPurchase();

    void trackClickTwoStarInTripBoardCreation();

    void trackPromptShownInFlightPriceTracking();

    void trackPromptShownInHomeScreen();

    void trackPromptShownInPostPurchase();

    void trackPromptShownInTripBoardCreation();
}
