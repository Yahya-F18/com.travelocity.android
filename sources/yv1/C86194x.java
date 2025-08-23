package yv1;

import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.clickstream.schema_v5.Event;
import com.p063eg.shareduicomponents.customerprofile.account.NullDashboardException;
import cy.UniversalProfileCompletenessQuery;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C36721b2;
import kotlin.C7166j;
import kotlin.C73860g1;
import kotlin.C88646c;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46510y0;
import md.DashBoardAccountQuery;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliatesAccountDashboardNavigatorQuery;
import p378kc.AffiliateAccountResponse;
import p378kc.AffiliatesAccountDashboardNavigatorSuccessResponse;
import p580rm.UniversalProfileDashboardQuery;
import p699wb.CreditCardAccountPlacementQuery;
import p699wb.LoyaltyAccountSummaryQuery;
import p699wb.UniversalProfileQuery;
import qw1.InterfaceC63274u;
import qw1.ProfileCompletenessState;
import re.TravelerProfileSummaryResponse;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileDashboard;
import tz2.AbstractC74583o;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import w12.EnumC78671a;
import wz2.EnumC81214a;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import yv1.AbstractC86175e;

/* compiled from: AccountViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0095\u0001\u0010.\u001a\u00020-2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001d2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001d2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*¢\u0006\u0004\b.\u0010/J-\u00108\u001a\u00020-2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u001d\u0010=\u001a\u00020-2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002¢\u0006\u0004\b=\u0010>R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010@R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010@R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010@R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020*0X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010TR\u0018\u0010a\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010TR\u0018\u0010c\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010TR\u0018\u0010e\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010TR\u0018\u0010g\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010TR\u001b\u0010l\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020n0m8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR#\u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050u0t8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR#\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020{0u0t8\u0006¢\u0006\f\n\u0004\b|\u0010w\u001a\u0004\b}\u0010y¨\u0006\u007f"}, m122960d2 = {"Lyv1/x;", "Landroidx/lifecycle/d1;", "La03/n;", "Lrm/d$c;", "dashboardViewModel", "Lwb/k0$d;", "accountSummaryViewModel", "Lwb/o$g;", "accountPlacementViewModel", "Lic/e$c;", "affiliateAccountViewModel", "Lmd/a$e;", "publicProfileViewModel", "Lqw1/u;", "profileCompletenessViewModel", "Lwb/j1$b;", "travelerProfileSummaryViewModel", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetryProvider", "Lxv3/k0;", "io", "Lyv1/c;", "actionHandler", "Ltz2/o;", "experimentProvider", "<init>", "(La03/n;La03/n;La03/n;La03/n;La03/n;Lqw1/u;La03/n;Ltz2/v;Ltz2/u;Lxv3/k0;Lyv1/c;Ltz2/o;)V", "Lma/y0;", "loyaltyQuery", "dashboardQuery", "placementQuery", "affiliateAccountQuery", "publicProfileQuery", "Lcy/c$c;", "profileCompletenessQuery", "travelerProfileQuery", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "isForced", "isAffiliateUser", "", "y3", "(Lma/y0;Lma/y0;Lma/y0;Lma/y0;Lma/y0;Lma/y0;Lma/y0;Lwz2/a;Luz2/f;ZZ)V", "Lyv1/e;", "event", "Lmd0/qu4;", "universalProfileContextInput", "Lmd0/nt4;", "universalProfileClientInfoInput", "Lmd0/u40;", "contextInput", "B3", "(Lyv1/e;Lmd0/qu4;Lmd0/nt4;Lmd0/u40;)V", "", "Ltm/u1;", "impressions", "E3", "(Ljava/util/List;)V", "d", "La03/n;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "Lqw1/u;", "j", "k", "Ltz2/v;", "l", "Ltz2/u;", "m", "Lxv3/k0;", "n", "Lyv1/c;", "o", "Ltz2/o;", "Lxv3/b2;", "p", "Lxv3/b2;", "dashboardJob", "q", "profileCompletenessJob", "Law3/e0;", "r", "Law3/e0;", "z3", "()Law3/e0;", "signOutDialogState", "s", "rewardsJob", "t", "placementJob", "u", "affiliateAccountJob", Defaults.ABLY_VERSION_PARAM, "publicProfileJob", "w", "travelerProfileJob", "x", "Lkotlin/Lazy;", "C3", "()Z", "isPlacementFeatureEnabled", "Law3/i0;", "", "y", "Law3/i0;", "A3", "()Law3/i0;", "toastMessages", "Law3/s0;", "Luz2/d;", "z", "Law3/s0;", "x3", "()Law3/s0;", "accountSummaryState", "Lyv1/d;", "A", "getState", "state", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yv1.x */
/* loaded from: classes18.dex */
public final class C86194x extends AbstractC4086d1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<AccountData>> state;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<UniversalProfileDashboardQuery.Data> dashboardViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<LoyaltyAccountSummaryQuery.Data> accountSummaryViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<CreditCardAccountPlacementQuery.Data> accountPlacementViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<AffiliatesAccountDashboardNavigatorQuery.Data> affiliateAccountViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<DashBoardAccountQuery.Data> publicProfileViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC63274u profileCompletenessViewModel;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<UniversalProfileQuery.Data> travelerProfileSummaryViewModel;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 io;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC86173c actionHandler;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: p, reason: from kotlin metadata */
    public InterfaceC84046b2 dashboardJob;

    /* renamed from: q, reason: from kotlin metadata */
    public InterfaceC84046b2 profileCompletenessJob;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> signOutDialogState;

    /* renamed from: s, reason: from kotlin metadata */
    public InterfaceC84046b2 rewardsJob;

    /* renamed from: t, reason: from kotlin metadata */
    public InterfaceC84046b2 placementJob;

    /* renamed from: u, reason: from kotlin metadata */
    public InterfaceC84046b2 affiliateAccountJob;

    /* renamed from: v, reason: from kotlin metadata */
    public InterfaceC84046b2 publicProfileJob;

    /* renamed from: w, reason: from kotlin metadata */
    public InterfaceC84046b2 travelerProfileJob;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Lazy isPlacementFeatureEnabled;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> toastMessages;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<LoyaltyAccountSummaryQuery.Data>> accountSummaryState;

    /* compiled from: AccountViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountViewModel$getData$1", m123675f = "AccountViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv1.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355761d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<UniversalProfileDashboardQuery.Data> f355763f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f355764g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f355765h;

        /* renamed from: i */
        public final /* synthetic */ boolean f355766i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC46510y0<UniversalProfileDashboardQuery.Data> interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f355763f = interfaceC46510y0;
            this.f355764g = enumC81214a;
            this.f355765h = enumC76865f;
            this.f355766i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C86194x.this.new a(this.f355763f, this.f355764g, this.f355765h, this.f355766i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355761d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C86194x.this.dashboardViewModel.mo241L2(this.f355763f, this.f355764g, this.f355765h, this.f355766i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountViewModel$getData$2", m123675f = "AccountViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv1.x$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355767d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<UniversalProfileQuery.Data> f355769f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f355770g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f355771h;

        /* renamed from: i */
        public final /* synthetic */ boolean f355772i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC46510y0<UniversalProfileQuery.Data> interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f355769f = interfaceC46510y0;
            this.f355770g = enumC81214a;
            this.f355771h = enumC76865f;
            this.f355772i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C86194x.this.new b(this.f355769f, this.f355770g, this.f355771h, this.f355772i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355767d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C86194x.this.travelerProfileSummaryViewModel.mo241L2(this.f355769f, this.f355770g, this.f355771h, this.f355772i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountViewModel$getData$3", m123675f = "AccountViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv1.x$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355773d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<LoyaltyAccountSummaryQuery.Data> f355775f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f355776g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f355777h;

        /* renamed from: i */
        public final /* synthetic */ boolean f355778i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC46510y0<LoyaltyAccountSummaryQuery.Data> interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f355775f = interfaceC46510y0;
            this.f355776g = enumC81214a;
            this.f355777h = enumC76865f;
            this.f355778i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C86194x.this.new c(this.f355775f, this.f355776g, this.f355777h, this.f355778i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355773d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C86194x.this.accountSummaryViewModel.mo241L2(this.f355775f, this.f355776g, this.f355777h, this.f355778i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountViewModel$getData$4", m123675f = "AccountViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv1.x$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355779d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<CreditCardAccountPlacementQuery.Data> f355781f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f355782g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f355783h;

        /* renamed from: i */
        public final /* synthetic */ boolean f355784i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC46510y0<CreditCardAccountPlacementQuery.Data> interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f355781f = interfaceC46510y0;
            this.f355782g = enumC81214a;
            this.f355783h = enumC76865f;
            this.f355784i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C86194x.this.new d(this.f355781f, this.f355782g, this.f355783h, this.f355784i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355779d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C86194x.this.accountPlacementViewModel.mo241L2(this.f355781f, this.f355782g, this.f355783h, this.f355784i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountViewModel$getData$5", m123675f = "AccountViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv1.x$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355785d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<AffiliatesAccountDashboardNavigatorQuery.Data> f355787f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f355788g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f355789h;

        /* renamed from: i */
        public final /* synthetic */ boolean f355790i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC46510y0<AffiliatesAccountDashboardNavigatorQuery.Data> interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f355787f = interfaceC46510y0;
            this.f355788g = enumC81214a;
            this.f355789h = enumC76865f;
            this.f355790i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C86194x.this.new e(this.f355787f, this.f355788g, this.f355789h, this.f355790i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355785d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C86194x.this.affiliateAccountViewModel.mo241L2(this.f355787f, this.f355788g, this.f355789h, this.f355790i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountViewModel$getData$6", m123675f = "AccountViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv1.x$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355791d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC46510y0<DashBoardAccountQuery.Data> f355792e;

        /* renamed from: f */
        public final /* synthetic */ C86194x f355793f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f355794g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f355795h;

        /* renamed from: i */
        public final /* synthetic */ boolean f355796i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC46510y0<DashBoardAccountQuery.Data> interfaceC46510y0, C86194x c86194x, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f355792e = interfaceC46510y0;
            this.f355793f = c86194x;
            this.f355794g = enumC81214a;
            this.f355795h = enumC76865f;
            this.f355796i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f355792e, this.f355793f, this.f355794g, this.f355795h, this.f355796i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355791d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC46510y0<DashBoardAccountQuery.Data> interfaceC46510y0 = this.f355792e;
            if (interfaceC46510y0 != null) {
                C86194x c86194x = this.f355793f;
                c86194x.publicProfileViewModel.mo241L2(interfaceC46510y0, this.f355794g, this.f355795h, this.f355796i);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AccountViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountViewModel$getData$7", m123675f = "AccountViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv1.x$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355797d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<UniversalProfileCompletenessQuery.Data> f355799f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f355800g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f355801h;

        /* renamed from: i */
        public final /* synthetic */ boolean f355802i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC46510y0<UniversalProfileCompletenessQuery.Data> interfaceC46510y0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f355799f = interfaceC46510y0;
            this.f355800g = enumC81214a;
            this.f355801h = enumC76865f;
            this.f355802i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C86194x.this.new g(this.f355799f, this.f355800g, this.f355801h, this.f355802i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355797d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C86194x.this.profileCompletenessViewModel.mo196742s0(this.f355799f, this.f355800g, this.f355801h, this.f355802i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yv1.x$h */
    public static final class h implements InterfaceC5604i<AbstractC76863d<? extends AccountData>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i[] f355803d;

        /* compiled from: Zip.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yv1.x$h$a */
        public static final class a implements Function0<Object[]> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i[] f355804d;

            public a(InterfaceC5604i[] interfaceC5604iArr) {
                this.f355804d = interfaceC5604iArr;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object[] invoke() {
                return new Object[this.f355804d.length];
            }
        }

        /* compiled from: Zip.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "T", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountViewModel$special$$inlined$combine$1$3", m123675f = "AccountViewModel.kt", m123676l = {288}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: yv1.x$h$b */
        public static final class b extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC76863d<? extends AccountData>>, Object[], Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f355805d;

            /* renamed from: e */
            public /* synthetic */ Object f355806e;

            /* renamed from: f */
            public /* synthetic */ Object f355807f;

            public b(Continuation continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends AccountData>> interfaceC5606j, Object[] objArr, Continuation<? super Unit> continuation) {
                b bVar = new b(continuation);
                bVar.f355806e = interfaceC5606j;
                bVar.f355807f = objArr;
                return bVar.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object error;
                UniversalProfileQuery.UniversalProfile universalProfile;
                UniversalProfileQuery.TravelerProfileSummary travelerProfileSummary;
                DashBoardAccountQuery.UniversalProfile universalProfile2;
                DashBoardAccountQuery.Dashboard dashboard;
                AffiliatesAccountDashboardNavigatorQuery.AffiliatesAccount affiliatesAccount;
                AffiliateAccountResponse affiliateAccountResponse;
                AffiliateAccountResponse.AccountDashboardNavigator accountDashboardNavigator;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f355805d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f355806e;
                    Object[] objArr = (Object[]) this.f355807f;
                    Object obj2 = objArr[0];
                    Intrinsics.m123813h(obj2, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult<com.bex.graphqlmodels.spinner.customerProfile.UniversalProfileDashboardQuery.Data>");
                    AbstractC76863d abstractC76863d = (AbstractC76863d) obj2;
                    Object obj3 = objArr[1];
                    Intrinsics.m123813h(obj3, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult<com.bex.graphqlmodels.CreditCardAccountPlacementQuery.Data>");
                    AbstractC76863d abstractC76863d2 = (AbstractC76863d) obj3;
                    Object obj4 = objArr[2];
                    Intrinsics.m123813h(obj4, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult<com.bex.graphqlmodels.affiliate.toolbox.AffiliatesAccountDashboardNavigatorQuery.Data>");
                    AbstractC76863d abstractC76863d3 = (AbstractC76863d) obj4;
                    ProfileCompletenessState profileCompletenessState = (ProfileCompletenessState) objArr[3];
                    Object obj5 = objArr[4];
                    Intrinsics.m123813h(obj5, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult<com.bex.graphqlmodels.UniversalProfileQuery.Data>");
                    AbstractC76863d abstractC76863d4 = (AbstractC76863d) obj5;
                    Object obj6 = objArr[5];
                    Intrinsics.m123813h(obj6, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult<com.bex.graphqlmodels.connections.oneGraph.DashBoardAccountQuery.Data>");
                    AbstractC76863d abstractC76863d5 = (AbstractC76863d) obj6;
                    TravelerProfileSummaryResponse travelerProfileSummaryResponse = null;
                    if (abstractC76863d instanceof AbstractC76863d.Loading) {
                        error = new AbstractC76863d.Loading(null, null, 2, null);
                    } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                        UniversalProfileDashboard universalProfileDashboard = ((UniversalProfileDashboardQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getUniversalProfile().getDashboard().getUniversalProfileDashboard();
                        if (universalProfileDashboard != null) {
                            CreditCardAccountPlacementQuery.Data data = (CreditCardAccountPlacementQuery.Data) abstractC76863d2.mo240752a();
                            CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement = data != null ? data.getCreditCardAccountPlacement() : null;
                            AffiliatesAccountDashboardNavigatorQuery.Data data2 = (AffiliatesAccountDashboardNavigatorQuery.Data) abstractC76863d3.mo240752a();
                            AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse = (data2 == null || (affiliatesAccount = data2.getAffiliatesAccount()) == null || (affiliateAccountResponse = affiliatesAccount.getAffiliateAccountResponse()) == null || (accountDashboardNavigator = affiliateAccountResponse.getAccountDashboardNavigator()) == null) ? null : accountDashboardNavigator.getAffiliatesAccountDashboardNavigatorSuccessResponse();
                            DashBoardAccountQuery.Data data3 = (DashBoardAccountQuery.Data) abstractC76863d5.mo240752a();
                            DashBoardAccountQuery.OnUniversalProfileDashboardComponent onUniversalProfileDashboardComponent = (data3 == null || (universalProfile2 = data3.getUniversalProfile()) == null || (dashboard = universalProfile2.getDashboard()) == null) ? null : dashboard.getOnUniversalProfileDashboardComponent();
                            UniversalProfileQuery.Data data4 = (UniversalProfileQuery.Data) abstractC76863d4.mo240752a();
                            if (data4 != null && (universalProfile = data4.getUniversalProfile()) != null && (travelerProfileSummary = universalProfile.getTravelerProfileSummary()) != null) {
                                travelerProfileSummaryResponse = travelerProfileSummary.getTravelerProfileSummaryResponse();
                            }
                            error = new AbstractC76863d.Success(new AccountData(universalProfileDashboard, creditCardAccountPlacement, travelerProfileSummaryResponse, affiliatesAccountDashboardNavigatorSuccessResponse, onUniversalProfileDashboardComponent, profileCompletenessState), false, null, null, 14, null);
                        } else {
                            error = new AbstractC76863d.Error(null, NullDashboardException.f45018d, null, null, 12, null);
                        }
                    } else {
                        if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        error = new AbstractC76863d.Error(null, ((AbstractC76863d.Error) abstractC76863d).getThrowable(), null, null, 12, null);
                    }
                    this.f355805d = 1;
                    if (interfaceC5606j.emit(error, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }
        }

        public h(InterfaceC5604i[] interfaceC5604iArr) {
            this.f355803d = interfaceC5604iArr;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends AccountData>> interfaceC5606j, Continuation continuation) {
            InterfaceC5604i[] interfaceC5604iArr = this.f355803d;
            Object objM30397a = C7166j.m30397a(interfaceC5606j, interfaceC5604iArr, new a(interfaceC5604iArr), new b(null), continuation);
            return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
        }
    }

    /* compiled from: AccountViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountViewModel$trackImpressions$1", m123675f = "AccountViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: yv1.x$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355808d;

        /* renamed from: e */
        public final /* synthetic */ List<UniversalProfileAnalyticEvent> f355809e;

        /* renamed from: f */
        public final /* synthetic */ C86194x f355810f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List<UniversalProfileAnalyticEvent> list, C86194x c86194x, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f355809e = list;
            this.f355810f = c86194x;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f355809e, this.f355810f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355808d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<UniversalProfileAnalyticEvent> list = this.f355809e;
            C86194x c86194x = this.f355810f;
            for (UniversalProfileAnalyticEvent universalProfileAnalyticEvent : list) {
                Event eventM278536b = C88646c.m278536b(universalProfileAnalyticEvent);
                if (eventM278536b != null) {
                    c86194x.tracking.track(eventM278536b, universalProfileAnalyticEvent.getPayload().toString());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C86194x(@NotNull InterfaceC0087n<UniversalProfileDashboardQuery.Data> dashboardViewModel, @NotNull InterfaceC0087n<LoyaltyAccountSummaryQuery.Data> accountSummaryViewModel, @NotNull InterfaceC0087n<CreditCardAccountPlacementQuery.Data> accountPlacementViewModel, @NotNull InterfaceC0087n<AffiliatesAccountDashboardNavigatorQuery.Data> affiliateAccountViewModel, @NotNull InterfaceC0087n<DashBoardAccountQuery.Data> publicProfileViewModel, @NotNull InterfaceC63274u profileCompletenessViewModel, @NotNull InterfaceC0087n<UniversalProfileQuery.Data> travelerProfileSummaryViewModel, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC74589u telemetryProvider, @NotNull AbstractC84087k0 io4, @NotNull InterfaceC86173c actionHandler, @NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(dashboardViewModel, "dashboardViewModel");
        Intrinsics.checkNotNullParameter(accountSummaryViewModel, "accountSummaryViewModel");
        Intrinsics.checkNotNullParameter(accountPlacementViewModel, "accountPlacementViewModel");
        Intrinsics.checkNotNullParameter(affiliateAccountViewModel, "affiliateAccountViewModel");
        Intrinsics.checkNotNullParameter(publicProfileViewModel, "publicProfileViewModel");
        Intrinsics.checkNotNullParameter(profileCompletenessViewModel, "profileCompletenessViewModel");
        Intrinsics.checkNotNullParameter(travelerProfileSummaryViewModel, "travelerProfileSummaryViewModel");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(io4, "io");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.dashboardViewModel = dashboardViewModel;
        this.accountSummaryViewModel = accountSummaryViewModel;
        this.accountPlacementViewModel = accountPlacementViewModel;
        this.affiliateAccountViewModel = affiliateAccountViewModel;
        this.publicProfileViewModel = publicProfileViewModel;
        this.profileCompletenessViewModel = profileCompletenessViewModel;
        this.travelerProfileSummaryViewModel = travelerProfileSummaryViewModel;
        this.tracking = tracking;
        this.telemetryProvider = telemetryProvider;
        this.io = io4;
        this.actionHandler = actionHandler;
        this.experimentProvider = experimentProvider;
        this.signOutDialogState = C5629u0.m25784a(Boolean.FALSE);
        this.isPlacementFeatureEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: yv1.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C86194x.m270600D3(this.f355736d));
            }
        });
        this.toastMessages = profileCompletenessViewModel.mo196743w1();
        this.accountSummaryState = accountSummaryViewModel.getState();
        this.state = C5608k.m25683d0(new h((InterfaceC5604i[]) CollectionsKt.m123352q1(C41063f.m123530q(dashboardViewModel.getState(), accountPlacementViewModel.getState(), affiliateAccountViewModel.getState(), profileCompletenessViewModel.getState(), travelerProfileSummaryViewModel.getState(), publicProfileViewModel.getState())).toArray(new InterfaceC5604i[0])), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new AbstractC76863d.Loading(null, null, 2, null));
    }

    /* renamed from: D3 */
    public static final boolean m270600D3(C86194x c86194x) {
        return c86194x.experimentProvider.resolveExperiment(EnumC78671a.f322373C1.getId()).isVariant1();
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC5605i0<String> m270610A3() {
        return this.toastMessages;
    }

    /* renamed from: B3 */
    public final void m270611B3(@NotNull AbstractC86175e event, @NotNull UniversalProfileContextInput universalProfileContextInput, @NotNull UniversalProfileClientInfoInput universalProfileClientInfoInput, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(universalProfileContextInput, "universalProfileContextInput");
        Intrinsics.checkNotNullParameter(universalProfileClientInfoInput, "universalProfileClientInfoInput");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        if (event instanceof AbstractC86175e.ShowSignOutDialog) {
            m270613E3(((AbstractC86175e.ShowSignOutDialog) event).m270544a());
            this.signOutDialogState.setValue(Boolean.TRUE);
            return;
        }
        if (event instanceof AbstractC86175e.DismissSignOutDialog) {
            m270613E3(((AbstractC86175e.DismissSignOutDialog) event).m270541a());
            this.signOutDialogState.setValue(Boolean.FALSE);
            return;
        }
        if (event instanceof AbstractC86175e.Action) {
            AbstractC86175e.Action action = (AbstractC86175e.Action) event;
            m270613E3(action.m270539b());
            this.actionHandler.handle(action.getAction());
        } else if (event instanceof AbstractC86175e.ProfileCompletenessAction) {
            AbstractC86175e.ProfileCompletenessAction profileCompletenessAction = (AbstractC86175e.ProfileCompletenessAction) event;
            this.profileCompletenessViewModel.mo196741c3(profileCompletenessAction.getAction(), profileCompletenessAction.getPromptType(), universalProfileContextInput, universalProfileClientInfoInput, contextInput);
        } else if (event instanceof AbstractC86175e.Analytics) {
            m270613E3(((AbstractC86175e.Analytics) event).m270540a());
        } else {
            if (!(event instanceof AbstractC86175e.Unknown)) {
                throw new NoWhenBranchMatchedException();
            }
            C74588t.m234663a(this.telemetryProvider, new AbstractC74587s.Error("AccountViewModel", "Can't handle unknown action", C41076s.m123584f(TuplesKt.m122991a("action", String.valueOf(((AbstractC86175e.Unknown) event).getAction())))));
        }
    }

    /* renamed from: C3 */
    public final boolean m270612C3() {
        return ((Boolean) this.isPlacementFeatureEnabled.getValue()).booleanValue();
    }

    /* renamed from: E3 */
    public final void m270613E3(List<UniversalProfileAnalyticEvent> impressions) {
        C84086k.m264625d(C4089e1.m18680a(this), this.io, null, new i(impressions, this, null), 2, null);
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<AccountData>> getState() {
        return this.state;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC5625s0<AbstractC76863d<LoyaltyAccountSummaryQuery.Data>> m270614x3() {
        return this.accountSummaryState;
    }

    /* renamed from: y3 */
    public final void m270615y3(@NotNull InterfaceC46510y0<LoyaltyAccountSummaryQuery.Data> loyaltyQuery, @NotNull InterfaceC46510y0<UniversalProfileDashboardQuery.Data> dashboardQuery, @NotNull InterfaceC46510y0<CreditCardAccountPlacementQuery.Data> placementQuery, @NotNull InterfaceC46510y0<AffiliatesAccountDashboardNavigatorQuery.Data> affiliateAccountQuery, InterfaceC46510y0<DashBoardAccountQuery.Data> publicProfileQuery, @NotNull InterfaceC46510y0<UniversalProfileCompletenessQuery.Data> profileCompletenessQuery, @NotNull InterfaceC46510y0<UniversalProfileQuery.Data> travelerProfileQuery, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean isForced, boolean isAffiliateUser) {
        C86194x c86194x;
        C86194x c86194x2;
        C86194x c86194x3;
        C86194x c86194x4;
        Intrinsics.checkNotNullParameter(loyaltyQuery, "loyaltyQuery");
        Intrinsics.checkNotNullParameter(dashboardQuery, "dashboardQuery");
        Intrinsics.checkNotNullParameter(placementQuery, "placementQuery");
        Intrinsics.checkNotNullParameter(affiliateAccountQuery, "affiliateAccountQuery");
        Intrinsics.checkNotNullParameter(profileCompletenessQuery, "profileCompletenessQuery");
        Intrinsics.checkNotNullParameter(travelerProfileQuery, "travelerProfileQuery");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        InterfaceC84046b2 interfaceC84046b2 = this.dashboardJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        InterfaceC84046b2 interfaceC84046b22 = this.rewardsJob;
        if (interfaceC84046b22 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
        }
        InterfaceC84046b2 interfaceC84046b23 = this.placementJob;
        if (interfaceC84046b23 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b23, null, 1, null);
        }
        InterfaceC84046b2 interfaceC84046b24 = this.affiliateAccountJob;
        if (interfaceC84046b24 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b24, null, 1, null);
        }
        InterfaceC84046b2 interfaceC84046b25 = this.publicProfileJob;
        if (interfaceC84046b25 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b25, null, 1, null);
        }
        InterfaceC84046b2 interfaceC84046b26 = this.profileCompletenessJob;
        if (interfaceC84046b26 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b26, null, 1, null);
        }
        this.dashboardJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(dashboardQuery, cacheStrategy, fetchStrategy, isForced, null), 3, null);
        if (C36721b2.m109742h(this.experimentProvider) && C73860g1.m232959c(this.experimentProvider)) {
            c86194x = this;
            c86194x.travelerProfileJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(travelerProfileQuery, cacheStrategy, fetchStrategy, isForced, null), 3, null);
        } else {
            c86194x = this;
        }
        C86194x c86194x5 = c86194x;
        c86194x5.rewardsJob = C84086k.m264625d(C4089e1.m18680a(c86194x), null, null, c86194x5.new c(loyaltyQuery, cacheStrategy, fetchStrategy, isForced, null), 3, null);
        if (c86194x5.m270612C3()) {
            c86194x2 = c86194x5;
            c86194x2.placementJob = C84086k.m264625d(C4089e1.m18680a(c86194x5), null, null, c86194x5.new d(placementQuery, cacheStrategy, fetchStrategy, isForced, null), 3, null);
        } else {
            c86194x2 = c86194x5;
        }
        if (isAffiliateUser && C36721b2.m109737c(c86194x2.experimentProvider)) {
            c86194x3 = c86194x2;
            c86194x3.affiliateAccountJob = C84086k.m264625d(C4089e1.m18680a(c86194x2), null, null, c86194x3.new e(affiliateAccountQuery, cacheStrategy, fetchStrategy, isForced, null), 3, null);
        } else {
            c86194x3 = c86194x2;
        }
        if (C73860g1.m232958b(c86194x3.experimentProvider)) {
            C86194x c86194x6 = c86194x3;
            c86194x4 = c86194x6;
            c86194x4.publicProfileJob = C84086k.m264625d(C4089e1.m18680a(c86194x3), null, null, new f(publicProfileQuery, c86194x6, cacheStrategy, fetchStrategy, isForced, null), 3, null);
        } else {
            c86194x4 = c86194x3;
        }
        this.profileCompletenessJob = C84086k.m264625d(C4089e1.m18680a(c86194x4), null, null, new g(profileCompletenessQuery, cacheStrategy, fetchStrategy, isForced, null), 3, null);
    }

    @NotNull
    /* renamed from: z3 */
    public final InterfaceC5597e0<Boolean> m270616z3() {
        return this.signOutDialogState;
    }
}
