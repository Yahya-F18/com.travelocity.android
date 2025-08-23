package vw2;

import a03.InterfaceC0087n;
import a60.TripsUITab;
import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bb3.C6305f;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ed0.SharedUIAndroid_TripOverviewTabsQuery;
import gd0.TripsUIOverviewTabs;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KClass;
import ma.AbstractC46506w0;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import ot2.C58344j;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import tv2.AbstractC74249l0;
import tv2.C74232d;
import tv2.C74238g;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import w12.EnumC78671a;
import wz2.EnumC81214a;
import xv2.C84037a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUIOverviewTabsView.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001as\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0085\u0001\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001c\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a)\u0010\"\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\"\u0010#\u001a'\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040$2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b%\u0010&\u001a?\u0010,\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b,\u0010-\u001a=\u0010.\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b.\u0010/\u001a\u0019\u00102\u001a\b\u0012\u0004\u0012\u00020100*\u00020)H\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00105\u001a\u000201*\u000204H\u0002¢\u0006\u0004\b5\u00106\u001a\u001f\u00108\u001a\b\u0012\u0004\u0012\u00020\n0\u001c*\b\u0012\u0004\u0012\u00020\u000407H\u0002¢\u0006\u0004\b8\u00109\"\u0018\u0010>\u001a\u00020;*\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u001a\u0010B\u001a\u0004\u0018\u00010?*\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006D²\u0006\u0010\u0010C\u001a\u0004\u0018\u00010+8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Led0/a$b;", "state", "Lkotlin/Function1;", "", "", "onError", "", "onTabSelected", "", "showSelectedTab", "i", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "tripId", "selectedTabId", "Lmd0/u40;", "context", "viewModelKey", "launchedEffectKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "onComplete", "Lkotlin/Function0;", "g", "(Ljava/lang/String;Ljava/lang/String;Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Led0/a;", "x", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;)Led0/a;", "La03/n;", "B", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "Lvw2/j;", "overviewTabsViewModel", "Lgd0/a;", "tabs", "Lvw2/b;", "k", "(Landroidx/compose/ui/Modifier;Lvw2/j;Lgd0/a;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "t", "(Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "", "Lkd3/a;", "z", "(Lgd0/a;)Ljava/util/List;", "La60/a;", "y", "(La60/a;)Lkd3/a;", "Luz2/d$c;", "A", "(Luz2/d$c;)Ljava/util/Set;", "Lgd0/a$a;", "Lke/l;", Defaults.ABLY_VERSION_PARAM, "(Lgd0/a$a;)Lke/l;", "analytics", "Lke/n;", "w", "(Lgd0/a$a;)Lke/n;", "impressionAnalytics", "selectedTab", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vw2.i */
/* loaded from: classes2.dex */
public final class C78486i {

    /* compiled from: TripsUIOverviewTabsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripOverviewTabs.TripsUIOverviewTabsViewKt$TripOverviewTabsData$1$1", m123675f = "TripsUIOverviewTabsView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vw2.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f321554d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripOverviewTabsQuery.Data> f321555e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripOverviewTabsQuery f321556f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f321557g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f321558h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SharedUIAndroid_TripOverviewTabsQuery.Data> interfaceC0087n, SharedUIAndroid_TripOverviewTabsQuery sharedUIAndroid_TripOverviewTabsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f321555e = interfaceC0087n;
            this.f321556f = sharedUIAndroid_TripOverviewTabsQuery;
            this.f321557g = enumC81214a;
            this.f321558h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f321555e, this.f321556f, this.f321557g, this.f321558h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f321554d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f321555e.mo241L2(this.f321556f, this.f321557g, this.f321558h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIOverviewTabsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vw2.i$b */
    public static final class b implements Function3<Tab, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f321559d;

        /* renamed from: e */
        public final /* synthetic */ Function3<String, InterfaceC3048a, Integer, Unit> f321560e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super String, ? super InterfaceC3048a, ? super Integer, Unit> function32) {
            this.f321559d = function3;
            this.f321560e = function32;
        }

        /* renamed from: a */
        public final void m246405a(Tab selectedTab, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(selectedTab) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-67442764, i14, -1, "com.eg.shareduicomponents.trips.tripOverviewTabs.TripOverviewTabsView.<anonymous> (TripsUIOverviewTabsView.kt:66)");
            }
            Function3<Integer, InterfaceC3048a, Integer, Unit> function3 = this.f321559d;
            interfaceC3048a.mo12271u(-312012693);
            if (function3 != null) {
                function3.invoke(Integer.valueOf(selectedTab.getIndex()), interfaceC3048a, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            Function3<String, InterfaceC3048a, Integer, Unit> function32 = this.f321560e;
            if (function32 != null) {
                function32.invoke(selectedTab.getId(), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Tab tab, InterfaceC3048a interfaceC3048a, Integer num) {
            m246405a(tab, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIOverviewTabsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripOverviewTabs.TripsUIOverviewTabsViewKt$TripsUIOverviewTabs$2$1", m123675f = "TripsUIOverviewTabsView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vw2.i$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f321561d;

        /* renamed from: e */
        public final /* synthetic */ C78487j f321562e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIOverviewTabs f321563f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f321564g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Tab> f321565h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C78487j c78487j, TripsUIOverviewTabs tripsUIOverviewTabs, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Tab> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f321562e = c78487j;
            this.f321563f = tripsUIOverviewTabs;
            this.f321564g = interfaceC74590v;
            this.f321565h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f321562e, this.f321563f, this.f321564g, this.f321565h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f321561d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Tab tabM246409p3 = this.f321562e.m246409p3(this.f321563f);
            C78486i.m246394p(this.f321565h, tabM246409p3);
            if (this.f321563f.m87259b().size() > tabM246409p3.getIndex()) {
                C84037a.m264406c(this.f321564g, C78486i.m246401w(this.f321563f.m87259b().get(tabM246409p3.getIndex())), null, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIOverviewTabsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vw2.i$d */
    public static final class d implements Function4<InterfaceC1804c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C78487j f321566d;

        /* renamed from: e */
        public final /* synthetic */ Function3<Tab, InterfaceC3048a, Integer, Unit> f321567e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(C78487j c78487j, Function3<? super Tab, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f321566d = c78487j;
            this.f321567e = function3;
        }

        /* renamed from: a */
        public final void m246406a(InterfaceC1804c AnimatedContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1791372956, i15, -1, "com.eg.shareduicomponents.trips.tripOverviewTabs.TripsUIOverviewTabs.<anonymous>.<anonymous> (TripsUIOverviewTabsView.kt:213)");
            }
            C78487j.m246407r3(this.f321566d, null, Integer.valueOf(i14), 1, null);
            Tab selectedTab = this.f321566d.getSelectedTab();
            if (selectedTab != null) {
                this.f321567e.invoke(selectedTab, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m246406a(interfaceC1804c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Set<String> m246377A(AbstractC76863d.Success<SharedUIAndroid_TripOverviewTabsQuery.Data> success) {
        List<TripsUIOverviewTabs.Tab> listM87259b = success.mo240752a().getTripOverviewTabs().getTripsUIOverviewTabs().m87259b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM87259b, 10));
        Iterator<T> it = listM87259b.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUIOverviewTabs.Tab) it.next()).getTripsUITab().getTabId());
        }
        return CollectionsKt.m123362v1(arrayList);
    }

    /* renamed from: B */
    public static final InterfaceC0087n<SharedUIAndroid_TripOverviewTabsQuery.Data> m246378B(String str, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-645739564);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-645739564, i14, -1, "com.eg.shareduicomponents.trips.tripOverviewTabs.viewModel (TripsUIOverviewTabsView.kt:140)");
        }
        InterfaceC0087n<SharedUIAndroid_TripOverviewTabsQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, str, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246385g(@org.jetbrains.annotations.NotNull final java.lang.String r23, final java.lang.String r24, md0.ContextInput r25, java.lang.String r26, java.lang.String r27, wz2.EnumC81214a r28, uz2.EnumC76865f r29, vz2.AbstractC78634e r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.Set<java.lang.String>, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vw2.C78486i.m246385g(java.lang.String, java.lang.String, md0.u40, java.lang.String, java.lang.String, wz2.a, uz2.f, vz2.e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m246386h(String str, String str2, ContextInput contextInput, String str3, String str4, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246385g(str, str2, contextInput, str3, str4, enumC81214a, enumC76865f, abstractC78634e, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246387i(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<ed0.SharedUIAndroid_TripOverviewTabsQuery.Data>> r18, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r19, kotlin.jvm.functions.Function3<? super java.lang.String, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vw2.C78486i.m246387i(androidx.compose.ui.Modifier, n0.d3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m246388j(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function3 function3, Function3 function32, Function3 function33, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246387i(modifier, interfaceC53426d3, function3, function32, function33, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m246389k(Modifier modifier, C78487j c78487j, final TripsUIOverviewTabs tripsUIOverviewTabs, final Function3<? super Tab, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        C78487j c78487j2;
        Modifier modifier3;
        int i17;
        final C78487j c78487j3;
        Object obj;
        final InterfaceC74590v interfaceC74590v;
        Object cVar;
        int i18;
        final InterfaceC53449i1 interfaceC53449i1;
        Modifier modifier4;
        final C78487j c78487j4;
        final Modifier modifier5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1663727402);
        int i19 = i15 & 1;
        if (i19 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            if ((i15 & 2) == 0) {
                c78487j2 = c78487j;
                int i24 = interfaceC3048aMo12172C.mo12203Q(c78487j2) ? 32 : 16;
                i16 |= i24;
            } else {
                c78487j2 = c78487j;
            }
            i16 |= i24;
        } else {
            c78487j2 = c78487j;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripsUIOverviewTabs) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier5 = modifier2;
            c78487j4 = c78487j2;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                Modifier modifier6 = i19 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i15 & 2) != 0) {
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C78487j.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    modifier3 = modifier6;
                    c78487j3 = (C78487j) abstractC4086d1M258242e;
                    i17 = i16 & (-113);
                } else {
                    modifier3 = modifier6;
                    i17 = i16;
                    c78487j3 = c78487j2;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                }
                modifier3 = modifier2;
                i17 = i16;
                c78487j3 = c78487j2;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(1663727402, i17, -1, "com.eg.shareduicomponents.trips.tripOverviewTabs.TripsUIOverviewTabs (TripsUIOverviewTabsView.kt:152)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(-1456571215);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(c78487j3.getSelectedTab(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            KClass[] kClassArr = {Reflection.m123839c(C74232d.class)};
            interfaceC3048aMo12172C.mo12271u(-1456566572);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c78487j3);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vw2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C78486i.m246395q(c78487j3, interfaceC53449i12, (AbstractC74249l0) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C74238g.m233964b(kClassArr, null, null, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 14);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12271u(-1456559104);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(c78487j3) | interfaceC3048a2.mo12203Q(tripsUIOverviewTabs) | interfaceC3048a2.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                obj = null;
                interfaceC74590v = interfaceC74590vM234673a;
                i18 = i17;
                interfaceC53449i1 = interfaceC53449i12;
                cVar = new c(c78487j3, tripsUIOverviewTabs, interfaceC74590v, interfaceC53449i1, null);
                interfaceC3048a2.mo12187I(cVar);
            } else {
                obj = null;
                interfaceC74590v = interfaceC74590vM234673a;
                cVar = objMo12199O3;
                i18 = i17;
                interfaceC53449i1 = interfaceC53449i12;
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(tripsUIOverviewTabs, (Function2) cVar, interfaceC3048a2, (i18 >> 6) & 14);
            AbstractC40124b abstractC40124b = ((AbstractC74583o) interfaceC3048a2.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322473W1.getId()).isControl() ? AbstractC40124b.c.f156113f : AbstractC40124b.e.f156120f;
            Tab tabM246393o = m246393o(interfaceC53449i1);
            if (tabM246393o == null) {
                modifier4 = modifier3;
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i25 = C18518c.f60318b;
                AbstractC40124b abstractC40124b2 = abstractC40124b;
                Object obj2 = obj;
                Modifier modifier7 = modifier3;
                modifier4 = modifier7;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(modifier7, 0.0f, c18518c.m48120B5(interfaceC3048a2, i25), 0.0f, c18518c.m48120B5(interfaceC3048a2, i25), 5, null), 0.0f, 1, obj2), "TripsUIOverviewTabsView");
                List<EGDSTab> listM246404z = m246404z(tripsUIOverviewTabs);
                int iM123979q = C41123b.m123979q(tabM246393o.getIndex(), 0, tripsUIOverviewTabs.m87259b().size() - 1);
                interfaceC3048a2.mo12271u(1945592389);
                boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(c78487j3) | interfaceC3048a2.mo12203Q(interfaceC74590v) | interfaceC3048a2.mo12203Q(tripsUIOverviewTabs);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: vw2.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return C78486i.m246390l(c78487j3, interfaceC74590v, tripsUIOverviewTabs, interfaceC53449i1, ((Integer) obj3).intValue());
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                C6305f.m27639c(abstractC40124b2, listM246404z, iM123979q, modifierM15206a, 0.0f, (Function1) objMo12199O4, interfaceC3048a2, AbstractC40124b.f156101e, 16);
                int index = tabM246393o.getIndex();
                String name = tabM246393o.getName();
                Integer numValueOf = Integer.valueOf(index);
                interfaceC3048a2.mo12271u(1945605715);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: vw2.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return C78486i.m246391m((InterfaceC1809e) obj3);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1791372956, true, new d(c78487j3, function3), interfaceC3048a2, 54);
                interfaceC3048a2 = interfaceC3048a2;
                C1802b.m6341a(numValueOf, null, (Function1) objMo12199O5, null, name, null, interfaceC76973aM241308e, interfaceC3048a2, 1573248, 42);
            }
            interfaceC3048aMo12172C = interfaceC3048a2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            c78487j4 = c78487j3;
            modifier5 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vw2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C78486i.m246392n(modifier5, c78487j4, tripsUIOverviewTabs, function3, i14, i15, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m246390l(C78487j c78487j, InterfaceC74590v interfaceC74590v, TripsUIOverviewTabs tripsUIOverviewTabs, InterfaceC53449i1 interfaceC53449i1, int i14) {
        C78487j.m246407r3(c78487j, null, Integer.valueOf(i14), 1, null);
        m246394p(interfaceC53449i1, c78487j.getSelectedTab());
        C68042r.m213549l(interfaceC74590v, m246400v(tripsUIOverviewTabs.m87259b().get(i14)));
        C84037a.m264406c(interfaceC74590v, m246401w(tripsUIOverviewTabs.m87259b().get(i14)), null, 2, null);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static final C1827n m246391m(InterfaceC1809e AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return ((Number) AnimatedContent.mo6314b()).intValue() > ((Number) AnimatedContent.mo6316d()).intValue() ? C58344j.f232175a.m182588g() : C58344j.f232175a.m182589j();
    }

    /* renamed from: n */
    public static final Unit m246392n(Modifier modifier, C78487j c78487j, TripsUIOverviewTabs tripsUIOverviewTabs, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246389k(modifier, c78487j, tripsUIOverviewTabs, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Tab m246393o(InterfaceC53449i1<Tab> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: p */
    public static final void m246394p(InterfaceC53449i1<Tab> interfaceC53449i1, Tab tab) {
        interfaceC53449i1.setValue(tab);
    }

    /* renamed from: q */
    public static final Unit m246395q(C78487j c78487j, InterfaceC53449i1 interfaceC53449i1, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74232d) {
            C78487j.m246407r3(c78487j, ((C74232d) signal).getPayload(), null, 2, null);
            m246394p(interfaceC53449i1, c78487j.getSelectedTab());
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m246398t(@NotNull String tripId, String str, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripOverviewTabsQuery(tripId, C66892f0.m209689n().contextInput(), AbstractC46506w0.INSTANCE.m146519c(str)), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: u */
    public static /* synthetic */ void m246399u(String str, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 8) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 16) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m246398t(str, str2, enumC81214a, enumC76865f, abstractC78634e);
    }

    /* renamed from: v */
    public static final ClientSideAnalytics m246400v(TripsUIOverviewTabs.Tab tab) {
        return tab.getTripsUITab().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: w */
    public static final ClientSideImpressionEventAnalytics m246401w(TripsUIOverviewTabs.Tab tab) {
        TripsUITab.ImpressionAnalytics impressionAnalytics = tab.getTripsUITab().getImpressionAnalytics();
        if (impressionAnalytics != null) {
            return impressionAnalytics.getClientSideImpressionEventAnalytics();
        }
        return null;
    }

    /* renamed from: x */
    public static final SharedUIAndroid_TripOverviewTabsQuery m246402x(ContextInput contextInput, String str, String str2) {
        return new SharedUIAndroid_TripOverviewTabsQuery(str, contextInput, AbstractC46506w0.INSTANCE.m146519c(str2));
    }

    /* renamed from: y */
    public static final EGDSTab m246403y(TripsUITab tripsUITab) {
        return new EGDSTab(tripsUITab.getName(), false, 2, null);
    }

    /* renamed from: z */
    public static final List<EGDSTab> m246404z(TripsUIOverviewTabs tripsUIOverviewTabs) {
        List<TripsUIOverviewTabs.Tab> listM87259b = tripsUIOverviewTabs.m87259b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM87259b, 10));
        Iterator<T> it = listM87259b.iterator();
        while (it.hasNext()) {
            arrayList.add(m246403y(((TripsUIOverviewTabs.Tab) it.next()).getTripsUITab()));
        }
        return arrayList;
    }
}
