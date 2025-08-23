package com.expedia.account.handler;

import android.R;
import android.app.Activity;
import androidx.fragment.app.FragmentManager;
import com.expedia.account.C9510R;
import com.expedia.account.data.Error;
import com.expedia.account.data.ErrorCode;
import com.expedia.account.data.MFAAccountErrorResponse;
import com.expedia.account.data.MFAEscalate;
import com.expedia.account.data.MFAVerification;
import com.expedia.account.signin.MFAActivityIntentMaker;
import com.expedia.account.signin.MFAFailure;
import com.expedia.account.signin.MFAState;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.account.util.SimpleDialogBuilder;
import com.expedia.android.design.component.dialog.UDSDialog;
import com.expedia.android.design.component.dialog.helper.UDSDialogDefaultHelper;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.UDSDialogBuilder;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.expedia.cars.utils.ReqResponseLog;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MFAErrorHandler.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J-\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b-\u0010!J\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b.\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00105R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00107R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00108R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00109R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010:R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010;R\u001a\u0010<\u001a\u00020(8\u0006X\u0086D¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"Lcom/expedia/account/handler/MFAErrorHandler;", "", "Landroid/app/Activity;", "context", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "intentFactory", "Lcom/google/gson/e;", "gson", "Lcom/expedia/account/signin/MFAActivityIntentMaker;", "intentMaker", "Lcom/expedia/account/util/SimpleDialogBuilder;", "dialogBuilder", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemLogger", "Lcom/expedia/account/handler/SignInTrackingHandler;", "trackingHandler", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/utils/UDSDialogBuilder;", "udsDialogBuilder", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogDefaultHelper;", "udsDialogHelperImpl", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "<init>", "(Landroid/app/Activity;Lcom/expedia/bookings/utils/intent/IntentFactory;Lcom/google/gson/e;Lcom/expedia/account/signin/MFAActivityIntentMaker;Lcom/expedia/account/util/SimpleDialogBuilder;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/account/handler/SignInTrackingHandler;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Landroidx/fragment/app/FragmentManager;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/utils/UDSDialogBuilder;Lcom/expedia/android/design/component/dialog/helper/UDSDialogDefaultHelper;Lcom/expedia/bookings/androidcommon/utils/UriProvider;)V", "Lkotlin/Function0;", "", "handleNeedsUpdate", "()Lkotlin/jvm/functions/Function0;", "", "errorMessage", "errorDialogCompletion", "(I)Lkotlin/jvm/functions/Function0;", "Lcom/expedia/account/data/MFAAccountErrorResponse;", ReqResponseLog.KEY_RESPONSE, "", "email", "password", "handle", "(Lcom/expedia/account/data/MFAAccountErrorResponse;Ljava/lang/String;Ljava/lang/String;)Lkotlin/jvm/functions/Function0;", "handleGeneric", "handleNoConnectivity", "Landroid/app/Activity;", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "Lcom/google/gson/e;", "Lcom/expedia/account/signin/MFAActivityIntentMaker;", "Lcom/expedia/account/util/SimpleDialogBuilder;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/account/handler/SignInTrackingHandler;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Landroidx/fragment/app/FragmentManager;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/utils/UDSDialogBuilder;", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogDefaultHelper;", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "mfaError", "Ljava/lang/String;", "getMfaError", "()Ljava/lang/String;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MFAErrorHandler {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final Activity context;

    @NotNull
    private final SimpleDialogBuilder dialogBuilder;

    @NotNull
    private final FragmentManager fragmentManager;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final IntentFactory intentFactory;

    @NotNull
    private final MFAActivityIntentMaker intentMaker;

    @NotNull
    private final String mfaError;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemEventLogger systemLogger;

    @NotNull
    private final SignInTrackingHandler trackingHandler;

    @NotNull
    private final UDSDialogBuilder udsDialogBuilder;

    @NotNull
    private final UDSDialogDefaultHelper udsDialogHelperImpl;

    @NotNull
    private final UriProvider uriProvider;

    /* compiled from: MFAErrorHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            try {
                iArr[ErrorCode.MFA_VERIFICATION_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorCode.NOT_ALLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ErrorCode.RESTRICTED_MOBILE_APP_VERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ErrorCode.SYSTEM_RESET_PASSWORD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ErrorCode.AUTHENTICATION_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ErrorCode.OTP_GENERATION_LIMIT_EXCEEDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ErrorCode.LOGIN_LIMIT_EXCEEDED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MFAErrorHandler(@NotNull Activity context, @NotNull IntentFactory intentFactory, @NotNull C19427e gson, @NotNull MFAActivityIntentMaker intentMaker, @NotNull SimpleDialogBuilder dialogBuilder, @NotNull SystemEventLogger systemLogger, @NotNull SignInTrackingHandler trackingHandler, @NotNull StringSource stringSource, @NotNull FragmentManager fragmentManager, @NotNull BrandNameSource brandNameSource, @NotNull UDSDialogBuilder udsDialogBuilder, @NotNull UDSDialogDefaultHelper udsDialogHelperImpl, @NotNull UriProvider uriProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(intentMaker, "intentMaker");
        Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
        Intrinsics.checkNotNullParameter(systemLogger, "systemLogger");
        Intrinsics.checkNotNullParameter(trackingHandler, "trackingHandler");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(udsDialogBuilder, "udsDialogBuilder");
        Intrinsics.checkNotNullParameter(udsDialogHelperImpl, "udsDialogHelperImpl");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        this.context = context;
        this.intentFactory = intentFactory;
        this.gson = gson;
        this.intentMaker = intentMaker;
        this.dialogBuilder = dialogBuilder;
        this.systemLogger = systemLogger;
        this.trackingHandler = trackingHandler;
        this.stringSource = stringSource;
        this.fragmentManager = fragmentManager;
        this.brandNameSource = brandNameSource;
        this.udsDialogBuilder = udsDialogBuilder;
        this.udsDialogHelperImpl = udsDialogHelperImpl;
        this.uriProvider = uriProvider;
        this.mfaError = "MFAError";
    }

    private final Function0<Unit> errorDialogCompletion(final int errorMessage) {
        return new Function0() { // from class: com.expedia.account.handler.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MFAErrorHandler.errorDialogCompletion$lambda$4(this.f46572d, errorMessage);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorDialogCompletion$lambda$4(MFAErrorHandler mFAErrorHandler, int i14) {
        SimpleDialogBuilder.DefaultImpls.showSimpleDialog$default(mFAErrorHandler.dialogBuilder, C9510R.string.acct__Sign_in_failed_TITLE, i14, R.string.ok, null, 8, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$0(MFAErrorHandler mFAErrorHandler, String str, String str2, MFAAccountErrorResponse mFAAccountErrorResponse) {
        String strM53917x = mFAErrorHandler.gson.m53917x(new MFAVerification(str, str2, mFAAccountErrorResponse.getResendCsrfToken(), mFAAccountErrorResponse.getVerifyCsrfToken(), mFAAccountErrorResponse.getRToken()));
        MFAActivityIntentMaker mFAActivityIntentMaker = mFAErrorHandler.intentMaker;
        IntentFactory intentFactory = mFAErrorHandler.intentFactory;
        MFAState mFAState = MFAState.CHALLENGE;
        Intrinsics.m123812g(strM53917x);
        mFAErrorHandler.context.startActivityForResult(mFAActivityIntentMaker.createIntent(intentFactory, mFAState, strM53917x), MFADialogViewModel.CHALLENGE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$1(MFAErrorHandler mFAErrorHandler, String str, MFAAccountErrorResponse mFAAccountErrorResponse) {
        String strM53917x = mFAErrorHandler.gson.m53917x(new MFAEscalate(str, mFAAccountErrorResponse.getEscalateCsrfToken(), mFAAccountErrorResponse.getRToken()));
        MFAActivityIntentMaker mFAActivityIntentMaker = mFAErrorHandler.intentMaker;
        IntentFactory intentFactory = mFAErrorHandler.intentFactory;
        MFAState mFAState = MFAState.ESCALATE;
        Intrinsics.m123812g(strM53917x);
        mFAErrorHandler.context.startActivity(mFAActivityIntentMaker.createIntent(intentFactory, mFAState, strM53917x));
        return Unit.f159932a;
    }

    private final Function0<Unit> handleNeedsUpdate() {
        return new Function0() { // from class: com.expedia.account.handler.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MFAErrorHandler.handleNeedsUpdate$lambda$2(this.f46563d);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleNeedsUpdate$lambda$2(MFAErrorHandler mFAErrorHandler) {
        MFAErrorHandler$handleNeedsUpdate$1$viewModel$1 mFAErrorHandler$handleNeedsUpdate$1$viewModel$1 = new MFAErrorHandler$handleNeedsUpdate$1$viewModel$1(mFAErrorHandler.stringSource.fetch(C9510R.string.acct__mfa_please_update_title), mFAErrorHandler.stringSource.fetchWithPhrase(C9510R.string.acct__mfa_update_text_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("brand", mFAErrorHandler.brandNameSource.getBrandName()))), mFAErrorHandler.stringSource.fetch(C9510R.string.acct__mfa_goto_playstore), mFAErrorHandler.stringSource.fetch(C9510R.string.acct__mfa_close_button_text), mFAErrorHandler, mFAErrorHandler.brandNameSource.getBrandApplicationName());
        UDSDialog uDSDialogBuildUDSDialog = mFAErrorHandler.udsDialogBuilder.buildUDSDialog();
        uDSDialogBuildUDSDialog.setViewModel(mFAErrorHandler$handleNeedsUpdate$1$viewModel$1);
        uDSDialogBuildUDSDialog.setDialogHelper(mFAErrorHandler.udsDialogHelperImpl);
        uDSDialogBuildUDSDialog.show(mFAErrorHandler.fragmentManager, "updateViewModel");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleNoConnectivity$lambda$3(MFAErrorHandler mFAErrorHandler) {
        SimpleDialogBuilder.DefaultImpls.showSimpleDialog$default(mFAErrorHandler.dialogBuilder, C9510R.string.acct__Sign_in_failed_TITLE, C9510R.string.acct__no_network_connection, R.string.ok, null, 8, null);
        return Unit.f159932a;
    }

    @NotNull
    public final String getMfaError() {
        return this.mfaError;
    }

    @NotNull
    public final Function0<Unit> handle(final MFAAccountErrorResponse response, @NotNull final String email, @NotNull final String password) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        if (response == null) {
            SystemEventLogger.DefaultImpls.log$default(this.systemLogger, MFAFailure.INSTANCE, C41076s.m123584f(TuplesKt.m122991a(this.mfaError, "Error MFA Error response is null")), null, 4, null);
            return errorDialogCompletion(C9510R.string.acct__Sign_in_failed_generic);
        }
        Error error = (Error) CollectionsKt.firstOrNull(response.getErrors());
        ErrorCode errorCode = error != null ? error.getErrorCode() : null;
        if (errorCode != null) {
            this.trackingHandler.handle(errorCode);
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemLogger, MFAFailure.INSTANCE, C41076s.m123584f(TuplesKt.m122991a(this.mfaError, String.valueOf(errorCode))), null, 4, null);
        switch (errorCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()]) {
            case 1:
                return new Function0() { // from class: com.expedia.account.handler.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MFAErrorHandler.handle$lambda$0(this.f46565d, email, password, response);
                    }
                };
            case 2:
                return new Function0() { // from class: com.expedia.account.handler.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MFAErrorHandler.handle$lambda$1(this.f46569d, email, response);
                    }
                };
            case 3:
                return handleNeedsUpdate();
            case 4:
                return errorDialogCompletion(C9510R.string.acct__Sign_in_failed_system_reset);
            case 5:
                return errorDialogCompletion(C9510R.string.acct__Sign_in_failed_Doublecheck_email_password);
            case 6:
            case 7:
                return errorDialogCompletion(C9510R.string.acct__Sign_in_failed_retry_later);
            default:
                return errorDialogCompletion(C9510R.string.acct__Sign_in_failed_generic);
        }
    }

    @NotNull
    public final Function0<Unit> handleGeneric() {
        return errorDialogCompletion(C9510R.string.acct__Sign_in_failed_generic);
    }

    @NotNull
    public final Function0<Unit> handleNoConnectivity() {
        return new Function0() { // from class: com.expedia.account.handler.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MFAErrorHandler.handleNoConnectivity$lambda$3(this.f46564d);
            }
        };
    }
}
