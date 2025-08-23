package com.expedia.bookings.universallogin;

import com.expedia.account.user.IUserStateManager;
import com.expedia.android.maps.logger.LogExceptionEvents;
import com.expedia.bookings.account.UserLoginStateChangeNotifier;
import com.expedia.bookings.deviceRegistry.PushNotificationDeviceRegistry;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener;
import com.expedia.bookings.platformfeatures.user.IUserAccountRefresher;
import com.expedia.util.NullUserState;
import com.expedia.util.UserFetchFailedEvent;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import t03.C71320v;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: LoggedInStateChangeHandler.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001aH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/LoggedInStateChangeHandler;", "", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "userAccountRefresher", "Lcom/expedia/bookings/account/UserLoginStateChangeNotifier;", "userLoginStateChangeNotifier", "Lcom/expedia/bookings/universallogin/UniversalLoginProfileHandler;", "universalLoginProfileHandler", "Lcom/expedia/bookings/universallogin/UniversalLoginTelemetryProvider;", "telemetryProvider", "Lcom/expedia/bookings/deviceRegistry/PushNotificationDeviceRegistry;", "pushNotificationDeviceRegistry", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;Lcom/expedia/bookings/account/UserLoginStateChangeNotifier;Lcom/expedia/bookings/universallogin/UniversalLoginProfileHandler;Lcom/expedia/bookings/universallogin/UniversalLoginTelemetryProvider;Lcom/expedia/bookings/deviceRegistry/PushNotificationDeviceRegistry;)V", "", "registerForPushNotifications", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshUserAccount", "Lt03/v;", "event", "log", "(Lt03/v;)V", "Lg03/b;", "loggedInState", "Lkotlin/Function0;", "completionForAuthenticatedUser", "completionForUnAuthenticatedUser", "handleLoggedInState", "(Lg03/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/platformfeatures/user/IUserAccountRefresher;", "Lcom/expedia/bookings/account/UserLoginStateChangeNotifier;", "Lcom/expedia/bookings/universallogin/UniversalLoginProfileHandler;", "Lcom/expedia/bookings/universallogin/UniversalLoginTelemetryProvider;", "Lcom/expedia/bookings/deviceRegistry/PushNotificationDeviceRegistry;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LoggedInStateChangeHandler {
    private static final int MAX_RETRY_COUNT = 1;

    @NotNull
    private static final String RETRY_COUNT = "RETRY_COUNT";

    @NotNull
    private final PushNotificationDeviceRegistry pushNotificationDeviceRegistry;

    @NotNull
    private final UniversalLoginTelemetryProvider telemetryProvider;

    @NotNull
    private final UniversalLoginProfileHandler universalLoginProfileHandler;

    @NotNull
    private final IUserAccountRefresher userAccountRefresher;

    @NotNull
    private final UserLoginStateChangeNotifier userLoginStateChangeNotifier;

    @NotNull
    private final IUserStateManager userStateManager;
    public static final int $stable = 8;

    /* compiled from: LoggedInStateChangeHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.universallogin.LoggedInStateChangeHandler", m123675f = "LoggedInStateChangeHandler.kt", m123676l = {47, 51}, m123677m = "handleLoggedInState")
    /* renamed from: com.expedia.bookings.universallogin.LoggedInStateChangeHandler$handleLoggedInState$1 */
    public static final class C127971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C127971(Continuation<? super C127971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoggedInStateChangeHandler.this.handleLoggedInState(null, null, null, this);
        }
    }

    public LoggedInStateChangeHandler(@NotNull IUserStateManager userStateManager, @NotNull IUserAccountRefresher userAccountRefresher, @NotNull UserLoginStateChangeNotifier userLoginStateChangeNotifier, @NotNull UniversalLoginProfileHandler universalLoginProfileHandler, @NotNull UniversalLoginTelemetryProvider telemetryProvider, @NotNull PushNotificationDeviceRegistry pushNotificationDeviceRegistry) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(userAccountRefresher, "userAccountRefresher");
        Intrinsics.checkNotNullParameter(userLoginStateChangeNotifier, "userLoginStateChangeNotifier");
        Intrinsics.checkNotNullParameter(universalLoginProfileHandler, "universalLoginProfileHandler");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(pushNotificationDeviceRegistry, "pushNotificationDeviceRegistry");
        this.userStateManager = userStateManager;
        this.userAccountRefresher = userAccountRefresher;
        this.userLoginStateChangeNotifier = userLoginStateChangeNotifier;
        this.universalLoginProfileHandler = universalLoginProfileHandler;
        this.telemetryProvider = telemetryProvider;
        this.pushNotificationDeviceRegistry = pushNotificationDeviceRegistry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(C71320v event) {
        this.telemetryProvider.log(event, event.getData(), event.getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener, com.expedia.bookings.universallogin.LoggedInStateChangeHandler$refreshUserAccount$2$refreshListener$1] */
    public final Object refreshUserAccount(Continuation<? super Unit> continuation) {
        final C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        final ?? r14 = new IUserAccountRefreshListener() { // from class: com.expedia.bookings.universallogin.LoggedInStateChangeHandler$refreshUserAccount$2$refreshListener$1
            private int retryCount;

            private final void logSignInFailedEvent() {
                UserFetchFailedEvent userFetchFailedEvent = new UserFetchFailedEvent();
                userFetchFailedEvent.getData().put(LogExceptionEvents.RETRY_COUNT, String.valueOf(this.retryCount));
                this.this$0.log(userFetchFailedEvent);
            }

            private final void logUserStateIfNull(IUser user) {
                String email;
                if (user == null || (email = user.getPrimaryTraveler().getEmail()) == null || email.length() == 0) {
                    NullUserState nullUserState = new NullUserState();
                    nullUserState.getData().put(LogExceptionEvents.RETRY_COUNT, String.valueOf(this.retryCount));
                    this.this$0.log(nullUserState);
                }
            }

            public final int getRetryCount() {
                return this.retryCount;
            }

            @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
            public void onUserAccountRefreshFailed() {
                int i14 = this.retryCount;
                if (i14 < 1) {
                    this.retryCount = i14 + 1;
                    this.this$0.userAccountRefresher.fetchAccountInfo();
                    return;
                }
                logSignInFailedEvent();
                this.this$0.userAccountRefresher.removeUserAccountRefreshListener(this);
                InterfaceC84098n<Unit> interfaceC84098n = c84106p;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
            }

            @Override // com.expedia.bookings.platformfeatures.user.IUserAccountRefreshListener
            public void onUserAccountRefreshed() {
                IUser user = this.this$0.userStateManager.getUserSource().getUser();
                logUserStateIfNull(user);
                this.this$0.userStateManager.addUserToAccountManager(user);
                this.this$0.userAccountRefresher.removeUserAccountRefreshListener(this);
                InterfaceC84098n<Unit> interfaceC84098n = c84106p;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
            }

            public final void setRetryCount(int i14) {
                this.retryCount = i14;
            }
        };
        this.userAccountRefresher.addUserAccountRefreshListener(r14);
        this.userAccountRefresher.fetchAccountInfo();
        c84106p.mo106807O(new Function1<Throwable, Unit>() { // from class: com.expedia.bookings.universallogin.LoggedInStateChangeHandler$refreshUserAccount$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
                invoke2(th4);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th4) {
                this.this$0.userAccountRefresher.removeUserAccountRefreshListener(r14);
            }
        });
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object registerForPushNotifications(Continuation<? super Unit> continuation) {
        Object objRegisterForPushNotifications = this.pushNotificationDeviceRegistry.registerForPushNotifications(continuation);
        return objRegisterForPushNotifications == C23268a.m68194g() ? objRegisterForPushNotifications : Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleLoggedInState(@org.jetbrains.annotations.NotNull g03.C28687b r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r10, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.expedia.bookings.universallogin.LoggedInStateChangeHandler.C127971
            if (r0 == 0) goto L13
            r0 = r12
            com.expedia.bookings.universallogin.LoggedInStateChangeHandler$handleLoggedInState$1 r0 = (com.expedia.bookings.universallogin.LoggedInStateChangeHandler.C127971) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.universallogin.LoggedInStateChangeHandler$handleLoggedInState$1 r0 = new com.expedia.bookings.universallogin.LoggedInStateChangeHandler$handleLoggedInState$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4f
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r8 = r0.L$1
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            java.lang.Object r9 = r0.L$0
            com.expedia.bookings.universallogin.LoggedInStateChangeHandler r9 = (com.expedia.bookings.universallogin.LoggedInStateChangeHandler) r9
            kotlin.ResultKt.m122984b(r12)
            goto Lc3
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            java.lang.Object r8 = r0.L$2
            r11 = r8
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            java.lang.Object r8 = r0.L$1
            r10 = r8
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            java.lang.Object r8 = r0.L$0
            com.expedia.bookings.universallogin.LoggedInStateChangeHandler r8 = (com.expedia.bookings.universallogin.LoggedInStateChangeHandler) r8
            kotlin.ResultKt.m122984b(r12)
            goto La9
        L4f:
            kotlin.ResultKt.m122984b(r12)
            t03.p r12 = r9.m85439d()
            java.lang.String r2 = "event"
            if (r12 == 0) goto L89
            com.expedia.util.LoginProcessSystemEvent r5 = new com.expedia.util.LoginProcessSystemEvent
            r5.<init>()
            java.util.Map r6 = r5.getData()
            java.lang.String r7 = "CREATING_USER_FROM_EXPAPI"
            r6.put(r2, r7)
            java.util.Map r2 = r5.getData()
            t03.l r6 = r9.m85438c()
            if (r6 == 0) goto L75
            java.lang.String r6 = "MEMBER_INFO_AVAILABLE"
            goto L77
        L75:
            java.lang.String r6 = "MEMBER_INFO_NOT_AVAILABLE"
        L77:
            java.lang.String r7 = "info"
            r2.put(r7, r6)
            r8.log(r5)
            com.expedia.bookings.universallogin.UniversalLoginProfileHandler r2 = r8.universalLoginProfileHandler
            t03.l r9 = r9.m85438c()
            r2.createAndSetUser(r12, r9)
            goto La9
        L89:
            com.expedia.util.LoginProcessSystemEvent r9 = new com.expedia.util.LoginProcessSystemEvent
            r9.<init>()
            java.util.Map r12 = r9.getData()
            java.lang.String r5 = "CREATING_USER_FROM_EXPWEB"
            r12.put(r2, r5)
            r8.log(r9)
            r0.L$0 = r8
            r0.L$1 = r10
            r0.L$2 = r11
            r0.label = r4
            java.lang.Object r9 = r8.refreshUserAccount(r0)
            if (r9 != r1) goto La9
            goto Lc0
        La9:
            com.expedia.account.user.IUserStateManager r9 = r8.userStateManager
            boolean r9 = r9.isUserAuthenticated()
            if (r9 == 0) goto Lcc
            r0.L$0 = r8
            r0.L$1 = r10
            r9 = 0
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r9 = r8.registerForPushNotifications(r0)
            if (r9 != r1) goto Lc1
        Lc0:
            return r1
        Lc1:
            r9 = r8
            r8 = r10
        Lc3:
            com.expedia.bookings.account.UserLoginStateChangeNotifier r9 = r9.userLoginStateChangeNotifier
            r9.notifyStateChange(r4)
            r8.invoke()
            goto Lcf
        Lcc:
            r11.invoke()
        Lcf:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.universallogin.LoggedInStateChangeHandler.handleLoggedInState(g03.b, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
