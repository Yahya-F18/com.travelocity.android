package com.expedia.account;

import com.expedia.bookings.androidcommon.signin.AccountTab;

/* loaded from: classes3.dex */
public class Config {
    private AccountSignInListener accountSignInListener;
    private AnalyticsListener analyticsListener;
    String googleClientID;
    private AccountTab initialTab;
    private CharSequence marketingText;
    String recaptchaAPIKey;
    CharSequence rewardsText;
    private AccountService service;
    CharSequence signInMessagingText;
    private CharSequence termsText;
    CharSequence tosText;
    boolean enableGoogleSignIn = false;
    boolean showSpamOptIn = false;
    boolean enableSpamByDefault = false;
    boolean autoEnrollSpamOptIn = false;
    boolean isLoyaltyOptional = false;
    boolean isEnrollInLoyalty = false;
    boolean enableFacebookSignIn = true;
    boolean enableSignInMessaging = false;
    boolean hasUserRewardsEnrollmentCheck = false;
    boolean enableRecaptcha = false;
    boolean shouldShowRewards = false;
    boolean shouldShowLastNameFirst = false;
    boolean enableFooterLayout = false;

    private Config() {
    }

    public static Config build() {
        return new Config();
    }

    public AccountSignInListener getAccountSignInListener() {
        return this.accountSignInListener;
    }

    public AnalyticsListener getAnalyticsListener() {
        return this.analyticsListener;
    }

    public AccountTab getInitialTab() {
        return this.initialTab;
    }

    public boolean getIsFacebookSignInEnabled() {
        return this.enableFacebookSignIn;
    }

    public boolean getIsFooterLayoutEnabled() {
        return this.enableFooterLayout;
    }

    public boolean getIsGoogleSignInEnabled() {
        return this.enableGoogleSignIn;
    }

    public boolean getIsLoyaltyOptional() {
        return this.isLoyaltyOptional;
    }

    public CharSequence getMarketingText() {
        return this.marketingText;
    }

    public AccountService getService() {
        return this.service;
    }

    public boolean getShouldShowLastNameFirst() {
        return this.shouldShowLastNameFirst;
    }

    public boolean getShouldShowRewards() {
        return this.shouldShowRewards;
    }

    public CharSequence getTermsText() {
        return this.termsText;
    }

    public boolean isAutoEnrollSpamOptIn() {
        return this.autoEnrollSpamOptIn;
    }

    public boolean isEnrollInLoyalty() {
        return this.isEnrollInLoyalty;
    }

    public Config setAnalyticsListener(AnalyticsListener analyticsListener) {
        this.analyticsListener = analyticsListener;
        return this;
    }

    public Config setAutoEnrollSpamOptIn(boolean z14) {
        this.autoEnrollSpamOptIn = z14;
        return this;
    }

    public Config setEnableFacebookSignIn(boolean z14) {
        this.enableFacebookSignIn = z14;
        return this;
    }

    public Config setEnableGoogleSignIn(boolean z14) {
        this.enableGoogleSignIn = z14;
        return this;
    }

    public Config setEnableRecaptcha(boolean z14) {
        this.enableRecaptcha = z14;
        return this;
    }

    public Config setEnableSignInMessaging(boolean z14) {
        this.enableSignInMessaging = z14;
        return this;
    }

    public Config setEnrollInLoyalty(boolean z14) {
        this.isEnrollInLoyalty = z14;
        return this;
    }

    public Config setGoogleClientID(String str) {
        this.googleClientID = str;
        return this;
    }

    public Config setInitialTab(AccountTab accountTab) {
        this.initialTab = accountTab;
        return this;
    }

    public Config setIsFooterLayoutEnabled(boolean z14) {
        this.enableFooterLayout = z14;
        return this;
    }

    public Config setIsLoyaltyOptional(boolean z14) {
        this.isLoyaltyOptional = z14;
        return this;
    }

    public Config setListener(AccountSignInListener accountSignInListener) {
        this.accountSignInListener = accountSignInListener;
        return this;
    }

    public Config setMarketingText(CharSequence charSequence) {
        this.marketingText = charSequence;
        return this;
    }

    public Config setPOSEnableSpamByDefault(boolean z14) {
        this.enableSpamByDefault = z14;
        return this;
    }

    public Config setPOSShowSpamOptIn(boolean z14) {
        this.showSpamOptIn = z14;
        return this;
    }

    public Config setRecaptchaAPIKey(String str) {
        this.recaptchaAPIKey = str;
        return this;
    }

    public Config setRewardsText(CharSequence charSequence) {
        this.rewardsText = charSequence;
        return this;
    }

    public Config setService(AccountService accountService) {
        this.service = accountService;
        return this;
    }

    public Config setShouldShowLastNameFirst(boolean z14) {
        this.shouldShowLastNameFirst = z14;
        return this;
    }

    public Config setShouldShowRewards(boolean z14) {
        this.shouldShowRewards = z14;
        return this;
    }

    public Config setSignInMessagingText(CharSequence charSequence) {
        this.signInMessagingText = charSequence;
        return this;
    }

    public Config setTOSText(CharSequence charSequence) {
        this.tosText = charSequence;
        return this;
    }

    public Config setTermsText(CharSequence charSequence) {
        this.termsText = charSequence;
        return this;
    }

    public Config setUserRewardsEnrollmentCheck(boolean z14) {
        this.hasUserRewardsEnrollmentCheck = z14;
        return this;
    }

    public boolean shouldShowSpamOptIn() {
        return this.showSpamOptIn;
    }
}
