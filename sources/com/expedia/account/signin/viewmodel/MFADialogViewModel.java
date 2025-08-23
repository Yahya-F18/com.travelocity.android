package com.expedia.account.signin.viewmodel;

import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import com.expedia.account.AccountService;
import com.expedia.account.C9510R;
import com.expedia.account.data.MFAEscalate;
import com.expedia.account.data.MFAVerification;
import com.expedia.account.data.ResendResponse;
import com.expedia.account.signin.MFAExit;
import com.expedia.account.signin.MFAFailure;
import com.expedia.account.signin.MFAState;
import com.expedia.account.signin.MFASuccess;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.account.tracking.SignInTracking;
import com.expedia.bookings.androidcommon.utils.IDialogLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.CompositeDisposableProvider;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.google.gson.C19427e;
import com.google.gson.JsonSyntaxException;
import io.reactivex.rxjava3.observers.AbstractC35180d;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;
import zs3.InterfaceC88513c;

/* compiled from: MFADialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001MBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R%\u0010+\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00140\u00140)8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R%\u0010/\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00140\u00140)8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R%\u00101\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00140\u00140)8\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.R%\u00103\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00140\u00140)8\u0006¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\b4\u0010.R%\u00105\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u00010\u00140\u00140)8\u0006¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b6\u0010.R%\u00108\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u000107070)8\u0006¢\u0006\f\n\u0004\b8\u0010,\u001a\u0004\b9\u0010.R%\u0010:\u001a\u0010\u0012\f\u0012\n **\u0004\u0018\u000107070)8\u0006¢\u0006\f\n\u0004\b:\u0010,\u001a\u0004\b;\u0010.R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020<0)8\u0006¢\u0006\f\n\u0004\b=\u0010,\u001a\u0004\b>\u0010.R\u0017\u0010@\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010GR\u0016\u0010I\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010ER\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006N"}, m122960d2 = {"Lcom/expedia/account/signin/viewmodel/MFADialogViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/utils/CompositeDisposableProvider;", "compositeDisposableProvider", "Lcom/google/gson/e;", "gson", "Lcom/expedia/account/AccountService;", "accountService", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "intentFactory", "Lcom/expedia/bookings/androidcommon/utils/IDialogLauncher;", "dialogLauncher", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/account/tracking/SignInTracking;", "tracking", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/CompositeDisposableProvider;Lcom/google/gson/e;Lcom/expedia/account/AccountService;Lcom/expedia/bookings/utils/intent/EGIntentFactory;Lcom/expedia/bookings/androidcommon/utils/IDialogLauncher;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/account/tracking/SignInTracking;)V", "", "content", "Lkotlin/Function0;", "", "buttonCompletion", "createDialogAndShow", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "submit", "()V", "linkClick", "clear", "onBack", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/account/AccountService;", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "Lcom/expedia/bookings/androidcommon/utils/IDialogLauncher;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/account/tracking/SignInTracking;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lvt3/b;", "kotlin.jvm.PlatformType", "instructionsTextSubject", "Lvt3/b;", "getInstructionsTextSubject", "()Lvt3/b;", "buttonTextSubject", "getButtonTextSubject", "titleTextSubject", "getTitleTextSubject", "stateSubject", "getStateSubject", "dataSubject", "getDataSubject", "", "buttonEnableSubject", "getButtonEnableSubject", "showChallengeSubject", "getShowChallengeSubject", "Lcom/expedia/account/signin/MFAExit;", "mfaExitSubject", "getMfaExitSubject", "Landroid/text/TextWatcher;", "textWatcher", "Landroid/text/TextWatcher;", "getTextWatcher", "()Landroid/text/TextWatcher;", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "Ljava/lang/String;", "submitCompletion", "Lkotlin/jvm/functions/Function0;", "linkClickCompletion", "resendToken", "Lcom/expedia/account/signin/MFAState;", "currentState", "Lcom/expedia/account/signin/MFAState;", "Companion", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MFADialogViewModel {
    public static final int CHALLENGE = 231;

    @NotNull
    public static final String CSRFTOKEN = "CSRFTOKEN";

    @NotNull
    public static final String EMAIL = "EMAIL";

    @NotNull
    public static final String MFA_CODE = "MFA_CODE";

    @NotNull
    public static final String PASSWORD = "PASSWORD";

    @NotNull
    public static final String RTOKEN = "RTOKEN";

    @NotNull
    private final AccountService accountService;

    @NotNull
    private final C78332b<Boolean> buttonEnableSubject;

    @NotNull
    private final C78332b<String> buttonTextSubject;
    private String code;

    @NotNull
    private final C83961b compositeDisposable;
    private MFAState currentState;

    @NotNull
    private final C78332b<String> dataSubject;

    @NotNull
    private final IDialogLauncher dialogLauncher;

    @NotNull
    private final C78332b<String> instructionsTextSubject;

    @NotNull
    private final EGIntentFactory intentFactory;
    private Function0<Unit> linkClickCompletion;

    @NotNull
    private final C78332b<MFAExit> mfaExitSubject;
    private String resendToken;

    @NotNull
    private final C78332b<Boolean> showChallengeSubject;

    @NotNull
    private final C78332b<String> stateSubject;

    @NotNull
    private final StringSource stringSource;
    private Function0<Unit> submitCompletion;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TextWatcher textWatcher;

    @NotNull
    private final C78332b<String> titleTextSubject;

    @NotNull
    private final SignInTracking tracking;
    public static final int $stable = 8;

    /* compiled from: MFADialogViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.account.signin.viewmodel.MFADialogViewModel$1 */
    public static final class C96021<T1, T2, R> implements InterfaceC88513c {
        final /* synthetic */ C19427e $gson;

        public C96021(C19427e c19427e) {
            this.$gson = c19427e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit apply$lambda$0(MFADialogViewModel mFADialogViewModel, MFAVerification mFAVerification) {
            Intent intentCreate = mFADialogViewModel.intentFactory.create();
            String str = mFADialogViewModel.code;
            if (str == null) {
                Intrinsics.m123828w(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE);
                str = null;
            }
            intentCreate.putExtra(MFADialogViewModel.MFA_CODE, str);
            intentCreate.putExtra(MFADialogViewModel.EMAIL, mFAVerification.getEmail());
            intentCreate.putExtra(MFADialogViewModel.PASSWORD, mFAVerification.getPassword());
            intentCreate.putExtra(MFADialogViewModel.CSRFTOKEN, mFAVerification.getVerifyCsrfToken());
            intentCreate.putExtra(MFADialogViewModel.RTOKEN, mFAVerification.getRToken());
            mFADialogViewModel.getMfaExitSubject().onNext(new MFAExit(MFADialogViewModel.CHALLENGE, intentCreate));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit apply$lambda$1(final MFADialogViewModel mFADialogViewModel, MFAVerification mFAVerification) {
            mFADialogViewModel.tracking.resendTapped();
            AccountService accountService = mFADialogViewModel.accountService;
            String str = mFADialogViewModel.resendToken;
            if (str == null) {
                Intrinsics.m123828w("resendToken");
                str = null;
            }
            accountService.resend(str, mFAVerification.getEmail()).mo255791a(new AbstractC35180d<ResendResponse>() { // from class: com.expedia.account.signin.viewmodel.MFADialogViewModel$1$2$1
                @Override // ws3.InterfaceC80832a0
                public void onError(Throwable e14) {
                    Intrinsics.checkNotNullParameter(e14, "e");
                    mFADialogViewModel.tracking.resendFailed();
                    SystemEventLogger.DefaultImpls.log$default(mFADialogViewModel.systemEventLogger, MFAFailure.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("Resend", "Failed")), null, 4, null);
                    MFADialogViewModel mFADialogViewModel2 = mFADialogViewModel;
                    MFADialogViewModel.createDialogAndShow$default(mFADialogViewModel2, mFADialogViewModel2.stringSource.fetch(C9510R.string.acct__something_wrong), null, 2, null);
                }

                @Override // ws3.InterfaceC80832a0
                public void onSuccess(ResendResponse t14) {
                    Intrinsics.checkNotNullParameter(t14, "t");
                    SystemEventLogger.DefaultImpls.log$default(mFADialogViewModel.systemEventLogger, MFASuccess.INSTANCE, C41076s.m123584f(TuplesKt.m122991a("Resend", "Success")), null, 4, null);
                    mFADialogViewModel.resendToken = t14.getResendCsrfToken();
                    mFADialogViewModel.tracking.resendSuccess();
                    MFADialogViewModel mFADialogViewModel2 = mFADialogViewModel;
                    MFADialogViewModel.createDialogAndShow$default(mFADialogViewModel2, mFADialogViewModel2.stringSource.fetch(C9510R.string.acct__success), null, 2, null);
                }
            });
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit apply$lambda$2(MFADialogViewModel mFADialogViewModel, MFAEscalate mFAEscalate) {
            mFADialogViewModel.tracking.escalateTapped();
            mFADialogViewModel.accountService.escalate(mFAEscalate).mo255791a(new MFADialogViewModel$1$3$1(mFADialogViewModel));
            return Unit.f159932a;
        }

        @Override // zs3.InterfaceC88513c
        public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) throws JsonSyntaxException {
            apply((String) obj, (String) obj2);
            return Unit.f159932a;
        }

        public final void apply(String str, String str2) throws JsonSyntaxException {
            Intrinsics.m123812g(str);
            MFAState mFAStateValueOf = MFAState.valueOf(str);
            MFADialogViewModel.this.currentState = mFAStateValueOf;
            MFADialogViewModel.this.getButtonTextSubject().onNext(mFAStateValueOf.getButtonText(MFADialogViewModel.this.stringSource));
            MFADialogViewModel.this.getTitleTextSubject().onNext(mFAStateValueOf.getTitleText(MFADialogViewModel.this.stringSource));
            MFAState mFAState = MFAState.CHALLENGE;
            if (mFAStateValueOf == mFAState) {
                MFADialogViewModel.this.tracking.verifyLoad();
                MFADialogViewModel.this.getButtonEnableSubject().onNext(Boolean.FALSE);
                Object objM53906l = this.$gson.m53906l(str2, MFAVerification.class);
                Intrinsics.checkNotNullExpressionValue(objM53906l, "fromJson(...)");
                final MFAVerification mFAVerification = (MFAVerification) objM53906l;
                MFADialogViewModel.this.getInstructionsTextSubject().onNext(mFAStateValueOf.getInstructions(MFADialogViewModel.this.stringSource, mFAVerification.getEmail()));
                MFADialogViewModel.this.resendToken = mFAVerification.getResendCsrfToken();
                final MFADialogViewModel mFADialogViewModel = MFADialogViewModel.this;
                mFADialogViewModel.submitCompletion = new Function0() { // from class: com.expedia.account.signin.viewmodel.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MFADialogViewModel.C96021.apply$lambda$0(mFADialogViewModel, mFAVerification);
                    }
                };
                final MFADialogViewModel mFADialogViewModel2 = MFADialogViewModel.this;
                mFADialogViewModel2.linkClickCompletion = new Function0() { // from class: com.expedia.account.signin.viewmodel.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MFADialogViewModel.C96021.apply$lambda$1(mFADialogViewModel2, mFAVerification);
                    }
                };
            } else {
                Object objM53906l2 = this.$gson.m53906l(str2, MFAEscalate.class);
                Intrinsics.checkNotNullExpressionValue(objM53906l2, "fromJson(...)");
                final MFAEscalate mFAEscalate = (MFAEscalate) objM53906l2;
                MFADialogViewModel.this.getInstructionsTextSubject().onNext(mFAStateValueOf.getInstructions(MFADialogViewModel.this.stringSource, mFAEscalate.getEmail()));
                MFADialogViewModel.this.tracking.escalateLoad();
                final MFADialogViewModel mFADialogViewModel3 = MFADialogViewModel.this;
                mFADialogViewModel3.submitCompletion = new Function0() { // from class: com.expedia.account.signin.viewmodel.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MFADialogViewModel.C96021.apply$lambda$2(mFADialogViewModel3, mFAEscalate);
                    }
                };
            }
            MFADialogViewModel.this.getShowChallengeSubject().onNext(Boolean.valueOf(mFAStateValueOf == mFAState));
        }
    }

    public MFADialogViewModel(@NotNull StringSource stringSource, @NotNull CompositeDisposableProvider compositeDisposableProvider, @NotNull C19427e gson, @NotNull AccountService accountService, @NotNull EGIntentFactory intentFactory, @NotNull IDialogLauncher dialogLauncher, @NotNull SystemEventLogger systemEventLogger, @NotNull SignInTracking tracking) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(compositeDisposableProvider, "compositeDisposableProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(accountService, "accountService");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(dialogLauncher, "dialogLauncher");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.stringSource = stringSource;
        this.accountService = accountService;
        this.intentFactory = intentFactory;
        this.dialogLauncher = dialogLauncher;
        this.systemEventLogger = systemEventLogger;
        this.tracking = tracking;
        C83961b c83961bProvide = compositeDisposableProvider.provide();
        this.compositeDisposable = c83961bProvide;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.instructionsTextSubject = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.buttonTextSubject = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.titleTextSubject = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.stateSubject = c78332bM246056c4;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.dataSubject = c78332bM246056c5;
        C78332b<Boolean> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.buttonEnableSubject = c78332bM246056c6;
        C78332b<Boolean> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.showChallengeSubject = c78332bM246056c7;
        C78332b<MFAExit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.mfaExitSubject = c78332bM246056c8;
        this.textWatcher = new TextWatcher() { // from class: com.expedia.account.signin.viewmodel.MFADialogViewModel$textWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s14) {
                Intrinsics.checkNotNullParameter(s14, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s14, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s14, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence userInput, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(userInput, "userInput");
                if (userInput.length() <= 0) {
                    this.this$0.getButtonEnableSubject().onNext(Boolean.FALSE);
                    return;
                }
                this.this$0.getButtonEnableSubject().onNext(Boolean.TRUE);
                this.this$0.code = userInput.toString();
            }
        };
        c83961bProvide.mo25118a(AbstractC80849q.zip(c78332bM246056c4, c78332bM246056c5, new C96021(gson)).subscribe());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createDialogAndShow(String content, Function0<Unit> buttonCompletion) {
        this.dialogLauncher.showUDSDialog(new MFADialogViewModel$createDialogAndShow$viewModel$1(content, this, buttonCompletion), "MFA UDS Dialog");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void createDialogAndShow$default(MFADialogViewModel mFADialogViewModel, String str, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function0 = new Function0() { // from class: com.expedia.account.signin.viewmodel.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        mFADialogViewModel.createDialogAndShow(str, function0);
    }

    public final void clear() {
        this.compositeDisposable.dispose();
    }

    @NotNull
    public final C78332b<Boolean> getButtonEnableSubject() {
        return this.buttonEnableSubject;
    }

    @NotNull
    public final C78332b<String> getButtonTextSubject() {
        return this.buttonTextSubject;
    }

    @NotNull
    public final C78332b<String> getDataSubject() {
        return this.dataSubject;
    }

    @NotNull
    public final C78332b<String> getInstructionsTextSubject() {
        return this.instructionsTextSubject;
    }

    @NotNull
    public final C78332b<MFAExit> getMfaExitSubject() {
        return this.mfaExitSubject;
    }

    @NotNull
    public final C78332b<Boolean> getShowChallengeSubject() {
        return this.showChallengeSubject;
    }

    @NotNull
    public final C78332b<String> getStateSubject() {
        return this.stateSubject;
    }

    @NotNull
    public final TextWatcher getTextWatcher() {
        return this.textWatcher;
    }

    @NotNull
    public final C78332b<String> getTitleTextSubject() {
        return this.titleTextSubject;
    }

    public final void linkClick() {
        Function0<Unit> function0 = this.linkClickCompletion;
        if (function0 == null) {
            Intrinsics.m123828w("linkClickCompletion");
            function0 = null;
        }
        function0.invoke();
    }

    public final void onBack() {
        MFAState mFAState = this.currentState;
        if (mFAState == MFAState.CHALLENGE) {
            this.tracking.verifyCancelled();
        } else if (mFAState == MFAState.ESCALATE) {
            this.tracking.escalateCancelled();
        }
    }

    public final void submit() {
        Function0<Unit> function0 = this.submitCompletion;
        if (function0 == null) {
            Intrinsics.m123828w("submitCompletion");
            function0 = null;
        }
        function0.invoke();
    }
}
