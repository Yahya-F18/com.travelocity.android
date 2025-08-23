package hj1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.activities.C9026R;
import du3.C23268a;
import fj1.ActivityListTile;
import fj1.ActivitySearchSummary;
import fj1.LXSearchResultDataHelper;
import gj1.AbstractC30192a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p401l7.AbstractC43192u;
import p401l7.CombinedLoadStates;
import p427m7.C46343a;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p658v0.C76975c;
import pq1.C60875j;
import s72.C68042r;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sk.ActivityNewSearchResultsQuery;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: ActivitySRPContent.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aI\u0010\u0012\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0014\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aY\u0010\u0018\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000f2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001aY\u0010\u001a\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\u001a\u000f\u0010\"\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u001d\u0010%\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0003¢\u0006\u0004\b%\u0010&\u001a-\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000fH\u0003¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0003¢\u0006\u0004\b,\u0010-\u001a\u000f\u0010.\u001a\u00020\u0006H\u0003¢\u0006\u0004\b.\u0010#\u001a\u0017\u0010/\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0003¢\u0006\u0004\b/\u0010-¨\u00060"}, m122960d2 = {"Lfj1/i;", "lxSearchResultDataHelper", "Lhj1/p0;", "lxSearchResultViewModel", "Lmd0/u40;", "context", "", "o", "(Lfj1/i;Lhj1/p0;Lmd0/u40;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Lfj1/g;", "searchSummary", "Luz2/d;", "Lsw/a$b;", "oneKeyState", "Lkotlin/Function1;", "Lgj1/a;", "interaction", "H", "(Ln0/d3;Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lm7/a;", "Lfj1/d;", "activityPagingData", "interactions", "F", "(Lm7/a;Lkotlin/jvm/functions/Function1;Ln0/d3;Ln0/d3;Landroidx/compose/runtime/a;II)V", "s", "(Lm7/a;Ln0/d3;Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "lastVisibleItem", "Ltz2/v;", "tracking", "P", "(ILtz2/v;)V", "x", "(Landroidx/compose/runtime/a;I)V", "activityGroup", "q", "(Lm7/a;Landroidx/compose/runtime/a;I)V", "tile", "K", "(Lfj1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "B", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "z", "D", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hj1.s */
/* loaded from: classes18.dex */
public final class C32228s {

    /* compiled from: ActivitySRPContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.ActivitySRPContentKt$ActivitySRPContent$1$1", m123675f = "ActivitySRPContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hj1.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f121165d;

        /* renamed from: e */
        public final /* synthetic */ LXSearchResultDataHelper f121166e;

        /* renamed from: f */
        public final /* synthetic */ C32224p0 f121167f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f121168g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LXSearchResultDataHelper lXSearchResultDataHelper, C32224p0 c32224p0, ContextInput contextInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f121166e = lXSearchResultDataHelper;
            this.f121167f = c32224p0;
            this.f121168g = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f121166e, this.f121167f, this.f121168g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f121165d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LXSearchResultDataHelper lXSearchResultDataHelper = this.f121166e;
            this.f121167f.m95432s3(this.f121168g, lXSearchResultDataHelper.getDateRange(), lXSearchResultDataHelper.getFilters(), lXSearchResultDataHelper.getPagination(), lXSearchResultDataHelper.getDestination(), lXSearchResultDataHelper.getSort(), lXSearchResultDataHelper.m81299h(), lXSearchResultDataHelper.m81292a(), lXSearchResultDataHelper.m81300i());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivitySRPContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.ActivitySRPContentKt$LazyListContainer$1$1", m123675f = "ActivitySRPContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hj1.s$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f121169d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Integer> f121170e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f121171f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53426d3<Integer> interfaceC53426d3, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f121170e = interfaceC53426d3;
            this.f121171f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f121170e, this.f121171f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f121169d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C32228s.m95449P(this.f121170e.getValue().intValue(), this.f121171f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivitySRPContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hj1.s$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<ActivitySearchSummary> f121172d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> f121173e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC30192a, Unit> f121174f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<ActivitySearchSummary> interfaceC53426d3, InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d32, Function1<? super AbstractC30192a, Unit> function1) {
            this.f121172d = interfaceC53426d3;
            this.f121173e = interfaceC53426d32;
            this.f121174f = function1;
        }

        /* renamed from: a */
        public final void m95476a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(555167460, i14, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.LazyListContainer.<anonymous>.<anonymous>.<anonymous> (ActivitySRPContent.kt:164)");
            }
            C32228s.m95441H(this.f121172d, this.f121173e, this.f121174f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m95476a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivitySRPContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hj1.s$d */
    public static final class d implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C46343a<ActivityListTile> f121175d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC30192a, Unit> f121176e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(C46343a<ActivityListTile> c46343a, Function1<? super AbstractC30192a, Unit> function1) {
            this.f121175d = c46343a;
            this.f121176e = function1;
        }

        /* renamed from: a */
        public final void m95477a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-969239114, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.LazyListContainer.<anonymous>.<anonymous>.<anonymous> (ActivitySRPContent.kt:177)");
            }
            C32228s.m95444K(this.f121175d.m145985f(i14), this.f121176e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m95477a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m95434A(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95475z(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m95435B(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1198430144);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1198430144, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.SearchDataLoading (ActivitySRPContent.kt:249)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7561E, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48144E5(interfaceC3048aMo12172C, i16)), companion2.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C60875j.m190233i(null, null, 0.0f, 0.0f, 0.0f, null, false, "srpDataLoading", interfaceC3048aMo12172C, 12582912, 127);
            C60875j.m190242r(null, null, null, null, "srpDataLoading", 0.0f, null, interfaceC3048aMo12172C, 24576, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7573h2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            m95475z(interfaceC3048a2, 0);
            m95475z(interfaceC3048a2, 0);
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32228s.m95436C(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m95436C(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95435B(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m95437D(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-153117543);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-153117543, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.SearchErrorMessage (ActivitySRPContent.kt:325)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String string = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getString(C9026R.string.error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C18465v0.m46468a(string, new AbstractC52073a.d(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32228s.m95438E(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m95438E(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m95437D(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m95439F(@NotNull C46343a<ActivityListTile> activityPagingData, @NotNull Function1<? super AbstractC30192a, Unit> interactions, InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3, @NotNull InterfaceC53426d3<ActivitySearchSummary> searchSummary, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final Function1<? super AbstractC30192a, Unit> function1;
        InterfaceC53426d3<ActivitySearchSummary> interfaceC53426d32;
        final C46343a<ActivityListTile> c46343a;
        final InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d33;
        Intrinsics.checkNotNullParameter(activityPagingData, "activityPagingData");
        Intrinsics.checkNotNullParameter(interactions, "interactions");
        Intrinsics.checkNotNullParameter(searchSummary, "searchSummary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-915669762);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(activityPagingData) : interfaceC3048aMo12172C.mo12203Q(activityPagingData) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interactions) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(searchSummary) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53426d32 = searchSummary;
            interfaceC53426d33 = interfaceC53426d3;
            function1 = interactions;
            c46343a = activityPagingData;
        } else {
            if (i17 != 0) {
                interfaceC53426d3 = null;
            }
            InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d34 = interfaceC53426d3;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-915669762, i16, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.SearchSlimCardContent (ActivitySRPContent.kt:120)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (activityPagingData.m145986g() > 0) {
                interfaceC3048aMo12172C.mo12271u(-255830882);
                int i18 = i16 >> 3;
                interfaceC53426d32 = searchSummary;
                m95468s(activityPagingData, interfaceC53426d34, interfaceC53426d32, interactions, interfaceC3048aMo12172C, C46343a.f185816h | (i16 & 14) | (i18 & 112) | (i18 & 896) | ((i16 << 6) & 7168), 0);
                c46343a = activityPagingData;
                function1 = interactions;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function1 = interactions;
                interfaceC53426d32 = searchSummary;
                c46343a = activityPagingData;
                interfaceC3048aMo12172C.mo12271u(-255585362);
                m95466q(c46343a, interfaceC3048aMo12172C, C46343a.f185816h | (i16 & 14));
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC53426d33 = interfaceC53426d34;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC53426d3<ActivitySearchSummary> interfaceC53426d35 = interfaceC53426d32;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32228s.m95440G(c46343a, function1, interfaceC53426d33, interfaceC53426d35, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m95440G(C46343a c46343a, Function1 function1, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m95439F(c46343a, function1, interfaceC53426d3, interfaceC53426d32, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m95441H(@NotNull final InterfaceC53426d3<ActivitySearchSummary> searchSummary, final InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3, @NotNull final Function1<? super AbstractC30192a, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Unit unit;
        ActivityNewSearchResultsQuery.AboveTheFold aboveTheFold;
        AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> value;
        Intrinsics.checkNotNullParameter(searchSummary, "searchSummary");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1773472968);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(searchSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1773472968, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.SearchSlimCardHeader (ActivitySRPContent.kt:92)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AndroidOneKeyLoyaltyBannerQuery.Data dataMo240752a = (interfaceC53426d3 == null || (value = interfaceC53426d3.getValue()) == null) ? null : value.mo240752a();
            interfaceC3048aMo12172C.mo12271u(-1730656102);
            if (dataMo240752a == null) {
                unit = null;
            } else {
                interfaceC3048aMo12172C.mo12271u(-523542903);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hj1.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C32228s.m95442I(interaction, (AbstractC30192a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C32212j0.m95405g(interfaceC53426d3, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1730656706);
            if (unit == null) {
                ActivitySearchSummary value2 = searchSummary.getValue();
                List<ActivityNewSearchResultsQuery.Banner> listM215378a = (value2 == null || (aboveTheFold = value2.getAboveTheFold()) == null) ? null : aboveTheFold.m215378a();
                if (listM215378a != null) {
                    Iterator<T> it = listM215378a.iterator();
                    while (it.hasNext()) {
                        C32212j0.m95410l((ActivityNewSearchResultsQuery.Banner) it.next(), interaction, interfaceC3048aMo12172C, (i15 >> 3) & 112);
                    }
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivitySearchSummary value3 = searchSummary.getValue();
            C32199d.m95397g(value3 != null ? Integer.valueOf(value3.getActivitySize()) : null, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32228s.m95443J(searchSummary, interfaceC53426d3, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m95442I(Function1 function1, AbstractC30192a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m95443J(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95441H(interfaceC53426d3, interfaceC53426d32, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m95444K(final ActivityListTile activityListTile, final Function1<? super AbstractC30192a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(144706718);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activityListTile) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(144706718, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.ShowActivityTiles (ActivitySRPContent.kt:231)");
            }
            if ((activityListTile != null ? activityListTile.getActivityAssortedTile() : null) != null) {
                interfaceC3048aMo12172C.mo12271u(431759520);
                C32199d.m95394d(activityListTile.getActivityAssortedTile(), function1, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if ((activityListTile != null ? activityListTile.getActivityMessageTile() : null) != null) {
                    interfaceC3048aMo12172C.mo12271u(431764997);
                    C32196b0.m95373i(activityListTile.getActivityMessageTile(), function1, interfaceC3048aMo12172C, i15 & 112);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if ((activityListTile != null ? activityListTile.getActivityTile() : null) != null) {
                        interfaceC3048aMo12172C.mo12271u(431770392);
                        C32220n0.m95416d(activityListTile.getActivityTile(), function1, interfaceC3048aMo12172C, i15 & 112);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(500098655);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32228s.m95445L(activityListTile, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m95445L(ActivityListTile activityListTile, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95444K(activityListTile, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m95449P(int i14, InterfaceC74590v interfaceC74590v) {
        String str = String.format("LX.SRP.ActivityTile.%s.view.impression", Arrays.copyOf(new Object[]{Integer.valueOf(i14)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics("SRP Scroll Tracking", str, vr0.f205001h));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fa  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m95464o(@org.jetbrains.annotations.NotNull final fj1.LXSearchResultDataHelper r12, @org.jetbrains.annotations.NotNull final hj1.C32224p0 r13, md0.ContextInput r14, androidx.compose.runtime.InterfaceC3048a r15, final int r16, final int r17) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hj1.C32228s.m95464o(fj1.i, hj1.p0, md0.u40, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m95465p(LXSearchResultDataHelper lXSearchResultDataHelper, C32224p0 c32224p0, ContextInput contextInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m95464o(lXSearchResultDataHelper, c32224p0, contextInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m95466q(final C46343a<ActivityListTile> c46343a, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1076741680);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c46343a) : interfaceC3048aMo12172C.mo12203Q(c46343a) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1076741680, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.HandleState (ActivitySRPContent.kt:214)");
            }
            CombinedLoadStates combinedLoadStatesM145988i = c46343a.m145988i();
            if ((combinedLoadStatesM145988i.getPrepend() instanceof AbstractC43192u.Loading) || (combinedLoadStatesM145988i.getRefresh() instanceof AbstractC43192u.Loading)) {
                interfaceC3048aMo12172C.mo12271u(882662322);
                m95435B(C3519q2.m15206a(Modifier.INSTANCE, "loading search data"), interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else if ((combinedLoadStatesM145988i.getPrepend() instanceof AbstractC43192u.Error) || (combinedLoadStatesM145988i.getRefresh() instanceof AbstractC43192u.Error)) {
                interfaceC3048aMo12172C.mo12271u(882843827);
                m95437D(C3519q2.m15206a(Modifier.INSTANCE, "search data error"), interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(882938191);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32228s.m95467r(c46343a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m95467r(C46343a c46343a, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m95466q(c46343a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0182  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m95468s(final p427m7.C46343a<fj1.ActivityListTile> r25, kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p604sw.AndroidOneKeyLoyaltyBannerQuery.Data>> r26, final kotlin.InterfaceC53426d3<fj1.ActivitySearchSummary> r27, final kotlin.jvm.functions.Function1<? super gj1.AbstractC30192a, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hj1.C32228s.m95468s(m7.a, n0.d3, n0.d3, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final int m95469t(LazyListState lazyListState) {
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(lazyListState.m7718t().mo7673h());
        if (interfaceC2135l != null) {
            return interfaceC2135l.getIndex();
        }
        return 0;
    }

    /* renamed from: u */
    public static final Unit m95470u(final C46343a c46343a, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, Function1 function1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (c46343a.m145986g() > 0) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(555167460, true, new c(interfaceC53426d3, interfaceC53426d32, function1)), 3, null);
        }
        InterfaceC2252x.m8446e(LazyColumn, c46343a.m145986g(), new Function1() { // from class: hj1.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C32228s.m95471v(c46343a, ((Integer) obj).intValue());
            }
        }, null, C76975c.m241306c(-969239114, true, new d(c46343a, function1)), 4, null);
        if (Intrinsics.m123810e(c46343a.m145988i().getAppend(), AbstractC43192u.Loading.f172642b)) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C32222o0.f121137a.m95422a(), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Object m95471v(C46343a c46343a, int i14) {
        String id4;
        ActivityListTile activityListTile = (ActivityListTile) c46343a.m145985f(i14);
        return (activityListTile == null || (id4 = activityListTile.getId()) == null) ? Integer.valueOf(i14) : id4;
    }

    /* renamed from: w */
    public static final Unit m95472w(C46343a c46343a, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m95468s(c46343a, interfaceC53426d3, interfaceC53426d32, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m95473x(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2071503855);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2071503855, i14, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.PaginationFooterLoader (ActivitySRPContent.kt:201)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48509y5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "FooterLoaderTestTag");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18422e0.m45865a(null, null, true, null, interfaceC3048aMo12172C, 384, 11);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32228s.m95474y(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m95474y(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95473x(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m95475z(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(443899144);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(443899144, i14, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.SearchActivityDataLoading (ActivitySRPContent.kt:273)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            EnumC68177b enumC68177b = EnumC68177b.f272713e;
            EnumC68178c enumC68178c = EnumC68178c.f272728e;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C32222o0 c32222o0 = C32222o0.f121137a;
            C18436j.m46020j(false, modifierM7573h, null, enumC68177b, enumC68178c, false, false, false, null, null, c32222o0.m95423b(), interfaceC3048aMo12172C, 27702, 6, 996);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            C18436j.m46020j(false, C2043r1.m7573h(companion, 0.0f, 1, null), null, enumC68177b, enumC68178c, false, false, false, null, null, c32222o0.m95424c(), interfaceC3048aMo12172C, 27702, 6, 996);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32228s.m95434A(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
