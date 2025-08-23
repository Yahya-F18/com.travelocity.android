package com.expedia.bookings.androidcommon.cookiemanagement;

import kotlin.Metadata;

/* compiled from: CookieManagementRefactorFeatureController.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "", "isMultiProfileWebviewEnabled", "", "isRefactoredEnabledForVrboHAMigration", "isRefactoredEnabledForUserStateManager", "isRefactoredEnabledForAdTrackingController", "isRefactoredEnabledForAnalyticsServiceUtils", "isRefactoredEnabledForCRASTracking", "isRefactoredEnabledForOIPCookieManager", "isRefactoredEnabledForBexApiContextInput", "isCookieMismatchCheckEnabled", "isOIPBacktickDelimiterEnabled", "isDuaidSetByNetworkResponseEnabled", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CookieManagementRefactorFeatureController {
    boolean isCookieMismatchCheckEnabled();

    boolean isDuaidSetByNetworkResponseEnabled();

    boolean isMultiProfileWebviewEnabled();

    boolean isOIPBacktickDelimiterEnabled();

    boolean isRefactoredEnabledForAdTrackingController();

    boolean isRefactoredEnabledForAnalyticsServiceUtils();

    boolean isRefactoredEnabledForBexApiContextInput();

    boolean isRefactoredEnabledForCRASTracking();

    boolean isRefactoredEnabledForOIPCookieManager();

    boolean isRefactoredEnabledForUserStateManager();

    boolean isRefactoredEnabledForVrboHAMigration();
}
