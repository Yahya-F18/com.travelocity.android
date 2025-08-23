package com.expedia.account;

/* loaded from: classes3.dex */
public interface AnalyticsListener {
    void accountCreationAttemptWithPreexistingEmail(boolean z14, boolean z15);

    void createAccountTabClicked();

    void createButtonClicked();

    void facebookSignInButtonClicked();

    void googleOneTapAccountSelected();

    void googleSignInButtonClicked();

    void googleSignInFailed(String str);

    void googleSignInSucceeded();

    void signInButtonClicked();

    void signInSucceeded();

    void signInTabClicked();

    void userExplicitlyModifiedMarketingOptIn(boolean z14);

    void userReceivedErrorOnAccountCreationAttempt(String str);

    void userReceivedErrorOnSignInAttempt(String str);

    void userSucceededInCreatingAccount(boolean z14);

    void userViewedLoginPage();

    void userViewedNameEntering();

    void userViewedPasswordEntering();

    void userViewedSinglePage();

    void userViewedTosPage();
}
