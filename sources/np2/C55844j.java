package np2;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.AdultsChangeableFields;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.ChildrenChangeableFields;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.InfantsChangeableFields;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.TravelerSelectorRoomChangeableFields;
import ge.EgdsButton;
import hq2.SoftPackagesState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mp2.RoomState;
import org.jetbrains.annotations.NotNull;
import p723x0.C81224b;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerSelectorRoomFragment;
import q10.EGDSTravelerStepInputFragment;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wp2.C80146a;
import xv3.InterfaceC84103o0;
import yp2.C85872a;
import yp2.C85879h;

/* compiled from: RoomTravelerSelectorVMSaver.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lq10/s;", "travelerSelector", "Lhq2/v;", "softPackagesState", "Lnp2/m;", "e", "(Lq10/s;Lhq2/v;Landroidx/compose/runtime/a;I)Lnp2/m;", "", "Lmp2/b;", ShareLogConstants.ROOMS, "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/TravelerSelectorRoomChangeableFields;", "d", "(Ljava/util/List;)Ljava/util/List;", "restoredRoomsFields", "Lq10/n0;", "baseRoom", "i", "(Ljava/util/List;Lq10/n0;)Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: np2.j */
/* loaded from: classes2.dex */
public final class C55844j {
    /* renamed from: d */
    public static final List<TravelerSelectorRoomChangeableFields> m174201d(List<RoomState> list) {
        EGDSTravelerInfantFragment.Count count;
        EGDSTravelerInfantFragment.Count count2;
        List<RoomState> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (RoomState roomState : list2) {
            EGDSTravelerStepInputFragment adults = roomState.getAdults();
            EGDSTravelerChildrenFragment children = roomState.getChildren();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = children.getCount().getEGDSTravelerStepInputFragment();
            EGDSTravelerInfantFragment infantsOnLap = roomState.getInfantsOnLap();
            InfantsChangeableFields infantsChangeableFields = null;
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment2 = (infantsOnLap == null || (count2 = infantsOnLap.getCount()) == null) ? null : count2.getEGDSTravelerStepInputFragment();
            EGDSTravelerInfantFragment infantsInSeat = roomState.getInfantsInSeat();
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment3 = (infantsInSeat == null || (count = infantsInSeat.getCount()) == null) ? null : count.getEGDSTravelerStepInputFragment();
            AdultsChangeableFields adultsChangeableFields = new AdultsChangeableFields(adults.getMin(), adults.getMax(), adults.getValue());
            ChildrenChangeableFields childrenChangeableFields = new ChildrenChangeableFields(Integer.valueOf(C85872a.m269599g(eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getMin() : null)), Integer.valueOf(C85872a.m269599g(eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getMax() : null)), C85872a.m269599g(eGDSTravelerStepInputFragment != null ? Integer.valueOf(eGDSTravelerStepInputFragment.getValue()) : null), C80146a.m253217a(children.m192645d()));
            InfantsChangeableFields infantsChangeableFields2 = eGDSTravelerStepInputFragment2 != null ? new InfantsChangeableFields(eGDSTravelerStepInputFragment2.getMin(), eGDSTravelerStepInputFragment2.getMax(), eGDSTravelerStepInputFragment2.getValue(), C80146a.m253218b(infantsOnLap.m192707d())) : null;
            if (eGDSTravelerStepInputFragment3 != null) {
                infantsChangeableFields = new InfantsChangeableFields(eGDSTravelerStepInputFragment3.getMin(), eGDSTravelerStepInputFragment3.getMax(), eGDSTravelerStepInputFragment3.getValue(), C80146a.m253218b(infantsInSeat.m192707d()));
            }
            arrayList.add(new TravelerSelectorRoomChangeableFields(adultsChangeableFields, childrenChangeableFields, infantsChangeableFields2, infantsChangeableFields));
        }
        return arrayList;
    }

    /* renamed from: e */
    public static final C55847m m174202e(@NotNull final EGDSRoomsTravelerSelectorFragment travelerSelector, @NotNull final SoftPackagesState softPackagesState, InterfaceC3048a interfaceC3048a, int i14) {
        final EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment;
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(softPackagesState, "softPackagesState");
        interfaceC3048a.mo12271u(-250371104);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-250371104, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.viewmodel.rememberRoomTravelerSelectorVM (RoomTravelerSelectorVMSaver.kt:33)");
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        EGDSRoomsTravelerSelectorFragment.Room room = (EGDSRoomsTravelerSelectorFragment.Room) CollectionsKt.firstOrNull(travelerSelector.m192848h());
        if (room == null || (eGDSTravelerSelectorRoomFragment = room.getEGDSTravelerSelectorRoomFragment()) == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        Object[] objArr = {travelerSelector};
        interfaceC3048a.mo12271u(-762249632);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function2() { // from class: np2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55844j.m174203f((InterfaceC81235m) obj, (C55847m) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function2 function2 = (Function2) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-762233383);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(travelerSelector) | interfaceC3048a.mo12203Q(eGDSTravelerSelectorRoomFragment) | interfaceC3048a.mo12203Q(softPackagesState) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(coroutineScope);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
            Object obj = new Function1() { // from class: np2.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C55844j.m174204g(travelerSelector, eGDSTravelerSelectorRoomFragment, softPackagesState, tracking, coroutineScope, (Map) obj2);
                }
            };
            interfaceC3048a.mo12187I(obj);
            objMo12199O3 = obj;
        }
        interfaceC3048a.mo12262r();
        InterfaceC81233k interfaceC81233kM256789a = C81224b.m256789a(function2, (Function1) objMo12199O3);
        interfaceC3048a.mo12271u(-762199527);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(travelerSelector) | interfaceC3048a.mo12203Q(eGDSTravelerSelectorRoomFragment) | interfaceC3048a.mo12203Q(softPackagesState) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(coroutineScope);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
            Object obj2 = new Function0() { // from class: np2.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C55844j.m174205h(travelerSelector, eGDSTravelerSelectorRoomFragment, softPackagesState, tracking, coroutineScope);
                }
            };
            interfaceC3048a.mo12187I(obj2);
            objMo12199O4 = obj2;
        }
        interfaceC3048a.mo12262r();
        C55847m c55847m = (C55847m) C81225c.m256795d(objArr, interfaceC81233kM256789a, null, (Function0) objMo12199O4, interfaceC3048a, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c55847m;
    }

    /* renamed from: f */
    public static final Map m174203f(InterfaceC81235m mapSaver, C55847m value) {
        Intrinsics.checkNotNullParameter(mapSaver, "$this$mapSaver");
        Intrinsics.checkNotNullParameter(value, "value");
        RoomTravelerSelectionVMSavableState roomTravelerSelectionVMSavableStateM174259u = value.m174259u();
        Pair pairM122991a = TuplesKt.m122991a("KEY_ROOMS", m174201d(roomTravelerSelectionVMSavableStateM174259u.m174197c()));
        Pair pairM122991a2 = TuplesKt.m122991a("KEY_ATTEMPT_TO_CLOSE", Boolean.valueOf(roomTravelerSelectionVMSavableStateM174259u.getAttemptToClose()));
        Object objSave = LazyListState.INSTANCE.m7727a().save(mapSaver, roomTravelerSelectionVMSavableStateM174259u.getListState());
        if (objSave == null) {
            objSave = new LazyListState(0, 0, 3, null);
        }
        return C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("KEY_LIST_STATE", objSave));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0040  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final np2.C55847m m174204g(q10.EGDSRoomsTravelerSelectorFragment r12, q10.EGDSTravelerSelectorRoomFragment r13, hq2.SoftPackagesState r14, tz2.InterfaceC74590v r15, xv3.InterfaceC84103o0 r16, java.util.Map r17) {
        /*
            r0 = r17
            java.lang.String r1 = "restoredMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "KEY_ROOMS"
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.List<com.eg.shareduicomponents.searchtools.forms.internal.serialization.TravelerSelectorRoomChangeableFields>"
            kotlin.jvm.internal.Intrinsics.m123813h(r1, r2)
            java.util.List r1 = (java.util.List) r1
            java.lang.String r2 = "KEY_ATTEMPT_TO_CLOSE"
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.Intrinsics.m123813h(r2, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.String r3 = "KEY_LIST_STATE"
            java.lang.Object r0 = r0.get(r3)
            if (r0 == 0) goto L40
            androidx.compose.foundation.lazy.LazyListState$c r3 = androidx.compose.foundation.lazy.LazyListState.INSTANCE
            x0.k r3 = r3.m7727a()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.LazyListState, kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.m123813h(r3, r4)
            java.lang.Object r0 = r3.restore(r0)
            androidx.compose.foundation.lazy.LazyListState r0 = (androidx.compose.foundation.lazy.LazyListState) r0
            if (r0 != 0) goto L48
        L40:
            androidx.compose.foundation.lazy.LazyListState r0 = new androidx.compose.foundation.lazy.LazyListState
            r3 = 3
            r4 = 0
            r5 = 0
            r0.<init>(r5, r5, r3, r4)
        L48:
            np2.m r3 = new np2.m
            r10 = 32
            r11 = 0
            r9 = 0
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            np2.f r12 = new np2.f
            java.util.List r13 = m174206i(r1, r13)
            r12.<init>(r13, r2, r0)
            r3.m174226O(r12)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: np2.C55844j.m174204g(q10.s, q10.n0, hq2.v, tz2.v, xv3.o0, java.util.Map):np2.m");
    }

    /* renamed from: h */
    public static final C55847m m174205h(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, SoftPackagesState softPackagesState, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0) {
        return new C55847m(eGDSRoomsTravelerSelectorFragment, eGDSTravelerSelectorRoomFragment, softPackagesState, interfaceC74590v, interfaceC84103o0, false, 32, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [mp2.b] */
    /* renamed from: i */
    public static final List<RoomState> m174206i(List<TravelerSelectorRoomChangeableFields> list, EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment) {
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragmentM253219c;
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment;
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragmentM253220d;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM253223g;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragmentM253223g2;
        EgdsButton egdsButton;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment2;
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            TravelerSelectorRoomChangeableFields travelerSelectorRoomChangeableFields = (TravelerSelectorRoomChangeableFields) obj;
            EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = eGDSTravelerSelectorRoomFragment.getAdults().getEGDSTravelerStepInputFragment();
            String roomState = null;
            if (eGDSTravelerStepInputFragment != null && (eGDSTravelerStepInputFragmentM253219c = C80146a.m253219c(travelerSelectorRoomChangeableFields.getAdults(), eGDSTravelerStepInputFragment)) != null && (eGDSTravelerChildrenFragment = eGDSTravelerSelectorRoomFragment.getChildren().getEGDSTravelerChildrenFragment()) != null && (eGDSTravelerChildrenFragmentM253220d = C80146a.m253220d(travelerSelectorRoomChangeableFields.getChildren(), eGDSTravelerChildrenFragment)) != null) {
                EGDSTravelerSelectorRoomFragment.InfantsOnLap infantsOnLap = eGDSTravelerSelectorRoomFragment.getInfantsOnLap();
                if (infantsOnLap == null || (eGDSTravelerInfantFragment2 = infantsOnLap.getEGDSTravelerInfantFragment()) == null) {
                    eGDSTravelerInfantFragmentM253223g = null;
                } else {
                    InfantsChangeableFields infantsOnLap2 = travelerSelectorRoomChangeableFields.getInfantsOnLap();
                    eGDSTravelerInfantFragmentM253223g = infantsOnLap2 != null ? C80146a.m253223g(infantsOnLap2, eGDSTravelerInfantFragment2) : null;
                }
                EGDSTravelerSelectorRoomFragment.InfantsInSeat infantsInSeat = eGDSTravelerSelectorRoomFragment.getInfantsInSeat();
                if (infantsInSeat == null || (eGDSTravelerInfantFragment = infantsInSeat.getEGDSTravelerInfantFragment()) == null) {
                    eGDSTravelerInfantFragmentM253223g2 = null;
                } else {
                    InfantsChangeableFields infantsInSeat2 = travelerSelectorRoomChangeableFields.getInfantsInSeat();
                    eGDSTravelerInfantFragmentM253223g2 = infantsInSeat2 != null ? C80146a.m253223g(infantsInSeat2, eGDSTravelerInfantFragment) : null;
                }
                String strM269639K = C85879h.m269639K(eGDSTravelerSelectorRoomFragment, i14);
                EGDSTravelerSelectorRoomFragment.RemoveRoomButton removeRoomButton = eGDSTravelerSelectorRoomFragment.getRemoveRoomButton();
                if (removeRoomButton != null && (egdsButton = removeRoomButton.getEgdsButton()) != null) {
                    roomState = egdsButton.getPrimary();
                }
                roomState = new RoomState(eGDSTravelerStepInputFragmentM253219c, eGDSTravelerChildrenFragmentM253220d, eGDSTravelerInfantFragmentM253223g, eGDSTravelerInfantFragmentM253223g2, strM269639K, roomState);
            }
            if (roomState != null) {
                arrayList.add(roomState);
            }
            i14 = i15;
        }
        return arrayList;
    }
}
