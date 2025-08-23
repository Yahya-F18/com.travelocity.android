package com.expedia.profile.account;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.transformer.upComposeElements.CopyrightDataProvider;
import com.expedia.util.SystemTimeSource;
import du3.C23268a;
import fw3.C28469j;
import java.util.Set;
import kotlin.InterfaceC88677m0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.AffiliatesClientContextInput;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileCompletenessModuleContextInput;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import tm.UniversalProfileDashboardMessagingCard;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yv1.AbstractC86171a;
import yv1.InterfaceC86173c;

/* compiled from: AccountFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 z2\u00020\u00012\u00020\u0002:\u0001zBi\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020#¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020#2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020#¢\u0006\u0004\b,\u0010'J\r\u0010-\u001a\u00020#¢\u0006\u0004\b-\u0010'J\r\u0010.\u001a\u00020#¢\u0006\u0004\b.\u0010'J\r\u0010/\u001a\u00020#¢\u0006\u0004\b/\u0010'J\u0017\u00102\u001a\u00020#2\b\b\u0002\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020#¢\u0006\u0004\b6\u0010'J\r\u00107\u001a\u00020#¢\u0006\u0004\b7\u0010'J\r\u00108\u001a\u000200¢\u0006\u0004\b8\u00109J\u0018\u0010<\u001a\u00020#2\u0006\u0010;\u001a\u00020:H\u0096\u0001¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010?R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010FR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010GR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010HR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010IR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010JR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001e0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u0002000K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010MR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u0002000O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bP\u0010RR\u0016\u0010S\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u0002000K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010MR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u0002000O8\u0006¢\u0006\f\n\u0004\bX\u0010Q\u001a\u0004\bY\u0010RR\u001f\u0010[\u001a\r\u0012\t\u0012\u000700¢\u0006\u0002\bZ0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010QR\u001f\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\\0O8\u0006¢\u0006\f\n\u0004\b]\u0010Q\u001a\u0004\b^\u0010RR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u0002000O8\u0006¢\u0006\f\n\u0004\b_\u0010Q\u001a\u0004\b`\u0010RR\u0017\u0010b\u001a\u00020a8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0017\u0010g\u001a\u00020f8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010l\u001a\u00020k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001e0O8F¢\u0006\u0006\u001a\u0004\bp\u0010RR\u0011\u0010u\u001a\u00020r8F¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0011\u0010y\u001a\u00020v8F¢\u0006\u0006\u001a\u0004\bw\u0010x¨\u0006{"}, m122960d2 = {"Lcom/expedia/profile/account/AccountFragmentViewModel;", "Lyv1/c;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "", "Ltm/o5;", "debugCards", "Lcom/expedia/profile/transformer/upComposeElements/CopyrightDataProvider;", "copyrightData", "Lcom/expedia/profile/account/AccountActionHandlerImpl;", "actionHandlerImpl", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userStateManager", "Lcom/expedia/util/SystemTimeSource;", "systemTimeSource", "Lxv3/k0;", "ioCoroutineDispatcher", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "affiliateTokenSource", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;Ljava/util/Set;Lcom/expedia/profile/transformer/upComposeElements/CopyrightDataProvider;Lcom/expedia/profile/account/AccountActionHandlerImpl;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/util/SystemTimeSource;Lxv3/k0;Ltj0/c0;Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;)V", "", "millis", "Lzv1/m0;", "getFreshOptional", "(J)Lzv1/m0;", "getFreshForced", "refresh", "", "refreshIfRequired", "(Lzv1/m0;)V", "clickStreamDebugDismissed", "()V", "", "url", "onICPNumberLinkClick", "(Ljava/lang/String;)V", "navigationConsumed", "notificationsPermissionRequestConsumed", "notificationsPermissionGranted", "optionalRefreshOnResume", "", "trackViewInit", "swipeRefresh", "(Z)V", "setTimeStamp", "(J)V", "startPerformanceTracker", "reportViewUsable", "isAffiliateUser", "()Z", "Lyv1/a;", "action", "handle", "(Lyv1/a;)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "Ljava/util/Set;", "getDebugCards", "()Ljava/util/Set;", "Lcom/expedia/profile/transformer/upComposeElements/CopyrightDataProvider;", "getCopyrightData", "()Lcom/expedia/profile/transformer/upComposeElements/CopyrightDataProvider;", "Lcom/expedia/profile/account/AccountActionHandlerImpl;", "Lcom/expedia/util/SystemTimeSource;", "Lxv3/k0;", "Ltj0/c0;", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "Law3/e0;", "_refreshState", "Law3/e0;", "_isRefreshing", "Law3/s0;", "isRefreshing", "Law3/s0;", "()Law3/s0;", "currentState", "Z", "lastRefreshMillis", "J", "_clickStreamDebugState", "clickStreamDebugState", "getClickStreamDebugState", "Lkotlin/jvm/internal/EnhancedNullability;", "userStateChangeFlow", "Lcom/expedia/profile/account/AccountNavigationAction;", "navigationState", "getNavigationState", "shouldRequestPostNotificationsPermission", "getShouldRequestPostNotificationsPermission", "Lmd0/nt4;", "universalProfileClientInfo", "Lmd0/nt4;", "getUniversalProfileClientInfo", "()Lmd0/nt4;", "Lmd0/qu4;", "universalProfileContext", "Lmd0/qu4;", "getUniversalProfileContext", "()Lmd0/qu4;", "Lmd0/s7;", "affiliatesClientContextInput", "Lmd0/s7;", "getAffiliatesClientContextInput", "()Lmd0/s7;", "getRefreshState", "refreshState", "Lmd0/u40;", "getContext", "()Lmd0/u40;", "context", "Lmd0/iu4;", "getProfileCompletenessContext", "()Lmd0/iu4;", "profileCompletenessContext", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AccountFragmentViewModel extends AbstractC4086d1 implements InterfaceC86173c {
    private static final long tenMinutes = 600000;

    @NotNull
    private final InterfaceC5597e0<Boolean> _clickStreamDebugState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _isRefreshing;

    @NotNull
    private final InterfaceC5597e0<InterfaceC88677m0> _refreshState;

    @NotNull
    private final AccountActionHandlerImpl actionHandlerImpl;

    @NotNull
    private final AffiliateTokenSource affiliateTokenSource;

    @NotNull
    private final AffiliatesClientContextInput affiliatesClientContextInput;

    @NotNull
    private final InterfaceC5625s0<Boolean> clickStreamDebugState;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final CopyrightDataProvider copyrightData;
    private boolean currentState;

    @NotNull
    private final Set<UniversalProfileDashboardMessagingCard> debugCards;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final InterfaceC5625s0<Boolean> isRefreshing;
    private long lastRefreshMillis;

    @NotNull
    private final InterfaceC5625s0<AccountNavigationAction> navigationState;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final InterfaceC5625s0<Boolean> shouldRequestPostNotificationsPermission;

    @NotNull
    private final SystemTimeSource systemTimeSource;

    @NotNull
    private final UniversalProfileClientInfoInput universalProfileClientInfo;

    @NotNull
    private final UniversalProfileContextInput universalProfileContext;

    @NotNull
    private final UniversalProfileContextProvider upContextProvider;

    @NotNull
    private final InterfaceC5625s0<Boolean> userStateChangeFlow;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AccountFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.account.AccountFragmentViewModel$1", m123675f = "AccountFragmentViewModel.kt", m123676l = {82}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.account.AccountFragmentViewModel$1 */
    public static final class C175021 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C175021(Continuation<? super C175021> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AccountFragmentViewModel.this.new C175021(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 interfaceC5625s0 = AccountFragmentViewModel.this.userStateChangeFlow;
                final AccountFragmentViewModel accountFragmentViewModel = AccountFragmentViewModel.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.account.AccountFragmentViewModel.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                        InterfaceC88677m0 optional;
                        long jCurrentTimeMillis = accountFragmentViewModel.systemTimeSource.currentTimeMillis();
                        if (z14 != accountFragmentViewModel.currentState) {
                            accountFragmentViewModel.currentState = z14;
                            optional = new InterfaceC88677m0.Forced(jCurrentTimeMillis, true);
                        } else {
                            optional = new InterfaceC88677m0.Optional(jCurrentTimeMillis, true);
                        }
                        accountFragmentViewModel.refreshIfRequired(optional);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C175021) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/profile/account/AccountFragmentViewModel$Companion;", "", "<init>", "()V", "tenMinutes", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AccountFragmentViewModel(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull UniversalProfileContextProvider upContextProvider, @NotNull Set<UniversalProfileDashboardMessagingCard> debugCards, @NotNull CopyrightDataProvider copyrightData, @NotNull AccountActionHandlerImpl actionHandlerImpl, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull UserState userStateManager, @NotNull SystemTimeSource systemTimeSource, @NotNull AbstractC84087k0 ioCoroutineDispatcher, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull AffiliateTokenSource affiliateTokenSource) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(upContextProvider, "upContextProvider");
        Intrinsics.checkNotNullParameter(debugCards, "debugCards");
        Intrinsics.checkNotNullParameter(copyrightData, "copyrightData");
        Intrinsics.checkNotNullParameter(actionHandlerImpl, "actionHandlerImpl");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(systemTimeSource, "systemTimeSource");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "affiliateTokenSource");
        this.contextInputProvider = contextInputProvider;
        this.upContextProvider = upContextProvider;
        this.debugCards = debugCards;
        this.copyrightData = copyrightData;
        this.actionHandlerImpl = actionHandlerImpl;
        this.systemTimeSource = systemTimeSource;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
        this.rumTrackerProvider = rumTrackerProvider;
        this.affiliateTokenSource = affiliateTokenSource;
        this._refreshState = C5629u0.m25784a(getFreshForced(systemTimeSource.currentTimeMillis()));
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._isRefreshing = interfaceC5597e0M25784a;
        this.isRefreshing = interfaceC5597e0M25784a;
        this.currentState = userStateManager.isUserAuthenticated();
        InterfaceC5597e0<Boolean> clickStreamDebugState = actionHandlerImpl.getClickStreamDebugState();
        this._clickStreamDebugState = clickStreamDebugState;
        this.clickStreamDebugState = clickStreamDebugState;
        this.userStateChangeFlow = C5608k.m25683d0(C28469j.m84800b(userLoginStateChangeListener.getUserLoginStateChanged()), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 0L, 0L, 3, null), Boolean.valueOf(this.currentState));
        C84086k.m264625d(C4089e1.m18680a(this), ioCoroutineDispatcher, null, new C175021(null), 2, null);
        this.navigationState = actionHandlerImpl.getNavigationState();
        this.shouldRequestPostNotificationsPermission = actionHandlerImpl.getShouldRequestPostNotificationsPermission();
        this.universalProfileClientInfo = upContextProvider.getClientInfoInput();
        this.universalProfileContext = upContextProvider.getContextInput();
        this.affiliatesClientContextInput = upContextProvider.getAffiliatesClientContextInput();
    }

    private final InterfaceC88677m0 getFreshForced(long millis) {
        return new InterfaceC88677m0.Forced(millis, true);
    }

    private final InterfaceC88677m0 getFreshOptional(long millis) {
        return new InterfaceC88677m0.Optional(millis, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshIfRequired(InterfaceC88677m0 refresh) {
        long timeStamp = refresh.getTimeStamp();
        if ((refresh instanceof InterfaceC88677m0.Forced) || timeStamp > this.lastRefreshMillis + tenMinutes) {
            this._refreshState.setValue(refresh);
            this._isRefreshing.setValue(Boolean.TRUE);
        }
    }

    public static /* synthetic */ void swipeRefresh$default(AccountFragmentViewModel accountFragmentViewModel, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        accountFragmentViewModel.swipeRefresh(z14);
    }

    public final void clickStreamDebugDismissed() {
        this._clickStreamDebugState.setValue(Boolean.FALSE);
    }

    @NotNull
    public final AffiliatesClientContextInput getAffiliatesClientContextInput() {
        return this.affiliatesClientContextInput;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getClickStreamDebugState() {
        return this.clickStreamDebugState;
    }

    @NotNull
    public final ContextInput getContext() {
        return this.contextInputProvider.getContextInput();
    }

    @NotNull
    public final CopyrightDataProvider getCopyrightData() {
        return this.copyrightData;
    }

    @NotNull
    public final Set<UniversalProfileDashboardMessagingCard> getDebugCards() {
        return this.debugCards;
    }

    @NotNull
    public final InterfaceC5625s0<AccountNavigationAction> getNavigationState() {
        return this.navigationState;
    }

    @NotNull
    public final UniversalProfileCompletenessModuleContextInput getProfileCompletenessContext() {
        return this.upContextProvider.getProfileCompletenessContextInput();
    }

    @NotNull
    public final InterfaceC5625s0<InterfaceC88677m0> getRefreshState() {
        return this._refreshState;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getShouldRequestPostNotificationsPermission() {
        return this.shouldRequestPostNotificationsPermission;
    }

    @NotNull
    public final UniversalProfileClientInfoInput getUniversalProfileClientInfo() {
        return this.universalProfileClientInfo;
    }

    @NotNull
    public final UniversalProfileContextInput getUniversalProfileContext() {
        return this.universalProfileContext;
    }

    @Override // yv1.InterfaceC86173c
    public void handle(@NotNull AbstractC86171a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionHandlerImpl.handle(action);
    }

    public final boolean isAffiliateUser() {
        String token = this.affiliateTokenSource.getToken();
        return (token == null || token.length() == 0 || !this.currentState) ? false : true;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> isRefreshing() {
        return this.isRefreshing;
    }

    public final void navigationConsumed() {
        this.actionHandlerImpl.clearNavState();
    }

    public final void notificationsPermissionGranted() {
        refreshIfRequired(getFreshForced(this.systemTimeSource.currentTimeMillis()));
    }

    public final void notificationsPermissionRequestConsumed() {
        this.actionHandlerImpl.notificationsPermissionRequestConsumed();
    }

    public final void onICPNumberLinkClick(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.actionHandlerImpl.handle(new AbstractC86171a.Redirect(url));
    }

    public final void optionalRefreshOnResume() {
        refreshIfRequired(getFreshOptional(this.systemTimeSource.currentTimeMillis()));
    }

    public final void reportViewUsable() {
        this._isRefreshing.setValue(Boolean.FALSE);
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.ACCOUNT_HOME.getId(), null, 2, null));
    }

    public final void setTimeStamp(long millis) {
        this.lastRefreshMillis = millis;
    }

    public final void startPerformanceTracker() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.ACCOUNT_HOME;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), AccountHomeKeyComponentsKt.getAccountHomeKeyComponentsIds(), null, 8, null));
    }

    public final void swipeRefresh(boolean trackViewInit) {
        if (trackViewInit) {
            startPerformanceTracker();
        }
        this._isRefreshing.setValue(Boolean.TRUE);
        this._refreshState.setValue(new InterfaceC88677m0.Forced(this.systemTimeSource.currentTimeMillis(), true));
    }
}
