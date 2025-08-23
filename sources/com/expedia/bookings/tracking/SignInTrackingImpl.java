package com.expedia.bookings.tracking;

import com.expedia.account.tracking.SignInTracking;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0010H\u0002J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/tracking/SignInTrackingImpl;", "Lcom/expedia/account/tracking/SignInTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "verifyLoad", "", "verifyCancelled", "resendTapped", "resendSuccess", "resendFailed", "signInTapped", "signInSuccess", "signInFailed", "generic", "name", "", "verifyTapped", "verifySuccess", "verifyFailedInvalid", "verifyFailedLimit", "escalateLoad", "escalateCancelled", "escalateTapped", "escalateSuccess", "escalateFailed", "trackAction", "linkEvent", "trackPageLoad", "link", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SignInTrackingImpl extends OmnitureTracking implements SignInTracking {
    public static final int $stable = 0;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String MFAErrorGenericFailure = "App.Account.SignUp.MFAErrorGenericFailure";

    @NotNull
    private static final String MFAErrorInvalidOTP = "App.Account.SignUp.MFAErrorInvalidOTP";

    @NotNull
    private static final String MFAErrorOTPGenerationLimitExceeded = "App.Account.SignUp.MFAErrorOTPGenerationLimitExceeded";

    @NotNull
    private static final String MFAErrorOTPVerificationLimitExceeded = "App.Account.SignUp.MFAErrorOTPVerificationLimitExceeded";

    @NotNull
    private static final String MFAEscalate = "App.Account.SignUp.MFAEscalate";

    @NotNull
    private static final String MFAEscalateCancelled = "App.Account.SignUp.MFAEscalateCancelled";

    @NotNull
    private static final String MFAEscalateFailed = "App.Account.SignUp.MFAEscalateFailure";

    @NotNull
    private static final String MFAEscalateScreenLoaded = "App.Account.SignUp.MFAEscalateScreenLoaded";

    @NotNull
    private static final String MFAEscalateSuccess = "App.Account.SignUp.MFAEscalateSuccess";

    @NotNull
    private static final String MFAResendOTP = "App.Account.SignUp.MFAResendOTP";

    @NotNull
    private static final String MFAResendOTPSuccess = "App.Account.SignUp.MFAResendOTPSuccess";

    @NotNull
    private static final String MFAScreenLoaded = "App.Account.SignUp.MFAScreenLoaded";

    @NotNull
    private static final String MFASignInOTP = "App.Account.SignUp.MFASignInOTP";

    @NotNull
    private static final String MFASignInOTPFailure = "App.Account.SignUp.MFASignInOTPFailure";

    @NotNull
    private static final String MFASignInOTPSuccess = "App.Account.SignUp.MFASignInOTPSuccess";

    @NotNull
    private static final String MFAVerifyCancelled = "App.Account.SignUp.MFAVerifyCancelled";

    @NotNull
    private static final String MFAVerifyOTP = "App.Account.SignUp.MFAVerifyOTP";

    @NotNull
    private static final String MFAVerifyOTPSuccess = "App.Account.SignUp.MFAVerifyOTPSuccess";

    @NotNull
    private static final String SIGN_IN_ACTION = "Sign in Action";

    @NotNull
    private static final String SIGN_IN_PREFIX = "App.Account.SignUp.";

    /* compiled from: SignInTrackingImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/tracking/SignInTrackingImpl$Companion;", "", "<init>", "()V", "SIGN_IN_ACTION", "", "SIGN_IN_PREFIX", "MFAScreenLoaded", "MFASignInOTP", "MFASignInOTPSuccess", "MFASignInOTPFailure", "MFAVerifyCancelled", "MFAResendOTP", "MFAResendOTPSuccess", "MFAErrorOTPGenerationLimitExceeded", "MFAErrorGenericFailure", "MFAVerifyOTP", "MFAVerifyOTPSuccess", "MFAErrorInvalidOTP", "MFAErrorOTPVerificationLimitExceeded", "MFAEscalateScreenLoaded", "MFAEscalateCancelled", "MFAEscalate", "MFAEscalateSuccess", "MFAEscalateFailed", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void trackAction(String linkEvent) {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(linkEvent), SIGN_IN_ACTION, null, false, null, 14, null);
    }

    private final void trackPageLoad(String link) {
        OmnitureTracking.createTrackPageLoadEventBase(link).track();
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void escalateCancelled() {
        trackAction(MFAEscalateCancelled);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void escalateFailed() {
        trackAction(MFAEscalateFailed);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void escalateLoad() {
        trackPageLoad(MFAEscalateScreenLoaded);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void escalateSuccess() {
        trackAction(MFAEscalateSuccess);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void escalateTapped() {
        trackAction(MFAEscalate);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void generic(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        trackAction("App.Account.SignUp.MFAErrorGenericFailure_" + name);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void resendFailed() {
        trackAction(MFAErrorOTPGenerationLimitExceeded);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void resendSuccess() {
        trackAction(MFAResendOTPSuccess);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void resendTapped() {
        trackAction(MFAResendOTP);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void signInFailed() {
        trackAction(MFASignInOTPFailure);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void signInSuccess() {
        trackAction(MFASignInOTPSuccess);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void signInTapped() {
        trackAction(MFASignInOTP);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void verifyCancelled() {
        trackAction(MFAVerifyCancelled);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void verifyFailedInvalid() {
        trackAction(MFAErrorInvalidOTP);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void verifyFailedLimit() {
        trackAction(MFAErrorOTPVerificationLimitExceeded);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void verifyLoad() {
        trackPageLoad(MFAScreenLoaded);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void verifySuccess() {
        trackAction(MFAVerifyOTPSuccess);
    }

    @Override // com.expedia.account.tracking.SignInTracking
    public void verifyTapped() {
        trackAction(MFAVerifyOTP);
    }
}
