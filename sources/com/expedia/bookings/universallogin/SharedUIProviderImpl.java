package com.expedia.bookings.universallogin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.universallogin.SharedUIProviderImpl;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.offline.events.ConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.google.android.gms.common.Scopes;
import d23.EnumC21203e;
import d23.InterfaceC21201c;
import g23.MigrationIdentifiers;
import g23.MigrationParams;
import g82.EnumC29133e;
import g82.InterfaceC29132d;
import h23.InterfaceC31268a;
import i82.C33863f0;
import j82.C36259s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l82.C43271t;
import ma.AbstractC46506w0;
import md0.AccountMergeRequestContextInput;
import md0.ContextInput;
import md0.EnumC47821fm;
import md0.IdentityAddPhoneFormRequestInput;
import md0.IdentityAuthenticateByOTPFormRequestInput;
import md0.IdentityAuthenticateByPasswordFormRequestInput;
import md0.IdentityClientContext;
import md0.IdentityClientContextInput;
import md0.IdentityClientInfoInput;
import md0.IdentityUserDetailsFormRequestInput;
import md0.UserCommunicationConsentSectionRequestInput;
import md0.ak1;
import md0.d73;
import md0.hk1;
import md0.ij1;
import md0.pj1;
import md0.y00;
import md0.zl2;
import o03.IdentitySuccessResponse;
import o03.MigrationFlowContext;
import o03.SessionAction;
import o82.C57156p0;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityUserAuthenticatorsListSuccessResponse;
import p191dw.UserDetailsAndConsentSubmitSuccessResponse;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;
import p251fw.IdentityRedirectionContext;
import p658v0.C76975c;
import pw.IdentityMarkJourneyCompleteResponseFragment;
import s82.C68079x;
import t03.EnumC71299a;
import t03.InterfaceC71307i;
import t03.ULLoyaltyMembershipInfo;
import t03.ULProfile;
import w82.C79003n;
import w82.InterfaceC78995f;
import x03.EnumC81293f3;
import x03.EnumC81323l3;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import y72.C84941q;
import y72.InterfaceC84932h;

/* compiled from: SharedUIProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u001a\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJU\u0010(\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J1\u00103\u001a\b\u0012\u0004\u0012\u00020\u0018022\u0006\u00101\u001a\u0002002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0016¢\u0006\u0004\b3\u00104J+\u00106\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u0002052\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0007¢\u0006\u0004\b6\u00107J+\u00109\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u0002082\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u0004\u0018\u00010;2\u0006\u00101\u001a\u000200¢\u0006\u0004\b<\u0010=J$\u0010A\u001a\u00020@2\b\u0010>\u001a\u0004\u0018\u00010\u00122\b\u0010?\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020C2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\bD\u0010EJ#\u0010G\u001a\u00020F2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0007¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010LR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010MR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010NR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010OR\"\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0P8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006Y"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/SharedUIProviderImpl;", "Ld23/c;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;", "universalLoginConfigurationSource", "Lcom/expedia/bookings/universallogin/ULCookiesProvider;", "ulCookieProvider", "Lcom/expedia/bookings/universallogin/UniversalLoginSMSOTPRemoteDataSource;", "universalLoginSMSOTPRemoteDataSource", "Lxv3/k0;", "ioDispatcher", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;Lcom/expedia/bookings/universallogin/ULCookiesProvider;Lcom/expedia/bookings/universallogin/UniversalLoginSMSOTPRemoteDataSource;Lxv3/k0;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "migrationContext", "migrationStepIdentifier", "authStepIdentifier", "Lkotlin/Function1;", "Lh23/a;", "", "navigateTo", "loadSDUIWithMigrationParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Ly72/h$c;", "action", "navigateToSharedUIFlow", "(Lkotlin/jvm/functions/Function1;Ly72/h$c;)V", "Lmd0/d73;", ULScreensKt.SCENARIO, "Lt03/p;", Scopes.PROFILE, "Lt03/l;", "loyaltyMembershipInfo", "cmsToken", "Lmd0/fm;", "navigateToOneKeyOrOrigin", "(Lkotlin/jvm/functions/Function1;Lmd0/d73;Lt03/p;Lt03/l;Ljava/lang/String;Lmd0/fm;)V", "Lmd0/qj1;", "getIdentityClientContext", "()Lmd0/qj1;", "Lmd0/sj1;", "getIdentityClientInfoInput", "()Lmd0/sj1;", "Ld23/e;", "screen", "Lkotlin/Function0;", "showSharedUiScreen", "(Ld23/e;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2;", "Ly72/h;", "onActionMergeScreen", "(Ly72/h;Lkotlin/jvm/functions/Function1;)V", "Lw82/f;", "onUserDetailsAction", "(Lw82/f;Lkotlin/jvm/functions/Function1;)V", "Lmd0/hk1;", "getIdentityLoginType", "(Ld23/e;)Lmd0/hk1;", "email", "phoneNumber", "", "performIdentityUserAuthenticatorsListQuery", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/zl2;", "getPageLocation", "(Ld23/e;)Lmd0/zl2;", "Lg82/d;", "getSMSOTPNavigationActionHandler", "(Lkotlin/jvm/functions/Function1;)Lg82/d;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/universallogin/UniversalLoginConfigurationSource;", "Lcom/expedia/bookings/universallogin/ULCookiesProvider;", "Lcom/expedia/bookings/universallogin/UniversalLoginSMSOTPRemoteDataSource;", "Lxv3/k0;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ln0/i1;", "Ldw/w4;", "sendCodeState", "Ln0/i1;", "getSendCodeState", "()Ln0/i1;", "Lcom/expedia/bookings/universallogin/IdentityUserAuthenticatorsListQueryParams;", "identityUserAuthenticatorsListQueryParams", "Lcom/expedia/bookings/universallogin/IdentityUserAuthenticatorsListQueryParams;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SharedUIProviderImpl implements InterfaceC21201c {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;
    private IdentityUserAuthenticatorsListQueryParams identityUserAuthenticatorsListQueryParams;

    @NotNull
    private final AbstractC84087k0 ioDispatcher;

    @NotNull
    private final InterfaceC53449i1<IdentityUserAuthenticatorsListSuccessResponse> sendCodeState;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final ULCookiesProvider ulCookieProvider;

    @NotNull
    private final UniversalLoginConfigurationSource universalLoginConfigurationSource;

    @NotNull
    private final UniversalLoginSMSOTPRemoteDataSource universalLoginSMSOTPRemoteDataSource;

    /* compiled from: SharedUIProviderImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnumC21203e.values().length];
            try {
                iArr[EnumC21203e.f73078k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC21203e.f73079l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC21203e.f73082o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC21203e.f73080m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC21203e.f73081n.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC21203e.f73083p.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC21203e.f73084q.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC21203e.f73085r.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC21203e.f73086s.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnumC47821fm.values().length];
            try {
                iArr2[EnumC47821fm.f191169l.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC47821fm.f191167j.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC47821fm.f191168k.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC47821fm.f191166i.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: SharedUIProviderImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.universallogin.SharedUIProviderImpl", m123675f = "SharedUIProviderImpl.kt", m123676l = {506}, m123677m = "performIdentityUserAuthenticatorsListQuery")
    /* renamed from: com.expedia.bookings.universallogin.SharedUIProviderImpl$performIdentityUserAuthenticatorsListQuery$1 */
    public static final class C128001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C128001(Continuation<? super C128001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedUIProviderImpl.this.performIdentityUserAuthenticatorsListQuery(null, null, this);
        }
    }

    public SharedUIProviderImpl(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull UniversalLoginConfigurationSource universalLoginConfigurationSource, @NotNull ULCookiesProvider ulCookieProvider, @NotNull UniversalLoginSMSOTPRemoteDataSource universalLoginSMSOTPRemoteDataSource, @NotNull AbstractC84087k0 ioDispatcher, @NotNull SystemEventLogger systemEventLogger, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(universalLoginConfigurationSource, "universalLoginConfigurationSource");
        Intrinsics.checkNotNullParameter(ulCookieProvider, "ulCookieProvider");
        Intrinsics.checkNotNullParameter(universalLoginSMSOTPRemoteDataSource, "universalLoginSMSOTPRemoteDataSource");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.contextInputProvider = contextInputProvider;
        this.universalLoginConfigurationSource = universalLoginConfigurationSource;
        this.ulCookieProvider = ulCookieProvider;
        this.universalLoginSMSOTPRemoteDataSource = universalLoginSMSOTPRemoteDataSource;
        this.ioDispatcher = ioDispatcher;
        this.systemEventLogger = systemEventLogger;
        this.tnLEvaluator = tnLEvaluator;
        this.sendCodeState = C53513x2.m167685f(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IdentityClientContext getIdentityClientContext() {
        return new IdentityClientContext(AbstractC46506w0.INSTANCE.m146518b(y00.f206477g), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IdentityClientInfoInput getIdentityClientInfoInput() {
        InterfaceC71307i interfaceC71307i = this.universalLoginConfigurationSource.get();
        return new IdentityClientInfoInput(interfaceC71307i.getApplicationName(), interfaceC71307i.getApplicationVersion(), pj1.f197784g, "ANDROID", this.contextInputProvider.getContextInput().getDevice().getType(), null, 32, null);
    }

    private final void loadSDUIWithMigrationParams(String migrationContext, String migrationStepIdentifier, String authStepIdentifier, Function1<? super InterfaceC31268a, Unit> navigateTo) {
        if (migrationStepIdentifier != null && migrationStepIdentifier.length() != 0 && migrationContext != null && migrationContext.length() != 0) {
            navigateTo.invoke(new InterfaceC31268a.LoadULSDUIScreen(new MigrationParams(migrationStepIdentifier, migrationContext)));
            return;
        }
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        MigrationParamsEmptyEvent migrationParamsEmptyEvent = new MigrationParamsEmptyEvent(null, 1, null);
        if (migrationStepIdentifier == null) {
            migrationStepIdentifier = "";
        }
        Pair pairM122991a = TuplesKt.m122991a("MigrationStepIdentifier", migrationStepIdentifier);
        if (migrationContext == null) {
            migrationContext = "";
        }
        SystemEventLogger.DefaultImpls.log$default(systemEventLogger, migrationParamsEmptyEvent, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("MigrationContext", migrationContext), TuplesKt.m122991a("AuthStepIdentifier", authStepIdentifier)), null, 4, null);
    }

    private final void navigateToOneKeyOrOrigin(Function1<? super InterfaceC31268a, Unit> navigateTo, d73 scenario, ULProfile profile, ULLoyaltyMembershipInfo loyaltyMembershipInfo, String cmsToken, EnumC47821fm authStepIdentifier) {
        String rawValue = scenario != null ? scenario.getRawValue() : null;
        List<Cookie> cookies = this.ulCookieProvider.getCookies();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(cookies, 10));
        for (Iterator it = cookies.iterator(); it.hasNext(); it = it) {
            Cookie cookie = (Cookie) it.next();
            arrayList.add(new SessionAction.Session(cookie.name(), cookie.value(), cookie.domain(), SharedUIProviderImplKt.timestampToGMTString(cookie.expiresAt()), cookie.httpOnly(), SharedUIProviderImplKt.getMaxAge(cookie.expiresAt(), System.currentTimeMillis()), cookie.path(), cookie.secure()));
        }
        String rawValue2 = authStepIdentifier != null ? authStepIdentifier.getRawValue() : null;
        if (rawValue2 == null) {
            rawValue2 = "";
        }
        navigateTo.invoke(new InterfaceC31268a.Completed(null, rawValue, null, arrayList, profile, loyaltyMembershipInfo, EnumC71299a.valueOf(rawValue2), scenario != null ? scenario.getRawValue() : null, cmsToken, null, 516, null));
    }

    private final void navigateToSharedUIFlow(Function1<? super InterfaceC31268a, Unit> navigateTo, InterfaceC84932h.HandleRedirection action) {
        IdentityRedirectionContext identityRedirectionContext;
        EnumC47821fm authStepIdentifier;
        String rawValue;
        Object objM122974b;
        IdentityRedirectionContext identityRedirectionContext2;
        d73 flowScenario;
        IdentityRedirectionContext identityRedirectionContext3;
        IdentityRedirectionContext identityRedirectionContext4;
        IdentityRedirectionContext identityRedirectionContext5;
        String migrationContext = action.getMigrationContext();
        EnumC21203e enumC21203e = EnumC21203e.f73085r;
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext = action.getRedirectionContext();
        EnumC71299a enumC71299a = null;
        String cmsToken = (redirectionContext == null || (identityRedirectionContext5 = redirectionContext.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext5.getCmsToken();
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext2 = action.getRedirectionContext();
        String redirectURL = (redirectionContext2 == null || (identityRedirectionContext4 = redirectionContext2.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext4.getRedirectURL();
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext3 = action.getRedirectionContext();
        String authStepVariant = (redirectionContext3 == null || (identityRedirectionContext3 = redirectionContext3.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext3.getAuthStepVariant();
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext4 = action.getRedirectionContext();
        String strName = (redirectionContext4 == null || (identityRedirectionContext2 = redirectionContext4.getIdentityRedirectionContext()) == null || (flowScenario = identityRedirectionContext2.getFlowScenario()) == null) ? null : flowScenario.name();
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext5 = action.getRedirectionContext();
        if (redirectionContext5 != null && (identityRedirectionContext = redirectionContext5.getIdentityRedirectionContext()) != null && (authStepIdentifier = identityRedirectionContext.getAuthStepIdentifier()) != null && (rawValue = authStepIdentifier.getRawValue()) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM122974b = Result.m122974b(EnumC71299a.valueOf(rawValue));
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            Object obj = EnumC71299a.f285684g;
            boolean zM122979g = Result.m122979g(objM122974b);
            Object obj2 = objM122974b;
            if (zM122979g) {
                obj2 = obj;
            }
            enumC71299a = (EnumC71299a) obj2;
        }
        navigateTo.invoke(new InterfaceC31268a.GoToSharedScreenWithContext(migrationContext, enumC21203e, null, null, null, new MigrationIdentifiers(enumC71299a, cmsToken, strName, authStepVariant, redirectURL), 4, null));
    }

    public final hk1 getIdentityLoginType(@NotNull EnumC21203e screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        String loginScenarioType = screen.getLoginScenarioType();
        if (loginScenarioType != null) {
            return hk1.INSTANCE.m151104b(loginScenarioType);
        }
        return null;
    }

    @NotNull
    public final zl2 getPageLocation(@NotNull EnumC21203e screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        zl2.Companion companion = zl2.INSTANCE;
        EnumC81293f3 pageLocation = screen.getPageLocation();
        String strName = pageLocation != null ? pageLocation.name() : null;
        if (strName == null) {
            strName = "";
        }
        return companion.m163464b(strName);
    }

    @NotNull
    public final InterfaceC29132d getSMSOTPNavigationActionHandler(@NotNull final Function1<? super InterfaceC31268a, Unit> navigateTo) {
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        return new InterfaceC29132d() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.getSMSOTPNavigationActionHandler.1
            @Override // g82.InterfaceC29132d
            public void goToWebView(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                navigateTo.invoke(new InterfaceC31268a.GoToWebView(url));
            }

            @Override // g82.InterfaceC29132d
            public void onBackButtonClicked() {
                navigateTo.invoke(InterfaceC31268a.a.f117115a);
            }

            @Override // g82.InterfaceC29132d
            public void onGoToScreen(String context, EnumC29133e screen, String email, String phoneNumber, hk1 loginType, ak1 flowType, d73 scenario) {
                Function1<InterfaceC31268a, Unit> function1 = navigateTo;
                String strName = screen != null ? screen.name() : null;
                if (strName == null) {
                    strName = "";
                }
                function1.invoke(new InterfaceC31268a.GoToSharedScreenWithContext(context, EnumC21203e.valueOf(strName), null, email, phoneNumber, null, 36, null));
            }

            @Override // g82.InterfaceC29132d
            public void onNoActionReceived() {
                navigateTo.invoke(InterfaceC31268a.f.f117134a);
            }

            @Override // g82.InterfaceC29132d
            public void onPageCompleted(String redirectContext, String loginScenarioType, String destinationUri, IdentityProfile otpProfile, IdentityLoyaltyMembershipInfo otpMembershipInfo, String toast, h82.MigrationIdentifiers migrationIdentifiers, EnumC29133e nextScreenIdentifier) {
                String rawValue;
                d73 scenario;
                EnumC47821fm authStepIdentifier;
                Function1<InterfaceC31268a, Unit> function1 = navigateTo;
                List<Cookie> cookies = this.ulCookieProvider.getCookies();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(cookies, 10));
                for (Cookie cookie : cookies) {
                    arrayList.add(new SessionAction.Session(cookie.name(), cookie.value(), cookie.domain(), SharedUIProviderImplKt.timestampToGMTString(cookie.expiresAt()), cookie.httpOnly(), SharedUIProviderImplKt.getMaxAge(cookie.expiresAt(), System.currentTimeMillis()), cookie.path(), cookie.secure()));
                }
                ULProfile uLProfile = otpProfile != null ? SharedUIProviderImplKt.toULProfile(otpProfile) : null;
                ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo = otpMembershipInfo != null ? SharedUIProviderImplKt.toULLoyaltyMembershipInfo(otpMembershipInfo) : null;
                if (migrationIdentifiers == null || (authStepIdentifier = migrationIdentifiers.getAuthStepIdentifier()) == null || (rawValue = authStepIdentifier.getRawValue()) == null) {
                    rawValue = EnumC47821fm.f191168k.getRawValue();
                }
                function1.invoke(new InterfaceC31268a.Completed(redirectContext, OneKeyLoyaltyFragment.SIGN_IN, destinationUri, arrayList, uLProfile, uLLoyaltyMembershipInfo, EnumC71299a.valueOf(rawValue), (migrationIdentifiers == null || (scenario = migrationIdentifiers.getScenario()) == null) ? null : scenario.getRawValue(), migrationIdentifiers != null ? migrationIdentifiers.getCmsToken() : null, migrationIdentifiers != null ? migrationIdentifiers.getAuthStepVariant() : null));
            }

            @Override // g82.InterfaceC29132d
            public void onSkip() {
                navigateTo.invoke(InterfaceC31268a.g.f117135a);
            }
        };
    }

    @NotNull
    public final InterfaceC53449i1<IdentityUserAuthenticatorsListSuccessResponse> getSendCodeState() {
        return this.sendCodeState;
    }

    public final void onActionMergeScreen(@NotNull InterfaceC84932h action, @NotNull Function1<? super InterfaceC31268a, Unit> navigateTo) {
        IdentityRedirectionContext identityRedirectionContext;
        EnumC47821fm authStepIdentifier;
        IdentityRedirectionContext identityRedirectionContext2;
        IdentityRedirectionContext identityRedirectionContext3;
        IdentityLoyaltyMembershipInfo identityLoyaltyMembershipInfo;
        IdentityProfile identityProfile;
        IdentityRedirectionContext identityRedirectionContext4;
        IdentityRedirectionContext identityRedirectionContext5;
        EnumC47821fm authStepIdentifier2;
        IdentityRedirectionContext identityRedirectionContext6;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        String rawValue = null;
        rawValue = null;
        rawValue = null;
        String rawValue2 = null;
        authStepIdentifier = null;
        EnumC47821fm authStepIdentifier3 = null;
        rawValue = null;
        rawValue = null;
        if (!(action instanceof InterfaceC84932h.HandleRedirection)) {
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new SharedUIMigrationEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a(ConstantsKt.STATUS, "Action Not Found"), TuplesKt.m122991a("Action", action.toString())), null, 4, null);
            return;
        }
        InterfaceC84932h.HandleRedirection handleRedirection = (InterfaceC84932h.HandleRedirection) action;
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext = handleRedirection.getRedirectionContext();
        EnumC47821fm authStepIdentifier4 = (redirectionContext == null || (identityRedirectionContext6 = redirectionContext.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext6.getAuthStepIdentifier();
        int i14 = authStepIdentifier4 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[authStepIdentifier4.ordinal()];
        if (i14 == 1) {
            if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.SHOULD_SHOW_USER_DETAILS_FROM_SHARED_UI, false, 2, null)) {
                navigateToSharedUIFlow(navigateTo, handleRedirection);
                return;
            }
            String migrationContext = handleRedirection.getMigrationContext();
            String migrationStepIdentifier = handleRedirection.getMigrationStepIdentifier();
            IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext2 = handleRedirection.getRedirectionContext();
            if (redirectionContext2 != null && (identityRedirectionContext = redirectionContext2.getIdentityRedirectionContext()) != null && (authStepIdentifier = identityRedirectionContext.getAuthStepIdentifier()) != null) {
                rawValue = authStepIdentifier.getRawValue();
            }
            loadSDUIWithMigrationParams(migrationContext, migrationStepIdentifier, rawValue != null ? rawValue : "", navigateTo);
            return;
        }
        if (i14 != 2 && i14 != 3) {
            String migrationContext2 = handleRedirection.getMigrationContext();
            String migrationStepIdentifier2 = handleRedirection.getMigrationStepIdentifier();
            IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext3 = handleRedirection.getRedirectionContext();
            if (redirectionContext3 != null && (identityRedirectionContext5 = redirectionContext3.getIdentityRedirectionContext()) != null && (authStepIdentifier2 = identityRedirectionContext5.getAuthStepIdentifier()) != null) {
                rawValue2 = authStepIdentifier2.getRawValue();
            }
            loadSDUIWithMigrationParams(migrationContext2, migrationStepIdentifier2, rawValue2 != null ? rawValue2 : "", navigateTo);
            return;
        }
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext4 = handleRedirection.getRedirectionContext();
        d73 flowScenario = (redirectionContext4 == null || (identityRedirectionContext4 = redirectionContext4.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext4.getFlowScenario();
        IdentityMarkJourneyCompleteResponseFragment.Profile profile = handleRedirection.getProfile();
        ULProfile uLProfile = (profile == null || (identityProfile = profile.getIdentityProfile()) == null) ? null : SharedUIProviderImplKt.toULProfile(identityProfile);
        IdentityMarkJourneyCompleteResponseFragment.LoyaltyMembershipInfo loyaltyMembershipInfo = handleRedirection.getLoyaltyMembershipInfo();
        ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo = (loyaltyMembershipInfo == null || (identityLoyaltyMembershipInfo = loyaltyMembershipInfo.getIdentityLoyaltyMembershipInfo()) == null) ? null : SharedUIProviderImplKt.toULLoyaltyMembershipInfo(identityLoyaltyMembershipInfo);
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext5 = handleRedirection.getRedirectionContext();
        String cmsToken = (redirectionContext5 == null || (identityRedirectionContext3 = redirectionContext5.getIdentityRedirectionContext()) == null) ? null : identityRedirectionContext3.getCmsToken();
        IdentityMarkJourneyCompleteResponseFragment.RedirectionContext redirectionContext6 = handleRedirection.getRedirectionContext();
        if (redirectionContext6 != null && (identityRedirectionContext2 = redirectionContext6.getIdentityRedirectionContext()) != null) {
            authStepIdentifier3 = identityRedirectionContext2.getAuthStepIdentifier();
        }
        navigateToOneKeyOrOrigin(navigateTo, flowScenario, uLProfile, uLLoyaltyMembershipInfo, cmsToken, authStepIdentifier3);
    }

    public final void onUserDetailsAction(@NotNull InterfaceC78995f action, @NotNull Function1<? super InterfaceC31268a, Unit> navigateTo) {
        IdentityLoyaltyMembershipInfo identityLoyaltyMembershipInfo;
        IdentityProfile identityProfile;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        if (Intrinsics.m123810e(action, InterfaceC78995f.a.f324185a)) {
            navigateTo.invoke(InterfaceC31268a.a.f117115a);
            return;
        }
        ULLoyaltyMembershipInfo uLLoyaltyMembershipInfo = null;
        uLLoyaltyMembershipInfo = null;
        if (!(action instanceof InterfaceC78995f.Redirection)) {
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new SharedUIMigrationEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a(ConstantsKt.STATUS, "Action Not Found"), TuplesKt.m122991a("Action", action.toString())), null, 4, null);
            return;
        }
        InterfaceC78995f.Redirection redirection = (InterfaceC78995f.Redirection) action;
        EnumC47821fm authStepIdentifier = redirection.getRedirectionContext().getAuthStepIdentifier();
        int i14 = authStepIdentifier == null ? -1 : WhenMappings.$EnumSwitchMapping$1[authStepIdentifier.ordinal()];
        if (i14 == 2 || i14 == 3) {
            d73 scenario = redirection.getRedirectionContext().getScenario();
            UserDetailsAndConsentSubmitSuccessResponse.Profile profile = redirection.getProfile();
            ULProfile uLProfile = (profile == null || (identityProfile = profile.getIdentityProfile()) == null) ? null : SharedUIProviderImplKt.toULProfile(identityProfile);
            UserDetailsAndConsentSubmitSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = redirection.getLoyaltyMembershipInfo();
            if (loyaltyMembershipInfo != null && (identityLoyaltyMembershipInfo = loyaltyMembershipInfo.getIdentityLoyaltyMembershipInfo()) != null) {
                uLLoyaltyMembershipInfo = SharedUIProviderImplKt.toULLoyaltyMembershipInfo(identityLoyaltyMembershipInfo);
            }
            navigateToOneKeyOrOrigin(navigateTo, scenario, uLProfile, uLLoyaltyMembershipInfo, redirection.getRedirectionContext().getCmsToken(), redirection.getRedirectionContext().getAuthStepIdentifier());
            return;
        }
        if (i14 != 4) {
            String migrationContext = redirection.getMigrationContext();
            String migrationStepIdentifier = redirection.getMigrationStepIdentifier();
            EnumC47821fm authStepIdentifier2 = redirection.getRedirectionContext().getAuthStepIdentifier();
            String rawValue = authStepIdentifier2 != null ? authStepIdentifier2.getRawValue() : null;
            loadSDUIWithMigrationParams(migrationContext, migrationStepIdentifier, rawValue != null ? rawValue : "", navigateTo);
            return;
        }
        String migrationContext2 = redirection.getMigrationContext();
        String migrationStepIdentifier2 = redirection.getMigrationStepIdentifier();
        EnumC47821fm authStepIdentifier3 = redirection.getRedirectionContext().getAuthStepIdentifier();
        String rawValue2 = authStepIdentifier3 != null ? authStepIdentifier3.getRawValue() : null;
        loadSDUIWithMigrationParams(migrationContext2, migrationStepIdentifier2, rawValue2 != null ? rawValue2 : "", navigateTo);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // d23.InterfaceC21201c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object performIdentityUserAuthenticatorsListQuery(java.lang.String r6, java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.expedia.bookings.universallogin.SharedUIProviderImpl.C128001
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.bookings.universallogin.SharedUIProviderImpl$performIdentityUserAuthenticatorsListQuery$1 r0 = (com.expedia.bookings.universallogin.SharedUIProviderImpl.C128001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.universallogin.SharedUIProviderImpl$performIdentityUserAuthenticatorsListQuery$1 r0 = new com.expedia.bookings.universallogin.SharedUIProviderImpl$performIdentityUserAuthenticatorsListQuery$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.universallogin.SharedUIProviderImpl r5 = (com.expedia.bookings.universallogin.SharedUIProviderImpl) r5
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Exception -> L93
            goto L59
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.m122984b(r8)
            if (r6 == 0) goto L48
            com.expedia.bookings.universallogin.IdentityUserAuthenticatorsListQueryParams r8 = new com.expedia.bookings.universallogin.IdentityUserAuthenticatorsListQueryParams     // Catch: java.lang.Exception -> L93
            com.expedia.bookings.services.graphql.BexApiContextInputProvider r2 = r5.contextInputProvider     // Catch: java.lang.Exception -> L93
            md0.u40 r2 = r2.getContextInput()     // Catch: java.lang.Exception -> L93
            r8.<init>(r2, r6, r7)     // Catch: java.lang.Exception -> L93
            r5.identityUserAuthenticatorsListQueryParams = r8     // Catch: java.lang.Exception -> L93
        L48:
            com.expedia.bookings.universallogin.IdentityUserAuthenticatorsListQueryParams r6 = r5.identityUserAuthenticatorsListQueryParams     // Catch: java.lang.Exception -> L93
            if (r6 == 0) goto L5c
            com.expedia.bookings.universallogin.UniversalLoginSMSOTPRemoteDataSource r7 = r5.universalLoginSMSOTPRemoteDataSource     // Catch: java.lang.Exception -> L93
            r0.L$0 = r5     // Catch: java.lang.Exception -> L93
            r0.label = r4     // Catch: java.lang.Exception -> L93
            java.lang.Object r8 = r7.performIdentityUserAuthenticatorsListQuery(r6, r0)     // Catch: java.lang.Exception -> L93
            if (r8 != r1) goto L59
            return r1
        L59:
            ma.e r8 = (ma.C46469e) r8     // Catch: java.lang.Exception -> L93
            goto L5d
        L5c:
            r8 = r3
        L5d:
            if (r8 == 0) goto L77
            D extends ma.u0$a r6 = r8.data     // Catch: java.lang.Exception -> L93
            bw.l$b r6 = (bw.IdentityUserAuthenticatorsListQuery.Data) r6     // Catch: java.lang.Exception -> L93
            if (r6 == 0) goto L77
            bw.l$c r6 = r6.getIdentityUserAuthenticatorsList()     // Catch: java.lang.Exception -> L93
            if (r6 == 0) goto L77
            dw.t4 r6 = r6.getIdentityUserAuthenticatorsListNoActionResponse()     // Catch: java.lang.Exception -> L93
            if (r6 == 0) goto L77
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)     // Catch: java.lang.Exception -> L93
            return r5
        L77:
            n0.i1<dw.w4> r5 = r5.sendCodeState     // Catch: java.lang.Exception -> L93
            if (r8 == 0) goto L8b
            D extends ma.u0$a r6 = r8.data     // Catch: java.lang.Exception -> L93
            bw.l$b r6 = (bw.IdentityUserAuthenticatorsListQuery.Data) r6     // Catch: java.lang.Exception -> L93
            if (r6 == 0) goto L8b
            bw.l$c r6 = r6.getIdentityUserAuthenticatorsList()     // Catch: java.lang.Exception -> L93
            if (r6 == 0) goto L8b
            dw.w4 r3 = r6.getIdentityUserAuthenticatorsListSuccessResponse()     // Catch: java.lang.Exception -> L93
        L8b:
            r5.setValue(r3)     // Catch: java.lang.Exception -> L93
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)     // Catch: java.lang.Exception -> L93
            return r5
        L93:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.universallogin.SharedUIProviderImpl.performIdentityUserAuthenticatorsListQuery(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // d23.InterfaceC21201c
    @NotNull
    public Function2<InterfaceC3048a, Integer, Unit> showSharedUiScreen(@NotNull final EnumC21203e screen, @NotNull final Function1<? super InterfaceC31268a, Unit> navigateTo) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        switch (WhenMappings.$EnumSwitchMapping$0[screen.ordinal()]) {
            case 1:
                return C76975c.m241306c(-222937367, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-222937367, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous> (SharedUIProviderImpl.kt:89)");
                        }
                        final SharedUIProviderImpl sharedUIProviderImpl = SharedUIProviderImpl.this;
                        final EnumC21203e enumC21203e = screen;
                        final Function1<InterfaceC31268a, Unit> function1 = navigateTo;
                        Function0.m31516e(C76975c.m241308e(1452038147, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                invoke(interfaceC3048a2, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                    interfaceC3048a2.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1452038147, i15, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous>.<anonymous> (SharedUIProviderImpl.kt:90)");
                                }
                                ContextInput contextInput = sharedUIProviderImpl.contextInputProvider.getContextInput();
                                IdentityClientInfoInput identityClientInfoInput = sharedUIProviderImpl.getIdentityClientInfoInput();
                                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                C57156p0.m178112e0(contextInput, identityClientInfoInput, new IdentityClientContextInput(companion.m146518b(y00.f206477g), companion.m146518b(sharedUIProviderImpl.getPageLocation(enumC21203e))), new IdentityAddPhoneFormRequestInput(null, companion.m146518b(sharedUIProviderImpl.getIdentityLoginType(enumC21203e)), null, null, 13, null), null, null, true, sharedUIProviderImpl.getSMSOTPNavigationActionHandler(function1), null, interfaceC3048a2, 1572864, 304);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                });
            case 2:
                return C76975c.m241306c(-149033646, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-149033646, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous> (SharedUIProviderImpl.kt:113)");
                        }
                        final SharedUIProviderImpl sharedUIProviderImpl = SharedUIProviderImpl.this;
                        final Function1<InterfaceC31268a, Unit> function1 = navigateTo;
                        final EnumC21203e enumC21203e = screen;
                        Function0.m31516e(C76975c.m241308e(-1110300692, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                invoke(interfaceC3048a2, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                    interfaceC3048a2.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1110300692, i15, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous>.<anonymous> (SharedUIProviderImpl.kt:114)");
                                }
                                C68079x.m213693x(sharedUIProviderImpl.contextInputProvider.getContextInput(), sharedUIProviderImpl.getIdentityClientInfoInput(), new IdentityClientContextInput(AbstractC46506w0.INSTANCE.m146518b(y00.f206477g), null, 2, null), null, null, enumC21203e.getContext(), sharedUIProviderImpl.getSMSOTPNavigationActionHandler(function1), null, interfaceC3048a2, 0, 152);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                });
            case 3:
                return C76975c.m241306c(-900582799, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.3

                    /* compiled from: SharedUIProviderImpl.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.universallogin.SharedUIProviderImpl$showSharedUiScreen$3$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ Function1<InterfaceC31268a, Unit> $navigateTo;
                        final /* synthetic */ SharedUIProviderImpl this$0;

                        /* JADX WARN: Multi-variable type inference failed */
                        public AnonymousClass1(SharedUIProviderImpl sharedUIProviderImpl, Function1<? super InterfaceC31268a, Unit> function1) {
                            this.this$0 = sharedUIProviderImpl;
                            this.$navigateTo = function1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, SharedUIProviderImpl sharedUIProviderImpl) {
                            C84086k.m264625d(interfaceC84103o0, sharedUIProviderImpl.ioDispatcher, null, new SharedUIProviderImpl$showSharedUiScreen$3$1$1$1$1(sharedUIProviderImpl, null), 2, null);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1861849845, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous>.<anonymous> (SharedUIProviderImpl.kt:132)");
                            }
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                            if (objMo12199O == companion.m12453a()) {
                                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                                interfaceC3048a.mo12187I(c53498u);
                                objMo12199O = c53498u;
                            }
                            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                            InterfaceC53449i1<IdentityUserAuthenticatorsListSuccessResponse> sendCodeState = this.this$0.getSendCodeState();
                            InterfaceC29132d sMSOTPNavigationActionHandler = this.this$0.getSMSOTPNavigationActionHandler(this.$navigateTo);
                            interfaceC3048a.mo12271u(909561328);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(this.this$0);
                            final SharedUIProviderImpl sharedUIProviderImpl = this.this$0;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                                objMo12199O2 = new kotlin.jvm.functions.Function0() { // from class: com.expedia.bookings.universallogin.a
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SharedUIProviderImpl.C128033.AnonymousClass1.invoke$lambda$1$lambda$0(coroutineScope, sharedUIProviderImpl);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            interfaceC3048a.mo12262r();
                            C36259s.m108441r(null, sendCodeState, sMSOTPNavigationActionHandler, null, null, null, (kotlin.jvm.functions.Function0) objMo12199O2, interfaceC3048a, 0, 57);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-900582799, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous> (SharedUIProviderImpl.kt:131)");
                        }
                        Function0.m31516e(C76975c.m241308e(-1861849845, true, new AnonymousClass1(SharedUIProviderImpl.this, navigateTo), interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                });
            case 4:
            case 5:
                return C76975c.m241306c(-1652131952, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1652131952, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous> (SharedUIProviderImpl.kt:150)");
                        }
                        final SharedUIProviderImpl sharedUIProviderImpl = SharedUIProviderImpl.this;
                        final EnumC21203e enumC21203e = screen;
                        final Function1<InterfaceC31268a, Unit> function1 = navigateTo;
                        Function0.m31516e(C76975c.m241308e(1681568298, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.4.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                invoke(interfaceC3048a2, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                MigrationFlowContext migrationFlowContext;
                                EnumC81323l3 flowScenario;
                                String rawValue;
                                MigrationFlowContext migrationFlowContext2;
                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                    interfaceC3048a2.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1681568298, i15, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous>.<anonymous> (SharedUIProviderImpl.kt:151)");
                                }
                                ContextInput contextInput = sharedUIProviderImpl.contextInputProvider.getContextInput();
                                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                IdentityClientContextInput identityClientContextInput = new IdentityClientContextInput(companion.m146518b(y00.f206477g), companion.m146518b(sharedUIProviderImpl.getPageLocation(enumC21203e)));
                                AbstractC46506w0.Present presentM146518b = companion.m146518b(enumC21203e.getContext());
                                IdentitySuccessResponse.FlowContext flowContext = enumC21203e.getFlowContext();
                                String str = null;
                                IdentityAuthenticateByOTPFormRequestInput identityAuthenticateByOTPFormRequestInput = new IdentityAuthenticateByOTPFormRequestInput(null, companion.m146519c((flowContext == null || (migrationFlowContext2 = flowContext.getMigrationFlowContext()) == null) ? null : migrationFlowContext2.getEmail()), null, null, presentM146518b, 13, null);
                                InterfaceC29132d sMSOTPNavigationActionHandler = sharedUIProviderImpl.getSMSOTPNavigationActionHandler(function1);
                                IdentitySuccessResponse.FlowContext flowContext2 = enumC21203e.getFlowContext();
                                if (flowContext2 != null && (migrationFlowContext = flowContext2.getMigrationFlowContext()) != null && (flowScenario = migrationFlowContext.getFlowScenario()) != null && (rawValue = flowScenario.getRawValue()) != null && rawValue.length() != 0) {
                                    str = rawValue;
                                }
                                C33863f0.m100614H(contextInput, identityClientContextInput, identityAuthenticateByOTPFormRequestInput, sMSOTPNavigationActionHandler, str, null, null, null, null, interfaceC3048a2, 0, 480);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                });
            case 6:
                return C76975c.m241306c(1891286191, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1891286191, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous> (SharedUIProviderImpl.kt:172)");
                        }
                        final SharedUIProviderImpl sharedUIProviderImpl = SharedUIProviderImpl.this;
                        final EnumC21203e enumC21203e = screen;
                        final Function1<InterfaceC31268a, Unit> function1 = navigateTo;
                        Function0.m31516e(C76975c.m241308e(930019145, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.5.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                invoke(interfaceC3048a2, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                    interfaceC3048a2.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(930019145, i15, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous>.<anonymous> (SharedUIProviderImpl.kt:173)");
                                }
                                ContextInput contextInput = sharedUIProviderImpl.contextInputProvider.getContextInput();
                                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                C43271t.m136544s(contextInput, new IdentityClientContextInput(companion.m146518b(y00.f206477g), companion.m146518b(sharedUIProviderImpl.getPageLocation(enumC21203e))), new IdentityAuthenticateByPasswordFormRequestInput(null, companion.m146519c(enumC21203e.getEmail()), companion.m146518b(enumC21203e.getContext()), 1, null), null, null, sharedUIProviderImpl.getSMSOTPNavigationActionHandler(function1), null, null, interfaceC3048a2, 0, 216);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                });
            case 7:
                return C76975c.m241306c(1139737038, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.6

                    /* compiled from: SharedUIProviderImpl.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.universallogin.SharedUIProviderImpl$showSharedUiScreen$6$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ Function1<InterfaceC31268a, Unit> $navigateTo;
                        final /* synthetic */ EnumC21203e $screen;
                        final /* synthetic */ SharedUIProviderImpl this$0;

                        /* JADX WARN: Multi-variable type inference failed */
                        public AnonymousClass1(EnumC21203e enumC21203e, SharedUIProviderImpl sharedUIProviderImpl, Function1<? super InterfaceC31268a, Unit> function1) {
                            this.$screen = enumC21203e;
                            this.this$0 = sharedUIProviderImpl;
                            this.$navigateTo = function1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(SharedUIProviderImpl sharedUIProviderImpl, Function1 function1, InterfaceC84932h action) {
                            Intrinsics.checkNotNullParameter(action, "action");
                            sharedUIProviderImpl.onActionMergeScreen(action, function1);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(178469992, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous>.<anonymous> (SharedUIProviderImpl.kt:194)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                            MigrationIdentifiers migrationIdentifiers = this.$screen.getMigrationIdentifiers();
                            AbstractC46506w0.Present presentM146518b = companion2.m146518b(migrationIdentifiers != null ? migrationIdentifiers.getCmsToken() : null);
                            MigrationIdentifiers migrationIdentifiers2 = this.$screen.getMigrationIdentifiers();
                            AbstractC46506w0.Present presentM146518b2 = companion2.m146518b(migrationIdentifiers2 != null ? migrationIdentifiers2.getAuthStepVariant() : null);
                            AbstractC46506w0.Present presentM146518b3 = companion2.m146518b(this.this$0.getIdentityClientContext());
                            AbstractC46506w0.Present presentM146518b4 = companion2.m146518b(null);
                            ij1.Companion companion3 = ij1.INSTANCE;
                            MigrationIdentifiers migrationIdentifiers3 = this.$screen.getMigrationIdentifiers();
                            String scenario = migrationIdentifiers3 != null ? migrationIdentifiers3.getScenario() : null;
                            if (scenario == null) {
                                scenario = "";
                            }
                            AbstractC46506w0.Present presentM146518b5 = companion2.m146518b(new AccountMergeRequestContextInput(presentM146518b, presentM146518b2, presentM146518b3, presentM146518b4, companion2.m146518b(companion3.m151646a(scenario))));
                            interfaceC3048a.mo12271u(909653138);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$navigateTo);
                            final SharedUIProviderImpl sharedUIProviderImpl = this.this$0;
                            final Function1<InterfaceC31268a, Unit> function1 = this.$navigateTo;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.bookings.universallogin.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SharedUIProviderImpl.C128066.AnonymousClass1.invoke$lambda$1$lambda$0(sharedUIProviderImpl, function1, (InterfaceC84932h) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C84941q.m267187b(presentM146518b5, null, null, null, null, false, null, null, null, companion, true, (Function1) objMo12199O, interfaceC3048a, 805306368, 6, 510);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1139737038, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous> (SharedUIProviderImpl.kt:193)");
                        }
                        Function0.m31516e(C76975c.m241308e(178469992, true, new AnonymousClass1(screen, this, navigateTo), interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                });
            case 8:
                return C76975c.m241306c(388187885, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.7

                    /* compiled from: SharedUIProviderImpl.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.universallogin.SharedUIProviderImpl$showSharedUiScreen$7$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ Function1<InterfaceC31268a, Unit> $navigateTo;
                        final /* synthetic */ EnumC21203e $screen;
                        final /* synthetic */ SharedUIProviderImpl this$0;

                        /* JADX WARN: Multi-variable type inference failed */
                        public AnonymousClass1(SharedUIProviderImpl sharedUIProviderImpl, EnumC21203e enumC21203e, Function1<? super InterfaceC31268a, Unit> function1) {
                            this.this$0 = sharedUIProviderImpl;
                            this.$screen = enumC21203e;
                            this.$navigateTo = function1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(SharedUIProviderImpl sharedUIProviderImpl, Function1 function1, InterfaceC78995f action) {
                            Intrinsics.checkNotNullParameter(action, "action");
                            sharedUIProviderImpl.onUserDetailsAction(action, function1);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            d73 d73Var;
                            EnumC47821fm enumC47821fm;
                            d73 d73Var2;
                            String scenario;
                            Object objM122974b;
                            EnumC71299a authStepIdentifier;
                            String strName;
                            Object objM122974b2;
                            String scenario2;
                            Object objM122974b3;
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-573079161, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous>.<anonymous> (SharedUIProviderImpl.kt:221)");
                            }
                            ContextInput contextInput = this.this$0.contextInputProvider.getContextInput();
                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                            MigrationIdentifiers migrationIdentifiers = this.$screen.getMigrationIdentifiers();
                            AbstractC46506w0.Present presentM146518b = companion.m146518b(migrationIdentifiers != null ? migrationIdentifiers.getCmsToken() : null);
                            MigrationIdentifiers migrationIdentifiers2 = this.$screen.getMigrationIdentifiers();
                            AbstractC46506w0.Present presentM146518b2 = companion.m146518b(migrationIdentifiers2 != null ? migrationIdentifiers2.getAuthStepVariant() : null);
                            MigrationIdentifiers migrationIdentifiers3 = this.$screen.getMigrationIdentifiers();
                            if (migrationIdentifiers3 == null || (scenario2 = migrationIdentifiers3.getScenario()) == null) {
                                d73Var = null;
                            } else {
                                try {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM122974b3 = Result.m122974b(d73.valueOf(scenario2));
                                } catch (Throwable th4) {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    objM122974b3 = Result.m122974b(ResultKt.m122983a(th4));
                                }
                                d73 d73Var3 = d73.f189687o;
                                if (Result.m122979g(objM122974b3)) {
                                    objM122974b3 = d73Var3;
                                }
                                d73Var = (d73) objM122974b3;
                            }
                            AbstractC46506w0.Present presentM146518b3 = companion.m146518b(new IdentityUserDetailsFormRequestInput(presentM146518b, presentM146518b2, companion.m146518b(d73Var)));
                            AbstractC46506w0.Companion companion4 = AbstractC46506w0.INSTANCE;
                            AbstractC46506w0.Present presentM146518b4 = companion4.m146518b(this.this$0.getIdentityClientContext());
                            MigrationIdentifiers migrationIdentifiers4 = this.$screen.getMigrationIdentifiers();
                            AbstractC46506w0.Present presentM146518b5 = companion4.m146518b(new UserCommunicationConsentSectionRequestInput(companion4.m146518b(migrationIdentifiers4 != null ? migrationIdentifiers4.getAuthStepVariant() : null), presentM146518b4));
                            MigrationIdentifiers migrationIdentifiers5 = this.$screen.getMigrationIdentifiers();
                            String cmsToken = migrationIdentifiers5 != null ? migrationIdentifiers5.getCmsToken() : null;
                            MigrationIdentifiers migrationIdentifiers6 = this.$screen.getMigrationIdentifiers();
                            if (migrationIdentifiers6 == null || (authStepIdentifier = migrationIdentifiers6.getAuthStepIdentifier()) == null || (strName = authStepIdentifier.name()) == null) {
                                enumC47821fm = null;
                            } else {
                                try {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    objM122974b2 = Result.m122974b(EnumC47821fm.valueOf(strName));
                                } catch (Throwable th5) {
                                    Result.Companion companion6 = Result.INSTANCE;
                                    objM122974b2 = Result.m122974b(ResultKt.m122983a(th5));
                                }
                                EnumC47821fm enumC47821fm2 = EnumC47821fm.f191170m;
                                if (Result.m122979g(objM122974b2)) {
                                    objM122974b2 = enumC47821fm2;
                                }
                                enumC47821fm = (EnumC47821fm) objM122974b2;
                            }
                            MigrationIdentifiers migrationIdentifiers7 = this.$screen.getMigrationIdentifiers();
                            if (migrationIdentifiers7 == null || (scenario = migrationIdentifiers7.getScenario()) == null) {
                                d73Var2 = null;
                            } else {
                                try {
                                    Result.Companion companion7 = Result.INSTANCE;
                                    objM122974b = Result.m122974b(d73.valueOf(scenario));
                                } catch (Throwable th6) {
                                    Result.Companion companion8 = Result.INSTANCE;
                                    objM122974b = Result.m122974b(ResultKt.m122983a(th6));
                                }
                                d73 d73Var4 = d73.f189687o;
                                if (Result.m122979g(objM122974b)) {
                                    objM122974b = d73Var4;
                                }
                                d73Var2 = (d73) objM122974b;
                            }
                            MigrationIdentifiers migrationIdentifiers8 = this.$screen.getMigrationIdentifiers();
                            h82.MigrationIdentifiers migrationIdentifiers9 = new h82.MigrationIdentifiers(enumC47821fm, migrationIdentifiers8 != null ? migrationIdentifiers8.getAuthStepVariant() : null, cmsToken, d73Var2);
                            interfaceC3048a.mo12271u(909741554);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$navigateTo);
                            final SharedUIProviderImpl sharedUIProviderImpl = this.this$0;
                            final Function1<InterfaceC31268a, Unit> function1 = this.$navigateTo;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.bookings.universallogin.c
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SharedUIProviderImpl.C128077.AnonymousClass1.invoke$lambda$7$lambda$6(sharedUIProviderImpl, function1, (InterfaceC78995f) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C79003n.m247963j(contextInput, presentM146518b3, presentM146518b5, migrationIdentifiers9, null, null, null, (Function1) objMo12199O, interfaceC3048a, h82.MigrationIdentifiers.f118498e << 9, 112);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(388187885, i14, -1, "com.expedia.bookings.universallogin.SharedUIProviderImpl.showSharedUiScreen.<anonymous> (SharedUIProviderImpl.kt:220)");
                        }
                        Function0.m31516e(C76975c.m241308e(-573079161, true, new AnonymousClass1(SharedUIProviderImpl.this, screen, navigateTo), interfaceC3048a, 54), interfaceC3048a, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                });
            case 9:
                return ComposableSingletons$SharedUIProviderImplKt.INSTANCE.m279931getLambda1$project_travelocityRelease();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
