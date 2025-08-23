package com.expedia.bookings.activity;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.expedia.account.AccountService;
import com.expedia.account.AccountSignInListener;
import com.expedia.account.AccountView;
import com.expedia.account.AnalyticsListener;
import com.expedia.account.C9510R;
import com.expedia.account.Config;
import com.expedia.account.FooterLayoutUrlCallBacks;
import com.expedia.account.SignInBrandOptions;
import com.expedia.account.constants.AccountLibConstants;
import com.expedia.account.data.GoogleSignInResponse;
import com.expedia.account.onetap.GMSIdentityHelper;
import com.expedia.account.onetap.OneTapBottomSheetLauncher;
import com.expedia.account.onetap.OneTapHelper;
import com.expedia.account.user.IUserStateManager;
import com.expedia.account.util.AndroidSimpleDialogBuilder;
import com.expedia.account.util.Events;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.account.AccountLibActivityViewModel;
import com.expedia.bookings.account.UserLoginStateChangeNotifier;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.receiver.ActivityKillReceiver;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.featureconfig.ProductFlavorUserConfiguration;
import com.expedia.bookings.itin.common.ItinPageUsableTracking;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener;
import com.expedia.bookings.platformfeatures.user.SignInType;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tracking.AdTracker;
import com.expedia.bookings.utils.UserAccountRefresher;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* loaded from: classes3.dex */
public class AccountLibActivity extends AbstractAppCompatActivity implements IUserAccountRefreshListener, FooterLayoutUrlCallBacks {
    private static final String ANDROID_CLIENT_ID = "expedia.app.android.phone";
    private static final String ARG_BUNDLE = "ARG_BUNDLE";
    public static final String ARG_INITIAL_TAB = "ARG_INITIAL_TAB";
    private static final String IS_FROM_APP_LAUNCH = "IS_FROM_APP_LAUNCH";
    AccountService accountService;
    public AccountView accountView;
    GMSIdentityHelper gmsIdentityHelper;
    public ItinPageUsableTracking itinPageUsableTracking;
    NonFatalLogger nonFatalLogger;
    OneTapHelper oneTapHelper;
    IPOSInfoProvider pointOfSaleSource;
    ProductFlavourFeatureConfig productFlavourFeatureConfig;
    UserAccountRefresher userAccountRefresher;
    UserLoginStateChangeNotifier userLoginStateChangeNotifier;
    IUserStateManager userStateManager;
    private AccountLibActivityViewModel viewModel;
    protected AccountTab initialTab = AccountTab.SIGN_IN;
    private Listener listener = new Listener();
    private NavigationListener navigationListener = new NavigationListener();
    protected ActivityKillReceiver killReceiver = new ActivityKillReceiver(this);
    InterfaceC80856x<GoogleSignInResponse> googleSignInResponseObserver = new InterfaceC80856x<GoogleSignInResponse>() { // from class: com.expedia.bookings.activity.AccountLibActivity.1
        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            AccountLibActivity.this.onGoogleSignInFailed(th4.getMessage());
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(GoogleSignInResponse googleSignInResponse) {
            if (!googleSignInResponse.isSuccess()) {
                AccountLibActivity.this.onGoogleSignInFailed(googleSignInResponse.getErrorCode());
            } else {
                AccountLibActivity.this.accountView.config.getAccountSignInListener().onSignInSuccessful();
                AccountLibActivity.this.analyticsListener.googleSignInSucceeded();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        }
    };
    public AnalyticsListener analyticsListener = new AnalyticsListener() { // from class: com.expedia.bookings.activity.AccountLibActivity.3
        @Override // com.expedia.account.AnalyticsListener
        public void accountCreationAttemptWithPreexistingEmail(boolean z14, boolean z15) {
            OmnitureTracking.trackEmailPrompt();
            OmnitureTracking.trackEmailPromptChoice(z14);
        }

        @Override // com.expedia.account.AnalyticsListener
        public void createAccountTabClicked() {
            OmnitureTracking.trackCreateAccountTabClicked();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void createButtonClicked() {
            OmnitureTracking.trackCreateAccountButtonClicked();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void facebookSignInButtonClicked() {
            OmnitureTracking.trackFacebookSignInClicked();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void googleOneTapAccountSelected() {
            OmnitureTracking.trackGoogleOneTapClick();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void googleSignInButtonClicked() {
            OmnitureTracking.trackGoogleSignInClicked();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void googleSignInFailed(String str) {
            OmnitureTracking.trackSignInError(str);
        }

        @Override // com.expedia.account.AnalyticsListener
        public void googleSignInSucceeded() {
            OmnitureTracking.trackGoogleSignInSuccess();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void signInButtonClicked() {
            OmnitureTracking.trackEmailSignInButtonClicked();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void signInSucceeded() {
            OmnitureTracking.trackSignInSuccess();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void signInTabClicked() {
            OmnitureTracking.trackSignInTabClicked();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void userExplicitlyModifiedMarketingOptIn(boolean z14) {
            OmnitureTracking.trackMarketingOptIn(z14);
        }

        @Override // com.expedia.account.AnalyticsListener
        public void userReceivedErrorOnAccountCreationAttempt(String str) {
            OmnitureTracking.trackAccountCreationError(str);
        }

        @Override // com.expedia.account.AnalyticsListener
        public void userReceivedErrorOnSignInAttempt(String str) {
            OmnitureTracking.trackSignInError(str);
        }

        @Override // com.expedia.account.AnalyticsListener
        public void userSucceededInCreatingAccount(boolean z14) {
            OmnitureTracking.trackAccountCreateSuccess(z14);
        }

        @Override // com.expedia.account.AnalyticsListener
        public void userViewedLoginPage() {
            OmnitureTracking.trackLoginScreen();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void userViewedNameEntering() {
            OmnitureTracking.trackLoginCreateUsername();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void userViewedPasswordEntering() {
            OmnitureTracking.trackLoginCreatePassword();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void userViewedSinglePage() {
            OmnitureTracking.trackSinglePage();
        }

        @Override // com.expedia.account.AnalyticsListener
        public void userViewedTosPage() {
            OmnitureTracking.trackLoginTOS();
        }
    };

    public class NavigationListener implements View.OnClickListener {
        public NavigationListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccountLibActivity.this.finish();
        }
    }

    private Config buildConfigBasedOnBrand(AccountService accountService) {
        SignInBrandOptions signinPreferences = ProductFlavorUserConfiguration.getInstance().getSigninPreferences(this, this.pointOfSaleSource);
        IPointOfSale pointOfSale = PointOfSale.getPointOfSale(this);
        return Config.build().setInitialTab(this.initialTab).setService(accountService).setPOSEnableSpamByDefault(pointOfSale.shouldEnableMarketingOptInByDefault()).setPOSShowSpamOptIn(pointOfSale.shouldShowMarketingOptIn()).setAutoEnrollSpamOptIn(pointOfSale.shouldAutoEnrollMarketingOptIn()).setEnableGoogleSignIn(isGoogleSignInEnabled()).setEnableFacebookSignIn(ProductFlavorFeatureConfiguration.getInstance().isFacebookLoginIntegrationEnabled()).setListener(this.listener).setMarketingText(signinPreferences.getMarketingText()).setAnalyticsListener(this.analyticsListener).setGoogleClientID(getString(C9869R.string.google_client_id)).setIsLoyaltyOptional(signinPreferences.getIsLoyaltyOptional()).setTermsText(signinPreferences.getTermsAndConditionsText()).setShouldShowRewards(pointOfSale.shouldShowRewards()).setShouldShowLastNameFirst(pointOfSale.shouldShowLastNameFirst().booleanValue()).setEnrollInLoyalty(pointOfSale.isEnrollInLoyalty()).setIsFooterLayoutEnabled(isFooterLayoutEnabled().booleanValue()).setEnableRecaptcha(true).setRecaptchaAPIKey(getString(C9869R.string.recaptcha_sdk_site_key));
    }

    public static Bundle createArgumentsBundle(AccountTab accountTab) {
        Bundle bundle = new Bundle();
        bundle.putString(ARG_INITIAL_TAB, accountTab.name());
        return bundle;
    }

    public static Intent createIntent(Context context, Bundle bundle) {
        Intent intent = new Intent(context, (Class<?>) AccountLibActivity.class);
        if (bundle != null) {
            intent.putExtra(ARG_BUNDLE, bundle);
        }
        return intent;
    }

    private void handleGoogleOneTapSignIn(Intent intent) {
        this.analyticsListener.googleOneTapAccountSelected();
        try {
            SignInCredential signInCredentialFromIntent = this.gmsIdentityHelper.getSignInClient(this).getSignInCredentialFromIntent(intent);
            String googleIdToken = signInCredentialFromIntent.getGoogleIdToken();
            String id4 = signInCredentialFromIntent.getId();
            String password = signInCredentialFromIntent.getPassword();
            if (googleIdToken != null) {
                this.accountService.googleSignIn(googleIdToken, ANDROID_CLIENT_ID).subscribe(this.googleSignInResponseObserver);
            } else if (password != null) {
                Events.post(new Events.AccountSignInButtonClicked(id4, password));
            }
        } catch (ApiException e14) {
            if (e14.getStatusCode() == 16) {
                this.viewModel.setShowOneTapSignInCompletion(false);
            }
            Log.m40555e("Account sign in failed with message: " + e14.getMessage() + "and status code: " + e14.getStatusCode());
            if (e14.getStatusCode() != 16) {
                showGoogleSignInGenericError();
            }
        }
    }

    private Boolean isFooterLayoutEnabled() {
        return Boolean.valueOf(this.productFlavourFeatureConfig.isEbookersBrand() || this.productFlavourFeatureConfig.isMrJetBrand());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$showSignOutBannerIfApplicable$0(String str) {
        showLogoutBannerAndSetText(str);
        return Unit.f159932a;
    }

    private void onAccountRefreshCallbackReceived() {
        this.userStateManager.addUserToAccountManager(this.userStateManager.getUserSource().getUser());
        if (this.userStateManager.isUserAuthenticated()) {
            if (this.userStateManager.getSignInType() == SignInType.FACEBOOK_SIGN_IN) {
                OmnitureTracking.trackSignInSuccess();
            }
            AdTracker.trackLogin();
            this.userLoginStateChangeNotifier.notifyStateChange(true);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGoogleSignInFailed(String str) {
        this.analyticsListener.googleSignInFailed(str);
        showGoogleSignInGenericError();
    }

    private void setupAccountViewBasedOnBrand(AccountService accountService) {
        this.accountView.setVisibility(0);
        this.accountView.setNavigationOnClickListener(this.navigationListener);
        this.accountView.setupConfig(buildConfigBasedOnBrand(accountService));
        this.accountView.setFooterPosUrls(this.pointOfSaleSource.getFooterPosUrls(), this);
        if (this.viewModel.isOneTapSignInEligible()) {
            this.oneTapHelper.triggerOneTapSignIn(this, this.viewModel.oneTapSuccessCallback(), this.viewModel.oneTapFailureCallback());
        }
    }

    private void showGoogleSignInGenericError() {
        new AndroidSimpleDialogBuilder(this).showSimpleDialog(C9510R.string.acct__Sign_in_failed_TITLE, C9510R.string.acct__Sign_in_failed_generic, R.string.ok, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.activity.AccountLibActivity.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
    }

    private void showLogoutBannerAndSetText(String str) {
        Log.m40552d("AUTH_REFRESH", "Showing message: " + str);
        this.accountView.getSignInLayout().getForcedLogoutMessagingBanner().setBody(str);
        this.accountView.getSignInLayout().getForcedLogoutMessagingBanner().setVisibility(0);
        this.viewModel.trackBannerDisplayed(str);
    }

    private void showSignOutBannerIfApplicable(boolean z14) {
        if (z14) {
            this.viewModel.setSignOutErrorBannerTextCompletion(new Function1() { // from class: com.expedia.bookings.activity.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.f47299d.lambda$showSignOutBannerIfApplicable$0((String) obj);
                }
            });
            this.viewModel.listenToAuthRefreshIfApplicable();
        }
    }

    public void handleGoogleSignIn(Task<GoogleSignInAccount> task) throws Throwable {
        try {
            this.accountService.googleSignIn(task.getResult(ApiException.class).getIdToken(), ANDROID_CLIENT_ID).subscribe(this.googleSignInResponseObserver);
        } catch (ApiException e14) {
            Log.m40555e("Account sign in failed with message: " + e14.getMessage() + "and status code: " + e14.getStatusCode());
            StringBuilder sb4 = new StringBuilder();
            sb4.append("ApiException code:");
            sb4.append(e14.getStatusCode());
            this.analyticsListener.googleSignInFailed(sb4.toString());
            if (e14.getStatusCode() != 13) {
                showGoogleSignInGenericError();
            }
        }
    }

    public boolean isGoogleSignInEnabled() {
        return ProductFlavorFeatureConfiguration.getInstance().isGoogleSignInEnabled() && !getString(C9869R.string.google_client_id).isEmpty();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i14, int i15, Intent intent) throws Throwable {
        super.onActivityResult(i14, i15, intent);
        if (i14 == AccountLibConstants.GOOGLE_SIGN_IN_REQUEST_CODE) {
            handleGoogleSignIn(GoogleSignIn.getSignedInAccountFromIntent(intent));
        } else if (i14 == AccountLibConstants.GOOGLE_ONE_TAP_SIGN_IN_REQUEST_CODE && i15 != 0 && this.viewModel.isGoogleOneTapEnabled()) {
            handleGoogleOneTapSignIn(intent);
        }
        this.accountView.onActivityResult(i14, i15, intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.accountView.isOnSignInPage()) {
            super.onBackPressed();
        } else {
            this.accountView.cancelFacebookLinkAccountsView();
        }
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z14;
        this.killReceiver.onCreate();
        super.onCreate(bundle);
        setRequestedOrientation(1);
        Intent intent = getIntent();
        if (intent.hasExtra(ARG_BUNDLE)) {
            Bundle bundleExtra = intent.getBundleExtra(ARG_BUNDLE);
            if (bundleExtra.containsKey(ARG_INITIAL_TAB)) {
                this.initialTab = AccountTab.valueOf(bundleExtra.getString(ARG_INITIAL_TAB));
            }
            z14 = bundleExtra.getBoolean(IS_FROM_APP_LAUNCH);
        } else {
            z14 = false;
        }
        setContentView(C9869R.layout.account_lib_activity);
        AccountView accountView = (AccountView) findViewById(C9869R.id.account_view);
        this.accountView = accountView;
        accountView.viewModel = this.viewModel.getAccountViewViewModel();
        setupAccountViewBasedOnBrand(this.accountService);
        this.analyticsListener.userViewedLoginPage();
        this.userAccountRefresher.addUserAccountRefreshListener(this);
        showSignOutBannerIfApplicable(z14);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.userAccountRefresher.removeUserAccountRefreshListener(this);
        this.killReceiver.onDestroy();
    }

    @Override // com.expedia.account.FooterLayoutUrlCallBacks
    public void onSelection(String str, String str2) {
        WebViewActivity.IntentBuilder intentBuilder = new WebViewActivity.IntentBuilder(this);
        intentBuilder.setUrl(str);
        intentBuilder.setTitle(str2);
        intentBuilder.setAllowMobileRedirects(false);
        intentBuilder.setDomStorage(true);
        intentBuilder.setUseWideViewPort(true);
        intentBuilder.setHandleBack(true);
        intentBuilder.setRetryOnFailure(true);
        startActivity(intentBuilder.getIntent());
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshFailed() {
        onAccountRefreshCallbackReceived();
    }

    @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
    public void onUserAccountRefreshed() {
        onAccountRefreshCallbackReceived();
    }

    public void setOneTapBottomSheetLauncher(OneTapBottomSheetLauncher oneTapBottomSheetLauncher) {
        this.viewModel.setOneTapBottomSheetLauncher(oneTapBottomSheetLauncher);
    }

    public void setViewModel(AccountLibActivityViewModel accountLibActivityViewModel) {
        this.viewModel = accountLibActivityViewModel;
    }

    public class Listener implements AccountSignInListener {
        public Listener() {
        }

        @Override // com.expedia.account.AccountSignInListener
        public void onForgotPassword() {
            WebViewActivity.IntentBuilder intentBuilder = new WebViewActivity.IntentBuilder(AccountLibActivity.this);
            intentBuilder.setUrl(PointOfSale.getPointOfSale(AccountLibActivity.this).getForgotPasswordUrl());
            intentBuilder.setTitle(AccountLibActivity.this.getString(C9869R.string.title_forgot_password));
            AccountLibActivity.this.startActivity(intentBuilder.getIntent());
        }

        @Override // com.expedia.account.AccountSignInListener
        public void onGenericSignInError(@NonNull Throwable th4) {
            AccountLibActivity.this.nonFatalLogger.logException(th4);
        }

        @Override // com.expedia.account.AccountSignInListener
        public void onRecaptchaError(Throwable th4) {
            AccountLibActivity.this.nonFatalLogger.logException(th4);
        }

        @Override // com.expedia.account.AccountSignInListener
        public void onSignInCancelled() {
            AccountLibActivity.this.finish();
        }

        @Override // com.expedia.account.AccountSignInListener
        public void onSignInSuccessful() {
            AccountLibActivity.this.userAccountRefresher.fetchAccountInfo();
            ItinPageUsableTracking itinPageUsableTracking = AccountLibActivity.this.itinPageUsableTracking;
            if (itinPageUsableTracking != null) {
                itinPageUsableTracking.markSuccessfulStartTime(System.currentTimeMillis());
            }
        }

        @Override // com.expedia.account.AccountSignInListener
        public void onFacebookSignInSuccess() {
        }
    }
}
