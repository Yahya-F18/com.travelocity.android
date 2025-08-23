package aw2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import defpackage.T;
import du3.C23268a;
import gb0.SharedUIAndroid_TripItemsViewQuery;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.CoordinatesInput;
import md0.TripsItemsGroupInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import t50.TripsUIItemsEmptyState;
import tv2.AbstractC74249l0;
import tv2.C74231c0;
import tv2.C74233d0;
import ub0.TripsItemsGroup;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vv2.C78447g;
import vv2.InterfaceC78449i;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import yt2.C86104b;

/* compiled from: TripItemsView.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a«\u0001\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aM\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b\u001f\u0010 \u001ak\u0010#\u001a\u00020\u00132\b\b\u0002\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b#\u0010$\u001a+\u0010%\u001a\u00020\u00132\b\b\u0002\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b%\u0010&\u001a-\u0010*\u001a\u00020\u00132\b\b\u0002\u0010\"\u001a\u00020!2\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0(0'H\u0001¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010.\u001a\u00020\u00132\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b.\u0010/\u001a_\u00100\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b0\u00101¨\u00063²\u0006\u0016\u00102\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "", "tripId", "", "Lmd0/zw3;", "groups", C20314k.a.f69535g, "launchedEffectKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "viewModelKey", "Lvz2/e;", "batching", "Lmd0/m50;", "recentLocation", "Lkotlin/Function0;", "", "onStart", "onComplete", "onError", "m", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lwz2/a;Luz2/f;Ljava/lang/String;Lvz2/e;Lmd0/m50;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "La03/n;", "Lgb0/a$b;", "E", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "location", "Lgb0/a;", "D", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lmd0/m50;Landroidx/compose/runtime/a;II)Lgb0/a;", "Landroidx/compose/ui/Modifier;", "modifier", "u", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lwz2/a;Luz2/f;Lvz2/e;Landroidx/compose/runtime/a;II)V", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "state", "w", "(Landroidx/compose/ui/Modifier;Ln0/d3;Landroidx/compose/runtime/a;II)V", "Lgb0/a$d;", "tripItems", "k", "(Lgb0/a$d;Landroidx/compose/runtime/a;I)V", "B", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lmd0/m50;Lwz2/a;Luz2/f;Lvz2/e;)V", "currentTags", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.j0 */
/* loaded from: classes2.dex */
public final class C5521j0 {

    /* compiled from: TripItemsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.TripItemsViewKt$TripItemsData$5$1", m123675f = "TripItemsView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: aw2.j0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29582d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripItemsViewQuery.Data> f29583e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripItemsViewQuery f29584f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f29585g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f29586h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SharedUIAndroid_TripItemsViewQuery.Data> interfaceC0087n, SharedUIAndroid_TripItemsViewQuery sharedUIAndroid_TripItemsViewQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29583e = interfaceC0087n;
            this.f29584f = sharedUIAndroid_TripItemsViewQuery;
            this.f29585g = enumC81214a;
            this.f29586h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29583e, this.f29584f, this.f29585g, this.f29586h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f29582d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f29583e.mo241L2(this.f29584f, this.f29585g, this.f29586h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m25432A(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25459w(modifier, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m25433B(@NotNull String tripId, @NotNull List<TripsItemsGroupInput> groups, List<String> list, CoordinatesInput coordinatesInput, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        ContextInput contextInput = C66892f0.m209689n().contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripItemsViewQuery(contextInput, tripId, groups, companion.m146519c(list), companion.m146519c(coordinatesInput)), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: C */
    public static /* synthetic */ void m25434C(String str, List list, List list2, CoordinatesInput coordinatesInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            list2 = null;
        }
        if ((i14 & 8) != 0) {
            coordinatesInput = null;
        }
        if ((i14 & 16) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 32) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 64) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m25433B(str, list, list2, coordinatesInput, enumC81214a, enumC76865f, abstractC78634e);
    }

    /* renamed from: D */
    public static final SharedUIAndroid_TripItemsViewQuery m25435D(ContextInput contextInput, String str, List<TripsItemsGroupInput> list, List<String> list2, CoordinatesInput coordinatesInput, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1796938048);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        ContextInput contextInput2 = contextInput;
        if ((i15 & 8) != 0) {
            list2 = null;
        }
        if ((i15 & 16) != 0) {
            coordinatesInput = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1796938048, i14, -1, "com.eg.shareduicomponents.trips.tripItems.getTripItemViewQuery (TripItemsView.kt:121)");
        }
        interfaceC3048a.mo12271u(557709261);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput2) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(str)) || (i14 & 48) == 32) | interfaceC3048a.mo12268t(list) | interfaceC3048a.mo12268t(list2);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            SharedUIAndroid_TripItemsViewQuery sharedUIAndroid_TripItemsViewQuery = new SharedUIAndroid_TripItemsViewQuery(contextInput2, str, list, companion.m146519c(list2), companion.m146519c(coordinatesInput));
            interfaceC3048a.mo12187I(sharedUIAndroid_TripItemsViewQuery);
            objMo12199O = sharedUIAndroid_TripItemsViewQuery;
        }
        SharedUIAndroid_TripItemsViewQuery sharedUIAndroid_TripItemsViewQuery2 = (SharedUIAndroid_TripItemsViewQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripItemsViewQuery2;
    }

    /* renamed from: E */
    public static final InterfaceC0087n<SharedUIAndroid_TripItemsViewQuery.Data> m25436E(String str, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(317712140);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(317712140, i14, -1, "com.eg.shareduicomponents.trips.tripItems.getTripItemViewSharedUIModel (TripItemsView.kt:112)");
        }
        InterfaceC0087n<SharedUIAndroid_TripItemsViewQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, str, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* renamed from: k */
    public static final void m25447k(@NotNull final SharedUIAndroid_TripItemsViewQuery.TripItems tripItems, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(tripItems, "tripItems");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-876992694);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripItems) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-876992694, i15, -1, "com.eg.shareduicomponents.trips.tripItems.TripItemsContainer (TripItemsView.kt:188)");
            }
            C2008g c2008g = C2008g.f10113a;
            float fM48493w5 = C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C2008g.m mVarM7436q = c2008g.m7436q(fM48493w5, companion.m12809l());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7436q, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            interfaceC3048aMo12172C.mo12271u(1860496573);
            List<SharedUIAndroid_TripItemsViewQuery.ItemGroup> listM86969a = tripItems.m86969a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM86969a, 10));
            for (SharedUIAndroid_TripItemsViewQuery.ItemGroup itemGroup : listM86969a) {
                TripsUIItemsEmptyState tripsUIItemsEmptyState = itemGroup.getTripsUIItemsEmptyState();
                interfaceC3048aMo12172C.mo12271u(1860498426);
                Unit unit = null;
                if (tripsUIItemsEmptyState != null) {
                    C5586z1.m25568f(tripsUIItemsEmptyState, null, interfaceC3048aMo12172C, 0, 2);
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsItemsGroup tripsItemsGroup = itemGroup.getTripsItemsGroup();
                interfaceC3048aMo12172C.mo12271u(1860503848);
                if (tripsItemsGroup != null) {
                    C5549q0.m25477o(tripsItemsGroup, interfaceC3048aMo12172C, 0);
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(unit);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5521j0.m25448l(tripItems, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m25448l(SharedUIAndroid_TripItemsViewQuery.TripItems tripItems, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25447k(tripItems, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0128  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25449m(md0.ContextInput r37, @org.jetbrains.annotations.NotNull final java.lang.String r38, @org.jetbrains.annotations.NotNull final java.util.List<md0.TripsItemsGroupInput> r39, java.util.List<java.lang.String> r40, @org.jetbrains.annotations.NotNull final java.lang.String r41, wz2.EnumC81214a r42, uz2.EnumC76865f r43, @org.jetbrains.annotations.NotNull final java.lang.String r44, vz2.AbstractC78634e r45, md0.CoordinatesInput r46, kotlin.jvm.functions.Function0<kotlin.Unit> r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5521j0.m25449m(md0.u40, java.lang.String, java.util.List, java.util.List, java.lang.String, wz2.a, uz2.f, java.lang.String, vz2.e, md0.m50, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m25450n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m25451o(C5481b c5481b, InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripItemsViewQuery sharedUIAndroid_TripItemsViewQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, InterfaceC53449i1 interfaceC53449i1, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74233d0) {
            c5481b.m25244p3();
            interfaceC0087n.mo241L2(sharedUIAndroid_TripItemsViewQuery, enumC81214a, enumC76865f, true);
        } else if (signal instanceof C74231c0) {
            C74231c0.Payload payload = ((C74231c0) signal).getPayload();
            m25456t(interfaceC53449i1, payload != null ? payload.m233949a() : null);
        } else {
            interfaceC0087n.mo241L2(sharedUIAndroid_TripItemsViewQuery, enumC81214a, enumC76865f, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m25452p(ContextInput contextInput, String str, List list, List list2, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, String str3, AbstractC78634e abstractC78634e, CoordinatesInput coordinatesInput, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m25449m(contextInput, str, list, list2, str2, enumC81214a, enumC76865f, str3, abstractC78634e, coordinatesInput, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m25453q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m25454r() {
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final List<String> m25455s(InterfaceC53449i1<List<String>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: t */
    public static final void m25456t(InterfaceC53449i1<List<String>> interfaceC53449i1, List<String> list) {
        interfaceC53449i1.setValue(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    @kotlin.Deprecated
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25457u(androidx.compose.p019ui.Modifier r12, @org.jetbrains.annotations.NotNull final java.lang.String r13, java.lang.String r14, java.util.List<md0.TripsItemsGroupInput> r15, java.util.List<java.lang.String> r16, wz2.EnumC81214a r17, uz2.EnumC76865f r18, vz2.AbstractC78634e r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5521j0.m25457u(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.util.List, java.util.List, wz2.a, uz2.f, vz2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c9  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25458v(androidx.compose.p019ui.Modifier r12, @org.jetbrains.annotations.NotNull final java.lang.String r13, vz2.AbstractC78634e r14, androidx.compose.runtime.InterfaceC3048a r15, final int r16, final int r17) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5521j0.m25458v(androidx.compose.ui.Modifier, java.lang.String, vz2.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final void m25459w(final Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripItemsViewQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1321250849);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1321250849, i16, -1, "com.eg.shareduicomponents.trips.tripItems.TripItemsView (TripItemsView.kt:162)");
            }
            AbstractC76863d abstractC76863dM185057b = T.m185057b(state, interfaceC3048aMo12172C, (i16 >> 3) & 14);
            AbstractC76863d<SharedUIAndroid_TripItemsViewQuery.Data> value = state.getValue();
            interfaceC3048aMo12172C.mo12271u(1708971254);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: aw2.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5521j0.m25462z((SharedUIAndroid_TripItemsViewQuery.Data) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C78447g.m246319f("SharedUIAndroid_TripItemsViewQuery", value, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (AbstractC76863d.f311893d << 3) | 24582, 12);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            SharedUIAndroid_TripItemsViewQuery.Data data = (SharedUIAndroid_TripItemsViewQuery.Data) abstractC76863dM185057b.mo240752a();
            SharedUIAndroid_TripItemsViewQuery.TripItems tripItems = data != null ? data.getTripItems() : null;
            if (tripItems != null) {
                interfaceC3048aMo12172C.mo12271u(-479835019);
                m25447k(tripItems, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC76863dM185057b instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-479733091);
                C86104b.m270359b(3, interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-479678314);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5521j0.m25432A(modifier, state, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m25460x(Modifier modifier, String str, String str2, List list, List list2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25457u(modifier, str, str2, list, list2, enumC81214a, enumC76865f, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m25461y(Modifier modifier, String str, AbstractC78634e abstractC78634e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25458v(modifier, str, abstractC78634e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final InterfaceC78449i m25462z(SharedUIAndroid_TripItemsViewQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTripItems() == null ? InterfaceC78449i.b.f321364a : InterfaceC78449i.c.f321365a;
    }
}
