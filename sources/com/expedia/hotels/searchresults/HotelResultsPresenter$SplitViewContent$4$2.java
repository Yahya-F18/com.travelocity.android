package com.expedia.hotels.searchresults;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.hotels.searchresults.splitview.SheetState;
import com.expedia.hotels.searchresults.splitview.SheetValue;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SplitViewContent$4$2 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ InterfaceC53449i1<C42759h> $bottomPadding$delegate;
    final /* synthetic */ long $delayDuration;
    final /* synthetic */ InterfaceC53449i1<Boolean> $isCardVisible$delegate;
    final /* synthetic */ float $mapOffset;
    final /* synthetic */ InterfaceC53449i1<Boolean> $mergeDescendants$delegate;
    final /* synthetic */ InterfaceC84103o0 $scope;
    final /* synthetic */ SheetState $sheetState;
    final /* synthetic */ InterfaceC53449i1<Boolean> $updateCameraOnMapPaddingUpdate$delegate;
    final /* synthetic */ InterfaceC53449i1<Boolean> $updateCameraOnMapPaddingUpdateNext$delegate;
    final /* synthetic */ HotelResultsPresenter this$0;

    public HotelResultsPresenter$SplitViewContent$4$2(float f14, HotelResultsPresenter hotelResultsPresenter, SheetState sheetState, InterfaceC84103o0 interfaceC84103o0, long j14, InterfaceC53449i1<C42759h> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, InterfaceC53449i1<Boolean> interfaceC53449i14, InterfaceC53449i1<Boolean> interfaceC53449i15) {
        this.$mapOffset = f14;
        this.this$0 = hotelResultsPresenter;
        this.$sheetState = sheetState;
        this.$scope = interfaceC84103o0;
        this.$delayDuration = j14;
        this.$bottomPadding$delegate = interfaceC53449i1;
        this.$updateCameraOnMapPaddingUpdate$delegate = interfaceC53449i12;
        this.$mergeDescendants$delegate = interfaceC53449i13;
        this.$isCardVisible$delegate = interfaceC53449i14;
        this.$updateCameraOnMapPaddingUpdateNext$delegate = interfaceC53449i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(SheetState sheetState, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, CameraMoveReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!HotelResultsPresenter.SplitViewContent$lambda$12(interfaceC53449i1) && reason == CameraMoveReason.USER && sheetState.getCurrentValue() != SheetValue.PartiallyExpanded) {
            HotelResultsPresenter.SplitViewContent$lambda$29(interfaceC53449i12, false);
            C84086k.m264625d(interfaceC84103o0, null, null, new HotelResultsPresenter$SplitViewContent$4$2$1$1$1$1(sheetState, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState, InterfaceC53449i1 interfaceC53449i1, long j14, boolean z14) {
        if (z14) {
            C84086k.m264625d(interfaceC84103o0, null, null, new HotelResultsPresenter$SplitViewContent$4$2$1$2$1$1(sheetState, interfaceC53449i1, null), 3, null);
        } else {
            C84086k.m264625d(interfaceC84103o0, null, null, new HotelResultsPresenter$SplitViewContent$4$2$1$2$1$2(j14, sheetState, interfaceC53449i1, null), 3, null);
        }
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
            C3049b.m12472S(-1725767271, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SplitViewContent.<anonymous>.<anonymous> (HotelResultsPresenter.kt:527)");
        }
        Modifier modifierM7352o = C1998d1.m7352o(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), null, 2, null), 0.0f, this.$mapOffset, 0.0f, 0.0f, 13, null);
        HotelResultsPresenter hotelResultsPresenter = this.this$0;
        final SheetState sheetState = this.$sheetState;
        final InterfaceC84103o0 interfaceC84103o0 = this.$scope;
        final long j14 = this.$delayDuration;
        InterfaceC53449i1<C42759h> interfaceC53449i1 = this.$bottomPadding$delegate;
        InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$updateCameraOnMapPaddingUpdate$delegate;
        InterfaceC53449i1<Boolean> interfaceC53449i13 = this.$mergeDescendants$delegate;
        final InterfaceC53449i1<Boolean> interfaceC53449i14 = this.$isCardVisible$delegate;
        final InterfaceC53449i1<Boolean> interfaceC53449i15 = this.$updateCameraOnMapPaddingUpdateNext$delegate;
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
        C42759h c42759hSplitViewContent$lambda$22 = HotelResultsPresenter.SplitViewContent$lambda$22(interfaceC53449i1);
        boolean zSplitViewContent$lambda$25 = HotelResultsPresenter.SplitViewContent$lambda$25(interfaceC53449i12);
        boolean zSplitViewContent$lambda$31 = HotelResultsPresenter.SplitViewContent$lambda$31(interfaceC53449i13);
        interfaceC3048a.mo12271u(-207059085);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(sheetState) | interfaceC3048a.mo12203Q(interfaceC84103o0);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.v1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HotelResultsPresenter$SplitViewContent$4$2.invoke$lambda$4$lambda$1$lambda$0(sheetState, interfaceC84103o0, interfaceC53449i14, interfaceC53449i15, (CameraMoveReason) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-207040409);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(sheetState) | interfaceC3048a.mo12286z(j14);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            Object obj = new Function1() { // from class: com.expedia.hotels.searchresults.w1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return HotelResultsPresenter$SplitViewContent$4$2.invoke$lambda$4$lambda$3$lambda$2(interfaceC84103o0, sheetState, interfaceC53449i14, j14, ((Boolean) obj2).booleanValue());
                }
            };
            interfaceC3048a.mo12187I(obj);
            objMo12199O2 = obj;
        }
        interfaceC3048a.mo12262r();
        hotelResultsPresenter.m279997SharedUIMapView602bfCM(c42759hSplitViewContent$lambda$22, zSplitViewContent$lambda$25, function1, zSplitViewContent$lambda$31, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
