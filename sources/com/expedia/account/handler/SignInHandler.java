package com.expedia.account.handler;

import android.R;
import com.expedia.account.AccountService;
import com.expedia.account.AccountSignInListener;
import com.expedia.account.AnalyticsListener;
import com.expedia.account.C9510R;
import com.expedia.account.ViewWithLoadingIndicator;
import com.expedia.account.data.Error;
import com.expedia.account.data.ErrorCode;
import com.expedia.account.data.MFAAccountErrorResponse;
import com.expedia.account.data.MFAAccountResponse;
import com.expedia.account.recaptcha.RecaptchaError;
import com.expedia.account.recaptcha.RecaptchaHandler;
import com.expedia.account.signin.MFAFailure;
import com.expedia.account.signin.MFASuccess;
import com.expedia.account.tracking.SignInTracking;
import com.expedia.account.util.SimpleDialogBuilder;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.google.gson.C19427e;
import com.google.gson.JsonSyntaxException;
import io.reactivex.rxjava3.observers.AbstractC35180d;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* compiled from: SignInHandler.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001:\u0001@Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010$J\u0017\u0010)\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J%\u00102\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b4\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00107R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00108R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00109R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010:R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010;R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010<R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010=R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010>R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010?¨\u0006A"}, m122960d2 = {"Lcom/expedia/account/handler/SignInHandler;", "Lcom/expedia/account/recaptcha/RecaptchaHandler;", "Lcom/expedia/account/util/SimpleDialogBuilder;", "dialogBuilder", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "networkConnectivity", "", "email", "password", "Lcom/expedia/account/ViewWithLoadingIndicator;", "loadingView", "Lcom/expedia/account/handler/MFAErrorHandler;", "mfaErrorHandler", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "eventLogger", "Lcom/expedia/account/tracking/SignInTracking;", "tracking", "Lcom/expedia/account/AccountService;", "accountService", "Lcom/expedia/account/AccountSignInListener;", "accountSignInListener", "Lcom/expedia/account/AnalyticsListener;", "analyticsListener", "<init>", "(Lcom/expedia/account/util/SimpleDialogBuilder;Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/account/ViewWithLoadingIndicator;Lcom/expedia/account/handler/MFAErrorHandler;Lcom/google/gson/e;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/account/tracking/SignInTracking;Lcom/expedia/account/AccountService;Lcom/expedia/account/AccountSignInListener;Lcom/expedia/account/AnalyticsListener;)V", "Lcom/expedia/account/handler/SignInHandler$SignInType;", "type", "Lio/reactivex/rxjava3/observers/d;", "Lretrofit2/Response;", "Lcom/expedia/account/data/MFAAccountResponse;", "createMFASignInObserver", "(Lcom/expedia/account/handler/SignInHandler$SignInType;)Lio/reactivex/rxjava3/observers/d;", "", "doSignInSuccessful", "()V", "showRecaptchaError", "showRecaptchaNetworkFailure", "showSignInErrorDialog", "recaptchaResponseToken", "onRecaptchaSuccess", "(Ljava/lang/String;)V", "Lcom/expedia/account/recaptcha/RecaptchaError;", "errorCode", "onRecaptchaFailure", "(Lcom/expedia/account/recaptcha/RecaptchaError;)V", "token", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "rToken", "verify", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "doSignIn", "Lcom/expedia/account/util/SimpleDialogBuilder;", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "Ljava/lang/String;", "Lcom/expedia/account/ViewWithLoadingIndicator;", "Lcom/expedia/account/handler/MFAErrorHandler;", "Lcom/google/gson/e;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/account/tracking/SignInTracking;", "Lcom/expedia/account/AccountService;", "Lcom/expedia/account/AccountSignInListener;", "Lcom/expedia/account/AnalyticsListener;", "SignInType", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SignInHandler implements RecaptchaHandler {
    public static final int $stable = 8;

    @NotNull
    private final AccountService accountService;

    @NotNull
    private final AccountSignInListener accountSignInListener;

    @NotNull
    private final AnalyticsListener analyticsListener;

    @NotNull
    private final SimpleDialogBuilder dialogBuilder;

    @NotNull
    private final String email;

    @NotNull
    private final SystemEventLogger eventLogger;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final ViewWithLoadingIndicator loadingView;

    @NotNull
    private final MFAErrorHandler mfaErrorHandler;

    @NotNull
    private final NetworkConnectivity networkConnectivity;

    @NotNull
    private final String password;

    @NotNull
    private final SignInTracking tracking;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SignInHandler.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\u0004j\u0002\b\u0005¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/account/handler/SignInHandler$SignInType;", "", "<init>", "(Ljava/lang/String;I)V", OneKeyLoyaltyFragment.SIGN_IN, "VERIFY", "trackSuccess", "", "tracking", "Lcom/expedia/account/tracking/SignInTracking;", "taskName", "", "getTaskName", "()Ljava/lang/String;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SignInType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SignInType[] $VALUES;
        public static final SignInType SIGN_IN = new SIGN_IN(OneKeyLoyaltyFragment.SIGN_IN, 0);
        public static final SignInType VERIFY = new VERIFY("VERIFY", 1);

        /* compiled from: SignInHandler.kt */
        @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"com/expedia/account/handler/SignInHandler.SignInType.SIGN_IN", "Lcom/expedia/account/handler/SignInHandler$SignInType;", "trackSuccess", "", "tracking", "Lcom/expedia/account/tracking/SignInTracking;", "taskName", "", "getTaskName", "()Ljava/lang/String;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class SIGN_IN extends SignInType {

            @NotNull
            private final String taskName;

            public SIGN_IN(String str, int i14) {
                super(str, i14, null);
                this.taskName = "SignIn";
            }

            @Override // com.expedia.account.handler.SignInHandler.SignInType
            @NotNull
            public String getTaskName() {
                return this.taskName;
            }

            @Override // com.expedia.account.handler.SignInHandler.SignInType
            public void trackSuccess(@NotNull SignInTracking tracking) {
                Intrinsics.checkNotNullParameter(tracking, "tracking");
                tracking.signInSuccess();
            }
        }

        /* compiled from: SignInHandler.kt */
        @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"com/expedia/account/handler/SignInHandler.SignInType.VERIFY", "Lcom/expedia/account/handler/SignInHandler$SignInType;", "trackSuccess", "", "tracking", "Lcom/expedia/account/tracking/SignInTracking;", "taskName", "", "getTaskName", "()Ljava/lang/String;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class VERIFY extends SignInType {

            @NotNull
            private final String taskName;

            public VERIFY(String str, int i14) {
                super(str, i14, null);
                this.taskName = "Verify";
            }

            @Override // com.expedia.account.handler.SignInHandler.SignInType
            @NotNull
            public String getTaskName() {
                return this.taskName;
            }

            @Override // com.expedia.account.handler.SignInHandler.SignInType
            public void trackSuccess(@NotNull SignInTracking tracking) {
                Intrinsics.checkNotNullParameter(tracking, "tracking");
                tracking.verifySuccess();
            }
        }

        private static final /* synthetic */ SignInType[] $values() {
            return new SignInType[]{SIGN_IN, VERIFY};
        }

        static {
            SignInType[] signInTypeArr$values = $values();
            $VALUES = signInTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(signInTypeArr$values);
        }

        public /* synthetic */ SignInType(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i14);
        }

        @NotNull
        public static EnumEntries<SignInType> getEntries() {
            return $ENTRIES;
        }

        public static SignInType valueOf(String str) {
            return (SignInType) Enum.valueOf(SignInType.class, str);
        }

        public static SignInType[] values() {
            return (SignInType[]) $VALUES.clone();
        }

        @NotNull
        public abstract String getTaskName();

        public abstract void trackSuccess(@NotNull SignInTracking tracking);

        private SignInType(String str, int i14) {
        }
    }

    public SignInHandler(@NotNull SimpleDialogBuilder dialogBuilder, @NotNull NetworkConnectivity networkConnectivity, @NotNull String email, @NotNull String password, @NotNull ViewWithLoadingIndicator loadingView, @NotNull MFAErrorHandler mfaErrorHandler, @NotNull C19427e gson, @NotNull SystemEventLogger eventLogger, @NotNull SignInTracking tracking, @NotNull AccountService accountService, @NotNull AccountSignInListener accountSignInListener, @NotNull AnalyticsListener analyticsListener) {
        Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
        Intrinsics.checkNotNullParameter(networkConnectivity, "networkConnectivity");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        Intrinsics.checkNotNullParameter(mfaErrorHandler, "mfaErrorHandler");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(accountService, "accountService");
        Intrinsics.checkNotNullParameter(accountSignInListener, "accountSignInListener");
        Intrinsics.checkNotNullParameter(analyticsListener, "analyticsListener");
        this.dialogBuilder = dialogBuilder;
        this.networkConnectivity = networkConnectivity;
        this.email = email;
        this.password = password;
        this.loadingView = loadingView;
        this.mfaErrorHandler = mfaErrorHandler;
        this.gson = gson;
        this.eventLogger = eventLogger;
        this.tracking = tracking;
        this.accountService = accountService;
        this.accountSignInListener = accountSignInListener;
        this.analyticsListener = analyticsListener;
    }

    private final AbstractC35180d<Response<MFAAccountResponse>> createMFASignInObserver(final SignInType type) {
        return new AbstractC35180d<Response<MFAAccountResponse>>() { // from class: com.expedia.account.handler.SignInHandler.createMFASignInObserver.1
            @Override // ws3.InterfaceC80832a0
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                SignInHandler.this.loadingView.cancelLoading();
                if (SignInHandler.this.networkConnectivity.hasInternetCapability()) {
                    SignInHandler.this.mfaErrorHandler.handleGeneric().invoke();
                } else {
                    SignInHandler.this.mfaErrorHandler.handleNoConnectivity().invoke();
                }
            }

            @Override // ws3.InterfaceC80832a0
            public void onSuccess(Response<MFAAccountResponse> response) {
                Error error;
                ErrorCode errorCode;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.isSuccessful()) {
                    SignInHandler.this.doSignInSuccessful();
                    type.trackSuccess(SignInHandler.this.tracking);
                    SystemEventLogger.DefaultImpls.log$default(SignInHandler.this.eventLogger, MFASuccess.INSTANCE, C41076s.m123584f(TuplesKt.m122991a(type.getTaskName(), "Success")), null, 4, null);
                    return;
                }
                SignInHandler.this.loadingView.cancelLoading();
                try {
                    C19427e c19427e = SignInHandler.this.gson;
                    ResponseBody responseBodyErrorBody = response.errorBody();
                    MFAAccountErrorResponse mFAAccountErrorResponse = (MFAAccountErrorResponse) c19427e.m53906l(responseBodyErrorBody != null ? responseBodyErrorBody.string() : null, MFAAccountErrorResponse.class);
                    if (mFAAccountErrorResponse != null && (error = (Error) CollectionsKt.firstOrNull(mFAAccountErrorResponse.getErrors())) != null && (errorCode = error.getErrorCode()) != null) {
                        Log.m40552d("SignInHandler", "errorCode " + errorCode);
                    }
                    SignInHandler.this.mfaErrorHandler.handle(mFAAccountErrorResponse, SignInHandler.this.email, SignInHandler.this.password).invoke();
                } catch (JsonSyntaxException unused) {
                    SystemEventLogger.DefaultImpls.log$default(SignInHandler.this.eventLogger, MFAFailure.INSTANCE, C41076s.m123584f(TuplesKt.m122991a(type.getTaskName(), "Parsing of MFAAccountErrorResponse is null because of JsonSyntaxException")), null, 4, null);
                    SignInHandler.this.mfaErrorHandler.handle(null, SignInHandler.this.email, SignInHandler.this.password).invoke();
                } catch (NullPointerException unused2) {
                    SystemEventLogger.DefaultImpls.log$default(SignInHandler.this.eventLogger, MFAFailure.INSTANCE, C41076s.m123584f(TuplesKt.m122991a(type.getTaskName(), "errors is null in MFAAccountErrorResponse")), null, 4, null);
                    SignInHandler.this.mfaErrorHandler.handle(null, SignInHandler.this.email, SignInHandler.this.password).invoke();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doSignInSuccessful() {
        this.analyticsListener.signInSucceeded();
        this.accountSignInListener.onSignInSuccessful();
    }

    private final void showRecaptchaError() {
        this.analyticsListener.userReceivedErrorOnSignInAttempt("Account: recaptcha failure");
        showSignInErrorDialog();
    }

    private final void showRecaptchaNetworkFailure() {
        this.analyticsListener.userReceivedErrorOnSignInAttempt("Account: recaptcha failure");
        SimpleDialogBuilder.DefaultImpls.showSimpleDialog$default(this.dialogBuilder, C9510R.string.acct__Sign_in_failed_TITLE, C10001R.string.network_offline_description_dialog, R.string.ok, null, 8, null);
    }

    private final void showSignInErrorDialog() {
        SimpleDialogBuilder.DefaultImpls.showSimpleDialog$default(this.dialogBuilder, C9510R.string.acct__Sign_in_failed_TITLE, C9510R.string.acct__Sign_in_failed_generic, R.string.ok, null, 8, null);
    }

    public final void doSignIn(String recaptchaResponseToken) {
        this.loadingView.showLoading();
        this.accountService.signIn(this.email, this.password, recaptchaResponseToken).mo255791a(createMFASignInObserver(SignInType.SIGN_IN));
        this.tracking.signInTapped();
    }

    @Override // com.expedia.account.recaptcha.RecaptchaHandler
    public void onRecaptchaFailure(@NotNull RecaptchaError errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (errorCode == RecaptchaError.NETWORK_ERROR) {
            showRecaptchaNetworkFailure();
        } else {
            showRecaptchaError();
        }
    }

    @Override // com.expedia.account.recaptcha.RecaptchaHandler
    public void onRecaptchaSuccess(@NotNull String recaptchaResponseToken) {
        Intrinsics.checkNotNullParameter(recaptchaResponseToken, "recaptchaResponseToken");
        doSignIn(recaptchaResponseToken);
    }

    public final void verify(@NotNull String token, @NotNull String code, @NotNull String rToken) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(rToken, "rToken");
        this.loadingView.showLoading();
        this.accountService.verify(this.email, this.password, token, code, rToken).mo255791a(createMFASignInObserver(SignInType.VERIFY));
        this.tracking.verifyTapped();
    }
}
