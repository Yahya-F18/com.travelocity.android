package yv1;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2831w2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4126q;
import androidx.view.C4111l1;
import androidx.view.C4124p0;
import androidx.view.LifecycleDestroyedException;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.appsflyer.AdRevenueScheme;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.profile.account.AccountActionHandlerImpl;
import com.expediagroup.egds.tokens.C18518c;
import cy.UniversalProfileCompletenessQuery;
import du3.C23268a;
import gw1.C30890t;
import ii2.C34680q;
import ii2.EnumC34681q0;
import java.util.List;
import java.util.UUID;
import kj1.C40572i0;
import kotlin.C36721b2;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C88680n0;
import kotlin.C88683o0;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC88677m0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import md.DashBoardAccountQuery;
import md0.AffiliatesClientContextInput;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileCompletenessModuleContextInput;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliatesAccountDashboardNavigatorQuery;
import p378kc.AffiliatesAccountDashboardNavigatorSuccessResponse;
import p378kc.AffiliatesCoachMark;
import p378kc.AffiliatesMessagingCard;
import p378kc.AffiliatesNavigateAction;
import p580rm.UniversalProfileDashboardQuery;
import p658v0.C76975c;
import p659v1.InterfaceC77038w;
import p699wb.CreditCardAccountPlacementQuery;
import p699wb.LoyaltyAccountSummaryQuery;
import p699wb.UniversalProfileQuery;
import qw1.C63271r;
import qw1.C63276w;
import qw1.InterfaceC63254a;
import qw1.ProfileCompletenessState;
import re.TravelerProfileSummaryResponse;
import rz2.C66903q;
import tm.UniversalProfileDashboard;
import tm.UniversalProfileDashboardMessagingCard;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import wz2.EnumC81214a;
import xs1.C83916h;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import ys1.C86029d;
import yv1.AbstractC86171a;
import yv1.AbstractC86175e;
import yv1.C86190t;

/* compiled from: Account.kt */
@Metadata(m122959d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u009d\u0001\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aÁ\u0001\u00102\u001a\u00020\u00142\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0 0\u001f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010'\u001a\u00020&2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00140+2\u0006\u0010.\u001a\u00020\b2\b\b\u0002\u0010/\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u00100\u001a\u00020\b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0001¢\u0006\u0004\b2\u00103\u001aA\u00108\u001a\u00020\u00142\"\u00107\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020)\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001405\u0012\u0006\u0012\u0004\u0018\u000106042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0004\b8\u00109\u001a³\u0001\u0010:\u001a\u00020\u00142\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0 0\u001f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010'\u001a\u00020&2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00140+2\u0006\u0010.\u001a\u00020\b2\b\b\u0002\u0010/\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u00100\u001a\u00020\b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0001¢\u0006\u0004\b:\u0010;\u001a\u009d\u0001\u0010J\u001a\u00020\u00142\b\u0010=\u001a\u0004\u0018\u00010<2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010'\u001a\u00020&2\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010\t\u001a\u00020\b2\b\u0010H\u001a\u0004\u0018\u00010G2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00140+2\u0006\u0010.\u001a\u00020\b2\b\b\u0002\u0010I\u001a\u00020\bH\u0003¢\u0006\u0004\bJ\u0010K\u001as\u0010P\u001a\u00020\u00142\b\b\u0002\u0010M\u001a\u00020L2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010F\u001a\u0004\u0018\u00010E2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00140+2\u0006\u0010'\u001a\u00020&2\b\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010I\u001a\u00020\b2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\b0NH\u0001¢\u0006\u0004\bP\u0010Q¨\u0006S²\u0006\u000e\u0010R\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/nt4;", "universalProfileClientInfo", "Lmd0/qu4;", "universalProfileContext", "Lmd0/s7;", "affiliatesClientContextInput", "", "isAffiliateUser", "Lmd0/iu4;", "universalProfileCompletenessContext", "Lqw1/a;", "profileCompletenessCardDismissManager", "Lyv1/c;", "actionHandler", "", "Ltm/o5;", "debugCards", "Lkotlin/Function0;", "", "CopyRight", "Lzv1/m0;", "refresh", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "onSuccess", "o", "(Lmd0/u40;Lmd0/nt4;Lmd0/qu4;Lmd0/s7;ZLmd0/iu4;Lqw1/a;Lyv1/c;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lzv1/m0;Lwz2/a;Luz2/f;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Ln0/d3;", "Luz2/d;", "Lyv1/d;", "state", "Lwb/k0$d;", "accountSummaryState", "copyRight", "Ltz2/v;", "tracking", "Law3/i;", "", "toastMessages", "Lkotlin/Function1;", "Lyv1/e;", "eventCallback", "showSignOutDialog", "shouldShowLoading", "isAuthenticated", "retry", "p", "(Ln0/d3;Ln0/d3;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ltz2/v;Law3/i;Lkotlin/jvm/functions/Function1;ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "showToast", "G", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "q", "(Ln0/d3;Ln0/d3;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ltz2/v;Lkotlin/jvm/functions/Function1;ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Ltm/a5;", "dashboard", "CopyWrite", "Lwb/o$d;", AdRevenueScheme.PLACEMENT, "Lwb/k0$e;", "loyaltyAccountSummary", "Lkc/i1;", "affiliateAccount", "Lre/wd0;", "travelerProfile", "Lqw1/t;", "profileCompleteness", "isAccountSummaryLoading", "r", "(Ltm/a5;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ltz2/v;Lwb/o$d;Lwb/k0$e;Lkc/i1;Lre/wd0;ZLqw1/t;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "isShowCoachMark", "I", "(Landroidx/compose/ui/Modifier;Lwb/k0$e;Lre/wd0;Lkotlin/jvm/functions/Function1;Ltz2/v;Lkc/i1;ZZLn0/i1;Landroidx/compose/runtime/a;II)V", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yv1.t */
/* loaded from: classes18.dex */
public final class C86190t {

    /* compiled from: Account.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountKt$Account$1$1", m123675f = "Account.kt", m123676l = {693}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: yv1.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355628d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q f355629e;

        /* renamed from: f */
        public final /* synthetic */ C86194x f355630f;

        /* renamed from: g */
        public final /* synthetic */ LoyaltyAccountSummaryQuery f355631g;

        /* renamed from: h */
        public final /* synthetic */ UniversalProfileDashboardQuery f355632h;

        /* renamed from: i */
        public final /* synthetic */ CreditCardAccountPlacementQuery f355633i;

        /* renamed from: j */
        public final /* synthetic */ AffiliatesAccountDashboardNavigatorQuery f355634j;

        /* renamed from: k */
        public final /* synthetic */ DashBoardAccountQuery f355635k;

        /* renamed from: l */
        public final /* synthetic */ UniversalProfileCompletenessQuery f355636l;

        /* renamed from: m */
        public final /* synthetic */ UniversalProfileQuery f355637m;

        /* renamed from: n */
        public final /* synthetic */ EnumC81214a f355638n;

        /* renamed from: o */
        public final /* synthetic */ EnumC76865f f355639o;

        /* renamed from: p */
        public final /* synthetic */ boolean f355640p;

        /* compiled from: WithLifecycleState.kt */
        @Metadata(m122959d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"R", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: yv1.t$a$a, reason: collision with other inner class name */
        public static final class C90344a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C86194x f355641d;

            /* renamed from: e */
            public final /* synthetic */ LoyaltyAccountSummaryQuery f355642e;

            /* renamed from: f */
            public final /* synthetic */ UniversalProfileDashboardQuery f355643f;

            /* renamed from: g */
            public final /* synthetic */ CreditCardAccountPlacementQuery f355644g;

            /* renamed from: h */
            public final /* synthetic */ AffiliatesAccountDashboardNavigatorQuery f355645h;

            /* renamed from: i */
            public final /* synthetic */ DashBoardAccountQuery f355646i;

            /* renamed from: j */
            public final /* synthetic */ UniversalProfileCompletenessQuery f355647j;

            /* renamed from: k */
            public final /* synthetic */ UniversalProfileQuery f355648k;

            /* renamed from: l */
            public final /* synthetic */ EnumC81214a f355649l;

            /* renamed from: m */
            public final /* synthetic */ EnumC76865f f355650m;

            /* renamed from: n */
            public final /* synthetic */ boolean f355651n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90344a(C86194x c86194x, LoyaltyAccountSummaryQuery loyaltyAccountSummaryQuery, UniversalProfileDashboardQuery universalProfileDashboardQuery, CreditCardAccountPlacementQuery creditCardAccountPlacementQuery, AffiliatesAccountDashboardNavigatorQuery affiliatesAccountDashboardNavigatorQuery, DashBoardAccountQuery dashBoardAccountQuery, UniversalProfileCompletenessQuery universalProfileCompletenessQuery, UniversalProfileQuery c79078j1, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14) {
                super(0);
                this.f355641d = c86194x;
                this.f355642e = loyaltyAccountSummaryQuery;
                this.f355643f = universalProfileDashboardQuery;
                this.f355644g = creditCardAccountPlacementQuery;
                this.f355645h = affiliatesAccountDashboardNavigatorQuery;
                this.f355646i = dashBoardAccountQuery;
                this.f355647j = universalProfileCompletenessQuery;
                this.f355648k = c79078j1;
                this.f355649l = enumC81214a;
                this.f355650m = enumC76865f;
                this.f355651n = z14;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                this.f355641d.m270615y3(this.f355642e, this.f355643f, this.f355644g, this.f355645h, this.f355646i, this.f355647j, this.f355648k, this.f355649l, this.f355650m, true, this.f355651n);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4126q abstractC4126q, C86194x c86194x, LoyaltyAccountSummaryQuery loyaltyAccountSummaryQuery, UniversalProfileDashboardQuery universalProfileDashboardQuery, CreditCardAccountPlacementQuery creditCardAccountPlacementQuery, AffiliatesAccountDashboardNavigatorQuery affiliatesAccountDashboardNavigatorQuery, DashBoardAccountQuery dashBoardAccountQuery, UniversalProfileCompletenessQuery universalProfileCompletenessQuery, UniversalProfileQuery c79078j1, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f355629e = abstractC4126q;
            this.f355630f = c86194x;
            this.f355631g = loyaltyAccountSummaryQuery;
            this.f355632h = universalProfileDashboardQuery;
            this.f355633i = creditCardAccountPlacementQuery;
            this.f355634j = affiliatesAccountDashboardNavigatorQuery;
            this.f355635k = dashBoardAccountQuery;
            this.f355636l = universalProfileCompletenessQuery;
            this.f355637m = c79078j1;
            this.f355638n = enumC81214a;
            this.f355639o = enumC76865f;
            this.f355640p = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f355629e, this.f355630f, this.f355631g, this.f355632h, this.f355633i, this.f355634j, this.f355635k, this.f355636l, this.f355637m, this.f355638n, this.f355639o, this.f355640p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbstractC84089k2 abstractC84089k2;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f355628d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q abstractC4126q = this.f355629e;
                C86194x c86194x = this.f355630f;
                LoyaltyAccountSummaryQuery loyaltyAccountSummaryQuery = this.f355631g;
                UniversalProfileDashboardQuery universalProfileDashboardQuery = this.f355632h;
                CreditCardAccountPlacementQuery creditCardAccountPlacementQuery = this.f355633i;
                AffiliatesAccountDashboardNavigatorQuery affiliatesAccountDashboardNavigatorQuery = this.f355634j;
                DashBoardAccountQuery dashBoardAccountQuery = this.f355635k;
                UniversalProfileCompletenessQuery universalProfileCompletenessQuery = this.f355636l;
                UniversalProfileQuery c79078j1 = this.f355637m;
                EnumC81214a enumC81214a = this.f355638n;
                EnumC76865f enumC76865f = this.f355639o;
                boolean z14 = this.f355640p;
                AbstractC4126q.b bVar = AbstractC4126q.b.RESUMED;
                AbstractC84089k2 abstractC84089k2Mo270681K0 = C84060e1.m264496c().mo270681K0();
                boolean zMo61167w0 = abstractC84089k2Mo270681K0.mo61167w0(getContext());
                if (zMo61167w0) {
                    abstractC84089k2 = abstractC84089k2Mo270681K0;
                } else {
                    abstractC84089k2 = abstractC84089k2Mo270681K0;
                    if (abstractC4126q.getState() == AbstractC4126q.b.DESTROYED) {
                        throw new LifecycleDestroyedException();
                    }
                    if (abstractC4126q.getState().compareTo(bVar) >= 0) {
                        c86194x.m270615y3(loyaltyAccountSummaryQuery, universalProfileDashboardQuery, creditCardAccountPlacementQuery, affiliatesAccountDashboardNavigatorQuery, dashBoardAccountQuery, universalProfileCompletenessQuery, c79078j1, enumC81214a, enumC76865f, true, z14);
                        Unit unit = Unit.f159932a;
                    }
                }
                C90344a c90344a = new C90344a(c86194x, loyaltyAccountSummaryQuery, universalProfileDashboardQuery, creditCardAccountPlacementQuery, affiliatesAccountDashboardNavigatorQuery, dashBoardAccountQuery, universalProfileCompletenessQuery, c79078j1, enumC81214a, enumC76865f, z14);
                this.f355628d = 1;
                if (C4111l1.m18716a(abstractC4126q, bVar, zMo61167w0, abstractC84089k2, c90344a, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyAccountSummaryQuery.LoyaltyAccountSummary f355652d;

        /* renamed from: e */
        public final /* synthetic */ TravelerProfileSummaryResponse f355653e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC86175e, Unit> f355654f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f355655g;

        /* renamed from: h */
        public final /* synthetic */ AffiliatesAccountDashboardNavigatorSuccessResponse f355656h;

        /* renamed from: i */
        public final /* synthetic */ boolean f355657i;

        /* renamed from: j */
        public final /* synthetic */ boolean f355658j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f355659k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, TravelerProfileSummaryResponse travelerProfileSummaryResponse, Function1<? super AbstractC86175e, Unit> function1, InterfaceC74590v interfaceC74590v, AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse, boolean z14, boolean z15, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f355652d = loyaltyAccountSummary;
            this.f355653e = travelerProfileSummaryResponse;
            this.f355654f = function1;
            this.f355655g = interfaceC74590v;
            this.f355656h = affiliatesAccountDashboardNavigatorSuccessResponse;
            this.f355657i = z14;
            this.f355658j = z15;
            this.f355659k = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m270582a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(item) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1836056187, i15, -1, "com.eg.shareduicomponents.customerprofile.account.Account.<anonymous>.<anonymous>.<anonymous> (Account.kt:529)");
            }
            C86190t.m270554I(InterfaceC2082c.m7748g(item, Modifier.INSTANCE, null, 1, null), this.f355652d, this.f355653e, this.f355654f, this.f355655g, this.f355656h, this.f355657i, this.f355658j, this.f355659k, interfaceC3048a, (LoyaltyAccountSummaryQuery.LoyaltyAccountSummary.f325063g << 3) | (TravelerProfileSummaryResponse.f260821i << 6) | (AffiliatesAccountDashboardNavigatorSuccessResponse.f152978g << 15), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m270582a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileDashboard f355660d;

        /* renamed from: e */
        public final /* synthetic */ List<UniversalProfileDashboardMessagingCard> f355661e;

        /* renamed from: f */
        public final /* synthetic */ boolean f355662f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC86175e, Unit> f355663g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(UniversalProfileDashboard universalProfileDashboard, List<UniversalProfileDashboardMessagingCard> list, boolean z14, Function1<? super AbstractC86175e, Unit> function1) {
            this.f355660d = universalProfileDashboard;
            this.f355661e = list;
            this.f355662f = z14;
            this.f355663g = function1;
        }

        /* renamed from: a */
        public final void m270583a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(716130149, i14, -1, "com.eg.shareduicomponents.customerprofile.account.Account.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Account.kt:551)");
            }
            C30890t.m91993l(this.f355660d, this.f355661e, C1998d1.m7348k(C3519q2.m15206a(InterfaceC2082c.m7748g(item, Modifier.INSTANCE, null, 1, null), "DASHBOARD"), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), this.f355662f, this.f355663g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m270583a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yv1.t$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f355664d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f355664d = function2;
        }

        /* renamed from: a */
        public final void m270584a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1991963978, i14, -1, "com.eg.shareduicomponents.customerprofile.account.Account.<anonymous>.<anonymous>.<anonymous> (Account.kt:564)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7748g = InterfaceC2082c.m7748g(item, C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 5, null), null, 1, null);
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f355664d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7748g);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m270584a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountKt$Account$5$1", m123675f = "Account.kt", m123676l = {338}, m123677m = "invokeSuspend")
    /* renamed from: yv1.t$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355665d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q f355666e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i<String> f355667f;

        /* renamed from: g */
        public final /* synthetic */ C2831w2 f355668g;

        /* compiled from: Account.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountKt$Account$5$1$1", m123675f = "Account.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: yv1.t$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f355669d;

            /* renamed from: e */
            public /* synthetic */ Object f355670e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC5604i<String> f355671f;

            /* renamed from: g */
            public final /* synthetic */ C2831w2 f355672g;

            /* compiled from: Account.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountKt$Account$5$1$1$1", m123675f = "Account.kt", m123676l = {340}, m123677m = "invokeSuspend")
            /* renamed from: yv1.t$e$a$a, reason: collision with other inner class name */
            public static final class C90345a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f355673d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC5604i<String> f355674e;

                /* renamed from: f */
                public final /* synthetic */ C2831w2 f355675f;

                /* compiled from: Account.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", GrowthMobileProviderImpl.MESSAGE, ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountKt$Account$5$1$1$1$1", m123675f = "Account.kt", m123676l = {341}, m123677m = "invokeSuspend")
                /* renamed from: yv1.t$e$a$a$a, reason: collision with other inner class name */
                public static final class C90346a extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f355676d;

                    /* renamed from: e */
                    public /* synthetic */ Object f355677e;

                    /* renamed from: f */
                    public final /* synthetic */ C2831w2 f355678f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C90346a(C2831w2 c2831w2, Continuation<? super C90346a> continuation) {
                        super(2, continuation);
                        this.f355678f = c2831w2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C90346a c90346a = new C90346a(this.f355678f, continuation);
                        c90346a.f355677e = obj;
                        return c90346a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f355676d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            String str = (String) this.f355677e;
                            C2749h3 snackbarHostState = this.f355678f.getSnackbarHostState();
                            this.f355676d = 1;
                            if (C2749h3.m10859e(snackbarHostState, str, null, null, this, 6, null) == objM68194g) {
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

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(String str, Continuation<? super Unit> continuation) {
                        return ((C90346a) create(str, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90345a(InterfaceC5604i<String> interfaceC5604i, C2831w2 c2831w2, Continuation<? super C90345a> continuation) {
                    super(2, continuation);
                    this.f355674e = interfaceC5604i;
                    this.f355675f = c2831w2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90345a(this.f355674e, this.f355675f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f355673d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5604i<String> interfaceC5604i = this.f355674e;
                        C90346a c90346a = new C90346a(this.f355675f, null);
                        this.f355673d = 1;
                        if (C5608k.m25696k(interfaceC5604i, c90346a, this) == objM68194g) {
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

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C90345a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC5604i<String> interfaceC5604i, C2831w2 c2831w2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f355671f = interfaceC5604i;
                this.f355672g = c2831w2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f355671f, this.f355672g, continuation);
                aVar.f355670e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f355669d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C84086k.m264625d((InterfaceC84103o0) this.f355670e, null, null, new C90345a(this.f355671f, this.f355672g, null), 3, null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC4126q abstractC4126q, InterfaceC5604i<String> interfaceC5604i, C2831w2 c2831w2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f355666e = abstractC4126q;
            this.f355667f = interfaceC5604i;
            this.f355668g = c2831w2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f355666e, this.f355667f, this.f355668g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f355665d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q abstractC4126q = this.f355666e;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                a aVar = new a(this.f355667f, this.f355668g, null);
                this.f355665d = 1;
                if (C4124p0.m18741a(abstractC4126q, bVar, aVar, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yv1.t$f */
    public static final class f implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AccountData>> f355679d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<LoyaltyAccountSummaryQuery.Data>> f355680e;

        /* renamed from: f */
        public final /* synthetic */ List<UniversalProfileDashboardMessagingCard> f355681f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f355682g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f355683h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC86175e, Unit> f355684i;

        /* renamed from: j */
        public final /* synthetic */ boolean f355685j;

        /* renamed from: k */
        public final /* synthetic */ boolean f355686k;

        /* renamed from: l */
        public final /* synthetic */ boolean f355687l;

        /* renamed from: m */
        public final /* synthetic */ boolean f355688m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f355689n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f355690o;

        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC53426d3<? extends AbstractC76863d<AccountData>> interfaceC53426d3, InterfaceC53426d3<? extends AbstractC76863d<LoyaltyAccountSummaryQuery.Data>> interfaceC53426d32, List<UniversalProfileDashboardMessagingCard> list, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC86175e, Unit> function1, boolean z14, boolean z15, boolean z16, boolean z17, Function0<Unit> function0, Function0<Unit> function02) {
            this.f355679d = interfaceC53426d3;
            this.f355680e = interfaceC53426d32;
            this.f355681f = list;
            this.f355682g = function2;
            this.f355683h = interfaceC74590v;
            this.f355684i = function1;
            this.f355685j = z14;
            this.f355686k = z15;
            this.f355687l = z16;
            this.f355688m = z17;
            this.f355689n = function0;
            this.f355690o = function02;
        }

        /* renamed from: a */
        public final void m270585a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2069156201, i15, -1, "com.eg.shareduicomponents.customerprofile.account.Account.<anonymous> (Account.kt:355)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, it);
            InterfaceC53426d3<AbstractC76863d<AccountData>> interfaceC53426d3 = this.f355679d;
            InterfaceC53426d3<AbstractC76863d<LoyaltyAccountSummaryQuery.Data>> interfaceC53426d32 = this.f355680e;
            List<UniversalProfileDashboardMessagingCard> list = this.f355681f;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f355682g;
            InterfaceC74590v interfaceC74590v = this.f355683h;
            Function1<AbstractC86175e, Unit> function1 = this.f355684i;
            boolean z14 = this.f355685j;
            boolean z15 = this.f355686k;
            boolean z16 = this.f355687l;
            boolean z17 = this.f355688m;
            Function0<Unit> function0 = this.f355689n;
            Function0<Unit> function02 = this.f355690o;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C86190t.m270572q(interfaceC53426d3, interfaceC53426d32, list, function2, interfaceC74590v, function1, z14, z15, z16, z17, function0, function02, interfaceC3048a, 0, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m270585a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", GrowthMobileProviderImpl.MESSAGE, ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountKt$Account$7$1", m123675f = "Account.kt", m123676l = {376}, m123677m = "invokeSuspend")
    /* renamed from: yv1.t$g */
    public static final class g extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355691d;

        /* renamed from: e */
        public /* synthetic */ Object f355692e;

        /* renamed from: f */
        public final /* synthetic */ C2831w2 f355693f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2831w2 c2831w2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f355693f = c2831w2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f355693f, continuation);
            gVar.f355692e = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f355691d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String str = (String) this.f355692e;
                C2749h3 snackbarHostState = this.f355693f.getSnackbarHostState();
                this.f355691d = 1;
                if (C2749h3.m10859e(snackbarHostState, str, null, null, this, 6, null) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((g) create(str, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountKt$AccountSignalSubscribers$1$1", m123675f = "Account.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv1.t$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355694d;

        /* renamed from: e */
        public /* synthetic */ Object f355695e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f355696f;

        /* renamed from: g */
        public final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> f355697g;

        /* compiled from: Account.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountKt$AccountSignalSubscribers$1$1$1$1", m123675f = "Account.kt", m123676l = {396}, m123677m = "invokeSuspend")
        /* renamed from: yv1.t$h$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f355698d;

            /* renamed from: e */
            public final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> f355699e;

            /* renamed from: f */
            public final /* synthetic */ C88683o0 f355700f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, C88683o0 c88683o0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f355699e = function2;
                this.f355700f = c88683o0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f355699e, this.f355700f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f355698d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Function2<String, Continuation<? super Unit>, Object> function2 = this.f355699e;
                    String toast = this.f355700f.getTopic().getToast();
                    this.f355698d = 1;
                    if (function2.invoke(toast, this) == objM68194g) {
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

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(InterfaceC77835d interfaceC77835d, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f355696f = interfaceC77835d;
            this.f355697g = function2;
        }

        /* renamed from: n */
        public static final Unit m270587n(InterfaceC84103o0 interfaceC84103o0, Function2 function2, C88683o0 c88683o0) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(function2, c88683o0, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f355696f, this.f355697g, continuation);
            hVar.f355695e = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355694d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f355695e;
            InterfaceC77835d interfaceC77835d = this.f355696f;
            KClass kClassM123839c = Reflection.m123839c(C88683o0.class);
            final Function2<String, Continuation<? super Unit>, Object> function2 = this.f355697g;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: yv1.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C86190t.h.m270587n(interfaceC84103o0, function2, (C88683o0) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.account.AccountKt$AccountSignalSubscribers$2$1", m123675f = "Account.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yv1.t$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355701d;

        /* renamed from: e */
        public /* synthetic */ Object f355702e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f355703f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f355704g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC77835d interfaceC77835d, Function0<Unit> function0, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f355703f = interfaceC77835d;
            this.f355704g = function0;
        }

        /* renamed from: n */
        public static final Unit m270589n(Function0 function0, C88680n0 c88680n0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f355703f, this.f355704g, continuation);
            iVar.f355702e = obj;
            return iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355701d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f355702e;
            InterfaceC77835d interfaceC77835d = this.f355703f;
            KClass kClassM123839c = Reflection.m123839c(C88680n0.class);
            final Function0<Unit> function0 = this.f355704g;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: yv1.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C86190t.i.m270589n(function0, (C88680n0) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$j */
    public static final class j implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final j f355705d = new j();

        /* renamed from: a */
        public final void m270590a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m270590a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$k */
    public static final class k implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC86175e, Unit> f355706d;

        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super AbstractC86175e, Unit> function1) {
            this.f355706d = function1;
        }

        /* renamed from: a */
        public final void m270591a(String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            this.f355706d.invoke(new AbstractC86175e.Action(new AbstractC86171a.Redirect(link), null, 2, null));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m270591a(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$l */
    public static final class l implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC86175e, Unit> f355707d;

        /* JADX WARN: Multi-variable type inference failed */
        public l(Function1<? super AbstractC86175e, Unit> function1) {
            this.f355707d = function1;
        }

        /* renamed from: a */
        public final void m270592a() {
            this.f355707d.invoke(new AbstractC86175e.Action(new AbstractC86171a.Redirect(AccountActionHandlerImpl.updateAvatarAction), null, 2, null));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m270592a();
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$m */
    public static final class m implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f355708d;

        public m(C3662g c3662g) {
            this.f355708d = c3662g;
        }

        /* renamed from: a */
        public final void m270593a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f355708d.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m270593a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$n */
    public static final class n implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC86175e, Unit> f355709d;

        /* JADX WARN: Multi-variable type inference failed */
        public n(Function1<? super AbstractC86175e, Unit> function1) {
            this.f355709d = function1;
        }

        /* renamed from: a */
        public final void m270594a() {
            this.f355709d.invoke(new AbstractC86175e.Action(new AbstractC86171a.Redirect(AccountActionHandlerImpl.connections), null, 2, null));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m270594a();
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$o */
    public static final class o implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f355710d;

        public o(C3662g c3662g) {
            this.f355710d = c3662g;
        }

        /* renamed from: a */
        public final void m270595a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f355710d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m270595a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$p */
    public static final class p implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesAccountDashboardNavigatorSuccessResponse f355711d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC86175e, Unit> f355712e;

        /* JADX WARN: Multi-variable type inference failed */
        public p(AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse, Function1<? super AbstractC86175e, Unit> function1) {
            this.f355711d = affiliatesAccountDashboardNavigatorSuccessResponse;
            this.f355712e = function1;
        }

        /* renamed from: a */
        public final void m270596a() {
            String destination;
            AffiliatesNavigateAction affiliatesNavigateAction = this.f355711d.getAffiliatesAccountNavigation().getAffiliatesMessagingCard().getAction().getAffiliatesNavigateAction();
            if (affiliatesNavigateAction == null || (destination = affiliatesNavigateAction.getDestination()) == null) {
                return;
            }
            this.f355712e.invoke(new AbstractC86175e.Action(new AbstractC86171a.Redirect(destination), null, 2, null));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m270596a();
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$q */
    public static final class q implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC74583o f355713d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f355714e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f355715f;

        public q(AbstractC74583o abstractC74583o, C3662g c3662g, C3662g c3662g2) {
            this.f355713d = abstractC74583o;
            this.f355714e = c3662g;
            this.f355715f = c3662g2;
        }

        /* renamed from: a */
        public final void m270597a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), (C86029d.m270174a(this.f355713d) ? this.f355714e : this.f355715f).getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m270597a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$r */
    public static final class r implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f355716d;

        public r(C3662g c3662g) {
            this.f355716d = c3662g;
        }

        /* renamed from: a */
        public final void m270598a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f355716d.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m270598a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: Account.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$s */
    public static final class s implements Function1<AffiliatesMessagingCard.Action, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f355717d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC86175e, Unit> f355718e;

        /* JADX WARN: Multi-variable type inference failed */
        public s(InterfaceC53449i1<Boolean> interfaceC53449i1, Function1<? super AbstractC86175e, Unit> function1) {
            this.f355717d = interfaceC53449i1;
            this.f355718e = function1;
        }

        /* renamed from: a */
        public final void m270599a(AffiliatesMessagingCard.Action card) {
            String destination;
            Intrinsics.checkNotNullParameter(card, "card");
            AffiliatesNavigateAction affiliatesNavigateAction = card.getAffiliatesNavigateAction();
            if (affiliatesNavigateAction == null || (destination = affiliatesNavigateAction.getDestination()) == null) {
                return;
            }
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f355717d;
            Function1<AbstractC86175e, Unit> function1 = this.f355718e;
            interfaceC53449i1.setValue(Boolean.FALSE);
            function1.invoke(new AbstractC86175e.Action(new AbstractC86171a.Redirect(destination), null, 2, null));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AffiliatesMessagingCard.Action action) {
            m270599a(action);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.t$t */
    public static final class t extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f355719d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(C3673l0 c3673l0) {
            super(1);
            this.f355719d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f355719d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yv1.t$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f355720d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f355721e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f355722f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC74583o f355723g;

        /* renamed from: h */
        public final /* synthetic */ boolean f355724h;

        /* renamed from: i */
        public final /* synthetic */ AffiliatesAccountDashboardNavigatorSuccessResponse f355725i;

        /* renamed from: j */
        public final /* synthetic */ LoyaltyAccountSummaryQuery.LoyaltyAccountSummary f355726j;

        /* renamed from: k */
        public final /* synthetic */ TravelerProfileSummaryResponse f355727k;

        /* renamed from: l */
        public final /* synthetic */ Function1 f355728l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC74590v f355729m;

        /* renamed from: n */
        public final /* synthetic */ boolean f355730n;

        /* renamed from: o */
        public final /* synthetic */ EnumC34681q0 f355731o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1 f355732p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AbstractC74583o abstractC74583o, boolean z14, AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, TravelerProfileSummaryResponse travelerProfileSummaryResponse, Function1 function1, InterfaceC74590v interfaceC74590v, boolean z15, EnumC34681q0 enumC34681q0, InterfaceC53449i1 interfaceC53449i1) {
            super(2);
            this.f355721e = constraintLayoutScope;
            this.f355722f = function0;
            this.f355723g = abstractC74583o;
            this.f355724h = z14;
            this.f355725i = affiliatesAccountDashboardNavigatorSuccessResponse;
            this.f355726j = loyaltyAccountSummary;
            this.f355727k = travelerProfileSummaryResponse;
            this.f355728l = function1;
            this.f355729m = interfaceC74590v;
            this.f355730n = z15;
            this.f355731o = enumC34681q0;
            this.f355732p = interfaceC53449i1;
            this.f355720d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C3662g c3662g;
            int i15;
            int i16;
            AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f355721e.getHelpersHashCode();
            this.f355721e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f355721e;
            interfaceC3048a.mo12271u(412869645);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            C3662g c3662gM15587e = c3648aM15582q.m15587e();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1649248676);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = j.f355705d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary = this.f355726j;
            TravelerProfileSummaryResponse travelerProfileSummaryResponse = this.f355727k;
            interfaceC3048a.mo12271u(-1913318750);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f355728l);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new k(this.f355728l);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            InterfaceC74590v interfaceC74590v = this.f355729m;
            boolean z14 = this.f355730n;
            interfaceC3048a.mo12271u(-1913308854);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f355728l);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new l(this.f355728l);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C34680q.m103387f(loyaltyAccountSummary, travelerProfileSummaryResponse, function1, interfaceC74590v, null, z14, (Function0) objMo12199O3, this.f355731o, null, interfaceC3048a, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary.f325063g | 100663296 | (TravelerProfileSummaryResponse.f260821i << 3), 16);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12271u(-1649227029);
            if (C86029d.m270174a(this.f355723g)) {
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion, "publicProfileTestTag"), 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048a2.mo12271u(-1649219145);
                boolean zMo12268t3 = interfaceC3048a2.mo12268t(c3662gM15583a);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12268t3 || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new m(c3662gM15583a);
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                c3662g = c3662gM15584b;
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM7352o, c3662g, (Function1) objMo12199O4);
                i15 = 0;
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM15580o2);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                i16 = 3;
                LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048a2, 0, 3);
                interfaceC3048a2.mo12271u(-1913287288);
                boolean zMo12268t4 = interfaceC3048a2.mo12268t(this.f355728l);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (zMo12268t4 || objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new n(this.f355728l);
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                C83916h.m264155e(lazyListStateM7737c, false, (Function0) objMo12199O5, interfaceC3048a2, 48, 0);
                interfaceC3048a2.mo12244l();
            } else {
                c3662g = c3662gM15584b;
                i15 = 0;
                i16 = 3;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1649204133);
            if (this.f355724h && C36721b2.m109737c(this.f355723g) && (affiliatesAccountDashboardNavigatorSuccessResponse = this.f355725i) != null) {
                interfaceC3048a2.mo12271u(-1913273486);
                boolean zMo12268t5 = interfaceC3048a2.mo12268t(c3662gM15585c);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (zMo12268t5 || objMo12199O6 == companion2.m12453a()) {
                    objMo12199O6 = new o(c3662gM15585c);
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(constraintLayoutScope.m15580o(companion, c3662gM15586d, (Function1) objMo12199O6), "affiliateAccountDashboardNavigatorCoachMark");
                AffiliatesCoachMark affiliatesCoachMark = affiliatesAccountDashboardNavigatorSuccessResponse.getAffiliatesCoachMark().getAffiliatesCoachMark();
                boolean zBooleanValue = ((Boolean) this.f355732p.getValue()).booleanValue();
                interfaceC3048a2.mo12271u(-1913261959);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(affiliatesAccountDashboardNavigatorSuccessResponse) | interfaceC3048a2.mo12268t(this.f355728l);
                Object objMo12199O7 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O7 == companion2.m12453a()) {
                    objMo12199O7 = new p(affiliatesAccountDashboardNavigatorSuccessResponse, this.f355728l);
                    interfaceC3048a2.mo12187I(objMo12199O7);
                }
                interfaceC3048a2.mo12262r();
                C40572i0.m121822j(modifierM15206a, affiliatesCoachMark, zBooleanValue, (Function0) objMo12199O7, interfaceC3048a2, AffiliatesCoachMark.f153197h << i16);
                interfaceC3048a2 = interfaceC3048a2;
                Modifier modifierM7574i = C2043r1.m7574i(companion, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b));
                interfaceC3048a2.mo12271u(-1913246040);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(this.f355723g) | interfaceC3048a2.mo12268t(c3662g) | interfaceC3048a2.mo12268t(c3662gM15583a);
                Object objMo12199O8 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O8 == companion2.m12453a()) {
                    objMo12199O8 = new q(this.f355723g, c3662g, c3662gM15583a);
                    interfaceC3048a2.mo12187I(objMo12199O8);
                }
                interfaceC3048a2.mo12262r();
                C2049t1.m7612a(constraintLayoutScope.m15580o(modifierM7574i, c3662gM15587e, (Function1) objMo12199O8), interfaceC3048a2, i15);
                interfaceC3048a2.mo12271u(-1913232567);
                boolean zMo12268t6 = interfaceC3048a2.mo12268t(c3662gM15587e);
                Object objMo12199O9 = interfaceC3048a2.mo12199O();
                if (zMo12268t6 || objMo12199O9 == companion2.m12453a()) {
                    objMo12199O9 = new r(c3662gM15587e);
                    interfaceC3048a2.mo12187I(objMo12199O9);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a2 = C3519q2.m15206a(constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O9), "affiliateAccountDashboardNavigator");
                interfaceC3048a2.mo12271u(-1913226758);
                boolean zMo12268t7 = interfaceC3048a2.mo12268t(this.f355732p) | interfaceC3048a2.mo12268t(this.f355728l);
                Object objMo12199O10 = interfaceC3048a2.mo12199O();
                if (zMo12268t7 || objMo12199O10 == companion2.m12453a()) {
                    objMo12199O10 = new s(this.f355732p, this.f355728l);
                    interfaceC3048a2.mo12187I(objMo12199O10);
                }
                interfaceC3048a2.mo12262r();
                C40572i0.m121819g(affiliatesAccountDashboardNavigatorSuccessResponse, modifierM15206a2, (Function1) objMo12199O10, interfaceC3048a2, AffiliatesAccountDashboardNavigatorSuccessResponse.f152978g);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12262r();
            if (this.f355721e.getHelpersHashCode() != helpersHashCode) {
                this.f355722f.invoke();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m270546A(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m270581z(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m270547B(InterfaceC53449i1 interfaceC53449i1) {
        m270581z(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m270548C(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, List list, Function2 function2, InterfaceC74590v interfaceC74590v, Function1 function1, boolean z14, boolean z15, boolean z16, boolean z17, Function0 function0, Function0 function02, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m270572q(interfaceC53426d3, interfaceC53426d32, list, function2, interfaceC74590v, function1, z14, z15, z16, z17, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m270549D(LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, boolean z14, ProfileCompletenessState profileCompletenessState, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, Function1 function1, UniversalProfileDashboard universalProfileDashboard, TravelerProfileSummaryResponse travelerProfileSummaryResponse, InterfaceC74590v interfaceC74590v, AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse, boolean z15, InterfaceC53449i1 interfaceC53449i1, List list, boolean z16, Function2 function2, InterfaceC2252x LazyColumn) {
        Function1 function12;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (loyaltyAccountSummary != null || z14) {
            b bVar = new b(loyaltyAccountSummary, travelerProfileSummaryResponse, function1, interfaceC74590v, affiliatesAccountDashboardNavigatorSuccessResponse, z15, z14, interfaceC53449i1);
            function12 = function1;
            InterfaceC2252x.m8447f(LazyColumn, "LOYALTY_ACCOUNT_SUMMARY_ITEM", null, C76975c.m241306c(1836056187, true, bVar), 2, null);
        } else {
            function12 = function1;
        }
        if (profileCompletenessState != null) {
            C63271r.m196731p(LazyColumn, profileCompletenessState, creditCardAccountPlacement, function12);
        }
        if (universalProfileDashboard != null) {
            InterfaceC2252x.m8447f(LazyColumn, "DASHBOARD_ITEM", null, C76975c.m241306c(716130149, true, new c(universalProfileDashboard, list, z16, function12)), 2, null);
        }
        InterfaceC2252x.m8447f(LazyColumn, "COPY_WRITE_ITEM", null, C76975c.m241306c(-1991963978, true, new d(function2)), 2, null);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m270550E(UniversalProfileDashboard universalProfileDashboard, List list, Function2 function2, InterfaceC74590v interfaceC74590v, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse, TravelerProfileSummaryResponse travelerProfileSummaryResponse, boolean z14, ProfileCompletenessState profileCompletenessState, Function1 function1, boolean z15, boolean z16, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m270573r(universalProfileDashboard, list, function2, interfaceC74590v, creditCardAccountPlacement, loyaltyAccountSummary, affiliatesAccountDashboardNavigatorSuccessResponse, travelerProfileSummaryResponse, z14, profileCompletenessState, function1, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final AbstractC4086d1 m270551F(InterfaceC0087n interfaceC0087n, C0083j c0083j, InterfaceC63254a interfaceC63254a, InterfaceC74591w interfaceC74591w, InterfaceC86173c interfaceC86173c) {
        return new C63276w(interfaceC0087n, c0083j, interfaceC63254a, interfaceC74591w, interfaceC86173c);
    }

    /* renamed from: G */
    public static final void m270552G(@NotNull final Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> showToast, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(showToast, "showToast");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1512265830);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(showToast) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1512265830, i15, -1, "com.eg.shareduicomponents.customerprofile.account.AccountSignalSubscribers (Account.kt:386)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-581150894);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(showToast);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new h(interfaceC77835d, showToast, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-581141132);
            boolean zMo12203Q2 = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new i(interfaceC77835d, retry, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yv1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86190t.m270553H(showToast, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m270553H(Function2 function2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270552G(function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270554I(androidx.compose.p019ui.Modifier r30, final p699wb.LoyaltyAccountSummaryQuery.LoyaltyAccountSummary r31, final re.TravelerProfileSummaryResponse r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super yv1.AbstractC86175e, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r34, final p378kc.AffiliatesAccountDashboardNavigatorSuccessResponse r35, final boolean r36, boolean r37, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yv1.C86190t.m270554I(androidx.compose.ui.Modifier, wb.k0$e, re.wd0, kotlin.jvm.functions.Function1, tz2.v, kc.i1, boolean, boolean, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m270555J(Modifier modifier, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, TravelerProfileSummaryResponse travelerProfileSummaryResponse, Function1 function1, InterfaceC74590v interfaceC74590v, AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse, boolean z14, boolean z15, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270554I(modifier, loyaltyAccountSummary, travelerProfileSummaryResponse, function1, interfaceC74590v, affiliatesAccountDashboardNavigatorSuccessResponse, z14, z15, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:349:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0142  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270570o(@org.jetbrains.annotations.NotNull final md0.ContextInput r47, @org.jetbrains.annotations.NotNull final md0.UniversalProfileClientInfoInput r48, @org.jetbrains.annotations.NotNull final md0.UniversalProfileContextInput r49, md0.AffiliatesClientContextInput r50, boolean r51, @org.jetbrains.annotations.NotNull final md0.UniversalProfileCompletenessModuleContextInput r52, @org.jetbrains.annotations.NotNull final qw1.InterfaceC63254a r53, @org.jetbrains.annotations.NotNull final yv1.InterfaceC86173c r54, @org.jetbrains.annotations.NotNull final java.util.List<tm.UniversalProfileDashboardMessagingCard> r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC88677m0 r57, wz2.EnumC81214a r58, uz2.EnumC76865f r59, kotlin.jvm.functions.Function0<kotlin.Unit> r60, androidx.compose.runtime.InterfaceC3048a r61, final int r62, final int r63, final int r64) {
        /*
            Method dump skipped, instructions count: 2349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yv1.C86190t.m270570o(md0.u40, md0.nt4, md0.qu4, md0.s7, boolean, md0.iu4, qw1.a, yv1.c, java.util.List, kotlin.jvm.functions.Function2, zv1.m0, wz2.a, uz2.f, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013c  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270571p(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<yv1.AccountData>> r45, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.LoyaltyAccountSummaryQuery.Data>> r46, @org.jetbrains.annotations.NotNull final java.util.List<tm.UniversalProfileDashboardMessagingCard> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r49, @org.jetbrains.annotations.NotNull final aw3.InterfaceC5604i<java.lang.String> r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super yv1.AbstractC86175e, kotlin.Unit> r51, final boolean r52, boolean r53, final boolean r54, boolean r55, kotlin.jvm.functions.Function0<kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r57, androidx.compose.runtime.InterfaceC3048a r58, final int r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yv1.C86190t.m270571p(n0.d3, n0.d3, java.util.List, kotlin.jvm.functions.Function2, tz2.v, aw3.i, kotlin.jvm.functions.Function1, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012f  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270572q(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<yv1.AccountData>> r24, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.LoyaltyAccountSummaryQuery.Data>> r25, @org.jetbrains.annotations.NotNull final java.util.List<tm.UniversalProfileDashboardMessagingCard> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super yv1.AbstractC86175e, kotlin.Unit> r29, final boolean r30, boolean r31, final boolean r32, boolean r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 1052
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yv1.C86190t.m270572q(n0.d3, n0.d3, java.util.List, kotlin.jvm.functions.Function2, tz2.v, kotlin.jvm.functions.Function1, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270573r(final tm.UniversalProfileDashboard r33, final java.util.List<tm.UniversalProfileDashboardMessagingCard> r34, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, final tz2.InterfaceC74590v r36, final p699wb.CreditCardAccountPlacementQuery.CreditCardAccountPlacement r37, final p699wb.LoyaltyAccountSummaryQuery.LoyaltyAccountSummary r38, final p378kc.AffiliatesAccountDashboardNavigatorSuccessResponse r39, final re.TravelerProfileSummaryResponse r40, final boolean r41, final qw1.ProfileCompletenessState r42, final kotlin.jvm.functions.Function1<? super yv1.AbstractC86175e, kotlin.Unit> r43, final boolean r44, boolean r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yv1.C86190t.m270573r(tm.a5, java.util.List, kotlin.jvm.functions.Function2, tz2.v, wb.o$d, wb.k0$e, kc.i1, re.wd0, boolean, qw1.t, kotlin.jvm.functions.Function1, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: s */
    public static final String m270574s() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: t */
    public static final AbstractC4086d1 m270575t(InterfaceC0087n interfaceC0087n, InterfaceC0087n interfaceC0087n2, InterfaceC0087n interfaceC0087n3, InterfaceC0087n interfaceC0087n4, InterfaceC0087n interfaceC0087n5, C63276w c63276w, InterfaceC0087n interfaceC0087n6, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, InterfaceC86173c interfaceC86173c, AbstractC74583o abstractC74583o) {
        return new C86194x(interfaceC0087n, interfaceC0087n2, interfaceC0087n3, interfaceC0087n4, interfaceC0087n5, c63276w, interfaceC0087n6, interfaceC74590v, interfaceC74589u, C84060e1.m264495b(), interfaceC86173c, abstractC74583o);
    }

    /* renamed from: u */
    public static final Unit m270576u(C86194x c86194x, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, ContextInput contextInput, AbstractC86175e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        c86194x.m270611B3(event, universalProfileContextInput, universalProfileClientInfoInput, contextInput);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m270577v(C86194x c86194x, LoyaltyAccountSummaryQuery loyaltyAccountSummaryQuery, UniversalProfileDashboardQuery universalProfileDashboardQuery, CreditCardAccountPlacementQuery creditCardAccountPlacementQuery, AffiliatesAccountDashboardNavigatorQuery affiliatesAccountDashboardNavigatorQuery, DashBoardAccountQuery dashBoardAccountQuery, UniversalProfileCompletenessQuery universalProfileCompletenessQuery, UniversalProfileQuery c79078j1, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14) {
        c86194x.m270615y3(loyaltyAccountSummaryQuery, universalProfileDashboardQuery, creditCardAccountPlacementQuery, affiliatesAccountDashboardNavigatorQuery, dashBoardAccountQuery, universalProfileCompletenessQuery, c79078j1, enumC81214a, enumC76865f, true, z14);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m270578w(ContextInput contextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, UniversalProfileContextInput universalProfileContextInput, AffiliatesClientContextInput affiliatesClientContextInput, boolean z14, UniversalProfileCompletenessModuleContextInput universalProfileCompletenessModuleContextInput, InterfaceC63254a interfaceC63254a, InterfaceC86173c interfaceC86173c, List list, Function2 function2, InterfaceC88677m0 interfaceC88677m0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Function0 function0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m270570o(contextInput, universalProfileClientInfoInput, universalProfileContextInput, affiliatesClientContextInput, z14, universalProfileCompletenessModuleContextInput, interfaceC63254a, interfaceC86173c, list, function2, interfaceC88677m0, enumC81214a, enumC76865f, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m270579x(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, List list, Function2 function2, InterfaceC74590v interfaceC74590v, InterfaceC5604i interfaceC5604i, Function1 function1, boolean z14, boolean z15, boolean z16, boolean z17, Function0 function0, Function0 function02, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m270571p(interfaceC53426d3, interfaceC53426d32, list, function2, interfaceC74590v, interfaceC5604i, function1, z14, z15, z16, z17, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final boolean m270580y(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: z */
    public static final void m270581z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
