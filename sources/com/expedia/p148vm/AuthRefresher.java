package com.expedia.p148vm;

import b03.InterfaceC5835a;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatusKt;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.bookings.universallogin.UniversalLoginProfileHandler;
import com.expedia.bookings.user.refresh.HomeAwaySessionRefresher;
import com.expedia.bookings.webview.WebViewConstants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import t03.EnumC71315q;

/* compiled from: AuthRefresher.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0014J3\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010$\u001a\u00020\u00192\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b&\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/vm/AuthRefresher;", "", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "userAccountRefresher", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lb03/a;", "universalLogin", "Lcom/expedia/bookings/universallogin/UniversalLoginProfileHandler;", "universalLoginProfileHandler", "Lcom/expedia/bookings/user/refresh/HomeAwaySessionRefresher;", "homeAwaySessionRefresher", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lb03/a;Lcom/expedia/bookings/universallogin/UniversalLoginProfileHandler;Lcom/expedia/bookings/user/refresh/HomeAwaySessionRefresher;)V", "Lcom/expedia/vm/AuthRefreshResult;", "refreshUsingExperienceApi", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshUsingExpWeb", "Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "authRefreshStatus", "Lkotlin/Function0;", "", "onUserUnAuthenticated", "onUserAuthenticated", "handleAuthRefreshResult", "(Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "shouldUseExperienceApi", "()Z", "", "", "data", "logEvent", "(Ljava/util/Map;)V", "performAuthRefresh", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "Lb03/a;", "Lcom/expedia/bookings/universallogin/UniversalLoginProfileHandler;", "Lcom/expedia/bookings/user/refresh/HomeAwaySessionRefresher;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AuthRefresher {
    public static final int $stable = 8;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfig;

    @NotNull
    private final HomeAwaySessionRefresher homeAwaySessionRefresher;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final InterfaceC5835a universalLogin;

    @NotNull
    private final UniversalLoginProfileHandler universalLoginProfileHandler;

    @NotNull
    private final IUserAccountRefresher userAccountRefresher;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: AuthRefresher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC71315q.values().length];
            try {
                iArr[EnumC71315q.f285720d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC71315q.f285721e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: AuthRefresher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.vm.AuthRefresher", m123675f = "AuthRefresher.kt", m123676l = {31, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT, 39}, m123677m = "performAuthRefresh")
    /* renamed from: com.expedia.vm.AuthRefresher$performAuthRefresh$1 */
    public static final class C183231 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C183231(Continuation<? super C183231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthRefresher.this.performAuthRefresh(this);
        }
    }

    /* compiled from: AuthRefresher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.vm.AuthRefresher", m123675f = "AuthRefresher.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "refreshUsingExperienceApi")
    /* renamed from: com.expedia.vm.AuthRefresher$refreshUsingExperienceApi$1 */
    public static final class C183261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C183261(Continuation<? super C183261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthRefresher.this.refreshUsingExperienceApi(this);
        }
    }

    public AuthRefresher(@NotNull IUserStateManager userStateManager, @NotNull IUserAccountRefresher userAccountRefresher, @NotNull SystemEventLogger systemEventLogger, @NotNull BaseFeatureConfigurationInterface featureConfig, @NotNull InterfaceC5835a universalLogin, @NotNull UniversalLoginProfileHandler universalLoginProfileHandler, @NotNull HomeAwaySessionRefresher homeAwaySessionRefresher) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(userAccountRefresher, "userAccountRefresher");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(universalLogin, "universalLogin");
        Intrinsics.checkNotNullParameter(universalLoginProfileHandler, "universalLoginProfileHandler");
        Intrinsics.checkNotNullParameter(homeAwaySessionRefresher, "homeAwaySessionRefresher");
        this.userStateManager = userStateManager;
        this.userAccountRefresher = userAccountRefresher;
        this.systemEventLogger = systemEventLogger;
        this.featureConfig = featureConfig;
        this.universalLogin = universalLogin;
        this.universalLoginProfileHandler = universalLoginProfileHandler;
        this.homeAwaySessionRefresher = homeAwaySessionRefresher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAuthRefreshResult(AuthRefreshStatus authRefreshStatus, Function0<Unit> onUserUnAuthenticated, Function0<Unit> onUserAuthenticated) {
        boolean zShouldSignOutUser = AuthRefreshStatusKt.shouldSignOutUser(authRefreshStatus);
        logEvent(C41077t.m123594n(TuplesKt.m122991a("method", "EXP_WEB"), TuplesKt.m122991a("event", "REFRESH_COMPLETE"), TuplesKt.m122991a("shouldLogout", String.valueOf(zShouldSignOutUser))));
        if (zShouldSignOutUser) {
            this.userStateManager.signOut("AuthRefresher EXP_WEB_REFRESH.LOGOUT");
            onUserUnAuthenticated.invoke();
            return;
        }
        String tuidString = this.userStateManager.getTuidString();
        if (tuidString == null || tuidString.length() == 0 || Intrinsics.m123810e(tuidString, "0")) {
            SystemEventLogger systemEventLogger = this.systemEventLogger;
            RefetchUserWhenTuidZeroEvent refetchUserWhenTuidZeroEvent = new RefetchUserWhenTuidZeroEvent(null, 1, null);
            if (tuidString == null) {
                tuidString = "";
            }
            Pair pairM122991a = TuplesKt.m122991a("tuid", tuidString);
            String name = AuthRefresher.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            SystemEventLogger.DefaultImpls.log$default(systemEventLogger, refetchUserWhenTuidZeroEvent, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("source", CollectionsKt.m123304G0(StringsKt.split$default(name, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null)))), null, 4, null);
            this.userAccountRefresher.fetchAccountInfo();
        }
        onUserAuthenticated.invoke();
    }

    private final void logEvent(Map<String, String> data) {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new AuthRefresherEvent(null, 1, null), data, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object refreshUsingExpWeb(Continuation<? super AuthRefreshResult> continuation) throws Throwable {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation));
        this.userAccountRefresher.performAuthRefresh(new Function1<AuthRefreshStatus, Unit>() { // from class: com.expedia.vm.AuthRefresher$refreshUsingExpWeb$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AuthRefreshStatus authRefreshStatus) {
                invoke2(authRefreshStatus);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AuthRefreshStatus authRefreshStatus) {
                Intrinsics.checkNotNullParameter(authRefreshStatus, "authRefreshStatus");
                AuthRefresher authRefresher = this.this$0;
                final Continuation<AuthRefreshResult> continuation2 = safeContinuation;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.expedia.vm.AuthRefresher$refreshUsingExpWeb$2$1.1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Continuation<AuthRefreshResult> continuation3 = continuation2;
                        Result.Companion companion = Result.INSTANCE;
                        continuation3.resumeWith(Result.m122974b(AuthRefreshResult.USER_UNAUTHENTICATED));
                    }
                };
                final Continuation<AuthRefreshResult> continuation3 = safeContinuation;
                authRefresher.handleAuthRefreshResult(authRefreshStatus, function0, new Function0<Unit>() { // from class: com.expedia.vm.AuthRefresher$refreshUsingExpWeb$2$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Continuation<AuthRefreshResult> continuation4 = continuation3;
                        Result.Companion companion = Result.INSTANCE;
                        continuation4.resumeWith(Result.m122974b(AuthRefreshResult.USER_AUTHENTICATED));
                    }
                });
            }
        });
        Object objM123661b = safeContinuation.m123661b();
        if (objM123661b == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM123661b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshUsingExperienceApi(kotlin.coroutines.Continuation<? super com.expedia.p148vm.AuthRefreshResult> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.expedia.p148vm.AuthRefresher.C183261
            if (r0 == 0) goto L13
            r0 = r9
            com.expedia.vm.AuthRefresher$refreshUsingExperienceApi$1 r0 = (com.expedia.p148vm.AuthRefresher.C183261) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.vm.AuthRefresher$refreshUsingExperienceApi$1 r0 = new com.expedia.vm.AuthRefresher$refreshUsingExperienceApi$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.L$0
            com.expedia.vm.AuthRefresher r8 = (com.expedia.p148vm.AuthRefresher) r8
            kotlin.ResultKt.m122984b(r9)
            goto L45
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.m122984b(r9)
            b03.a r9 = r8.universalLogin
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = r9.refreshSession(r0)
            if (r9 != r1) goto L45
            return r1
        L45:
            t03.r r9 = (t03.ULRefreshResult) r9
            java.lang.String r0 = "method"
            java.lang.String r1 = "EXPERIENCE_API"
            kotlin.Pair r0 = kotlin.TuplesKt.m122991a(r0, r1)
            java.lang.String r1 = "event"
            java.lang.String r2 = "REFRESH_COMPLETE"
            kotlin.Pair r1 = kotlin.TuplesKt.m122991a(r1, r2)
            t03.p r2 = r9.getProfile()
            r4 = 0
            if (r2 == 0) goto L60
            r2 = r3
            goto L61
        L60:
            r2 = r4
        L61:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r5 = "profileAvailable"
            kotlin.Pair r2 = kotlin.TuplesKt.m122991a(r5, r2)
            t03.l r5 = r9.getMembershipInfo()
            if (r5 == 0) goto L73
            r5 = r3
            goto L74
        L73:
            r5 = r4
        L74:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r6 = "membershipInfoAvailable"
            kotlin.Pair r5 = kotlin.TuplesKt.m122991a(r6, r5)
            t03.q r6 = r9.getRefreshAction()
            t03.q r7 = t03.EnumC71315q.f285720d
            if (r6 != r7) goto L87
            r4 = r3
        L87:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r6 = "shouldLogout"
            kotlin.Pair r4 = kotlin.TuplesKt.m122991a(r6, r4)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2, r5, r4}
            java.util.Map r0 = kotlin.collections.C41077t.m123594n(r0)
            r8.logEvent(r0)
            t03.p r0 = r9.getProfile()
            if (r0 == 0) goto Lab
            com.expedia.bookings.universallogin.UniversalLoginProfileHandler r1 = r8.universalLoginProfileHandler
            t03.l r2 = r9.getMembershipInfo()
            r1.createAndSetUser(r0, r2)
        Lab:
            t03.q r9 = r9.getRefreshAction()
            int[] r0 = com.expedia.vm.AuthRefresher.WhenMappings.$EnumSwitchMapping$0
            int r9 = r9.ordinal()
            r9 = r0[r9]
            if (r9 == r3) goto Lc5
            r8 = 2
            if (r9 != r8) goto Lbf
            com.expedia.vm.AuthRefreshResult r8 = com.expedia.p148vm.AuthRefreshResult.USER_AUTHENTICATED
            return r8
        Lbf:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        Lc5:
            com.expedia.account.user.IUserStateManager r8 = r8.userStateManager
            java.lang.String r9 = "AuthRefresher EXP_API_REFRESH.LOGOUT"
            r8.signOut(r9)
            com.expedia.vm.AuthRefreshResult r8 = com.expedia.p148vm.AuthRefreshResult.USER_UNAUTHENTICATED
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.p148vm.AuthRefresher.refreshUsingExperienceApi(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean shouldUseExperienceApi() {
        return this.featureConfig.isUniversalLoginEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object performAuthRefresh(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.p148vm.AuthRefreshResult> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.expedia.p148vm.AuthRefresher.C183231
            if (r0 == 0) goto L13
            r0 = r10
            com.expedia.vm.AuthRefresher$performAuthRefresh$1 r0 = (com.expedia.p148vm.AuthRefresher.C183231) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.vm.AuthRefresher$performAuthRefresh$1 r0 = new com.expedia.vm.AuthRefresher$performAuthRefresh$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            java.lang.String r3 = "REFRESH_START"
            java.lang.String r4 = "event"
            java.lang.String r5 = "method"
            r6 = 3
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L49
            if (r2 == r8) goto L45
            if (r2 == r7) goto L3d
            if (r2 != r6) goto L35
            kotlin.ResultKt.m122984b(r10)
            return r10
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            java.lang.Object r9 = r0.L$0
            com.expedia.vm.AuthRefresher r9 = (com.expedia.p148vm.AuthRefresher) r9
            kotlin.ResultKt.m122984b(r10)
            goto L7e
        L45:
            kotlin.ResultKt.m122984b(r10)
            return r10
        L49:
            kotlin.ResultKt.m122984b(r10)
            boolean r10 = r9.shouldUseExperienceApi()
            if (r10 == 0) goto L71
            java.lang.String r10 = "EXPERIENCE_API"
            kotlin.Pair r10 = kotlin.TuplesKt.m122991a(r5, r10)
            kotlin.Pair r2 = kotlin.TuplesKt.m122991a(r4, r3)
            kotlin.Pair[] r10 = new kotlin.Pair[]{r10, r2}
            java.util.Map r10 = kotlin.collections.C41077t.m123594n(r10)
            r9.logEvent(r10)
            r0.label = r8
            java.lang.Object r9 = r9.refreshUsingExperienceApi(r0)
            if (r9 != r1) goto L70
            goto Lb0
        L70:
            return r9
        L71:
            com.expedia.bookings.user.refresh.HomeAwaySessionRefresher r10 = r9.homeAwaySessionRefresher
            r0.L$0 = r9
            r0.label = r7
            java.lang.Object r10 = r10.refresh(r0)
            if (r10 != r1) goto L7e
            goto Lb0
        L7e:
            com.expedia.bookings.platformfeatures.user.AuthRefreshStatus r10 = (com.expedia.bookings.platformfeatures.user.AuthRefreshStatus) r10
            boolean r10 = com.expedia.bookings.platformfeatures.user.AuthRefreshStatusKt.shouldSignOutUser(r10)
            if (r10 == 0) goto L90
            com.expedia.account.user.IUserStateManager r9 = r9.userStateManager
            java.lang.String r10 = "AuthRefresher HA_SESSION_REFRESH.LOGOUT"
            r9.signOut(r10)
            com.expedia.vm.AuthRefreshResult r9 = com.expedia.p148vm.AuthRefreshResult.USER_UNAUTHENTICATED
            return r9
        L90:
            java.lang.String r10 = "EXP_WEB"
            kotlin.Pair r10 = kotlin.TuplesKt.m122991a(r5, r10)
            kotlin.Pair r2 = kotlin.TuplesKt.m122991a(r4, r3)
            kotlin.Pair[] r10 = new kotlin.Pair[]{r10, r2}
            java.util.Map r10 = kotlin.collections.C41077t.m123594n(r10)
            r9.logEvent(r10)
            r10 = 0
            r0.L$0 = r10
            r0.label = r6
            java.lang.Object r9 = r9.refreshUsingExpWeb(r0)
            if (r9 != r1) goto Lb1
        Lb0:
            return r1
        Lb1:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.p148vm.AuthRefresher.performAuthRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
