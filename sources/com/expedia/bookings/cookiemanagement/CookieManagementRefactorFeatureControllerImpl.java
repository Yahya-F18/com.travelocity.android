package com.expedia.bookings.cookiemanagement;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieManagementRefactorFeatureControllerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/cookiemanagement/CookieManagementRefactorFeatureControllerImpl;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "isMultiProfileWebviewEnabled", "", "isRefactoredEnabledForVrboHAMigration", "isRefactoredEnabledForUserStateManager", "isRefactoredEnabledForAdTrackingController", "isRefactoredEnabledForAnalyticsServiceUtils", "isRefactoredEnabledForCRASTracking", "isRefactoredEnabledForOIPCookieManager", "isRefactoredEnabledForBexApiContextInput", "isCookieMismatchCheckEnabled", "isOIPBacktickDelimiterEnabled", "isDuaidSetByNetworkResponseEnabled", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CookieManagementRefactorFeatureControllerImpl implements CookieManagementRefactorFeatureController {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public CookieManagementRefactorFeatureControllerImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isCookieMismatchCheckEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_COOKIE_MISMATCH_CHECKER, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isDuaidSetByNetworkResponseEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_RESP_HEADER_SET_DUAID, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isMultiProfileWebviewEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_MULTIPROFILE, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isOIPBacktickDelimiterEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_OIP_BACKTICK_DELIMITER, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isRefactoredEnabledForAdTrackingController() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_ADTRACKING_CONTROLLER, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isRefactoredEnabledForAnalyticsServiceUtils() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_ANALYTICS_SERVICE_UTILS, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isRefactoredEnabledForBexApiContextInput() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_BEX_API_CONTEXT_INPUT, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isRefactoredEnabledForCRASTracking() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_CRAS_TRACKING_UTIL, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isRefactoredEnabledForOIPCookieManager() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_OIP_COOKIE_MANAGER, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isRefactoredEnabledForUserStateManager() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_USER_STATE_MANAGER, false, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController
    public boolean isRefactoredEnabledForVrboHAMigration() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.COOKIESTORE_REFACTOR_VRBO_HA_MIGRATION, false, 2, null);
    }
}
