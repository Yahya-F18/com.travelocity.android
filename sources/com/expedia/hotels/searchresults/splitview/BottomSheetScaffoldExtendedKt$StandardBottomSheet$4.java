package com.expedia.hotels.searchresults.splitview;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: BottomSheetScaffoldExtended.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BottomSheetScaffoldExtendedKt$StandardBottomSheet$4 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> $content;
    final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> $dragHandle;
    final /* synthetic */ InterfaceC84103o0 $scope;
    final /* synthetic */ boolean $sheetSwipeEnabled;
    final /* synthetic */ SheetState $state;

    /* JADX WARN: Multi-variable type inference failed */
    public BottomSheetScaffoldExtendedKt$StandardBottomSheet$4(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, SheetState sheetState, boolean z14, InterfaceC84103o0 interfaceC84103o0, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
        this.$dragHandle = function2;
        this.$state = sheetState;
        this.$sheetSwipeEnabled = z14;
        this.$scope = interfaceC84103o0;
        this.$content = function3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$5$lambda$4(final SheetState sheetState, boolean z14, final InterfaceC84103o0 interfaceC84103o0, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (sheetState.getSwipeableState$hotels_release().getAnchors$hotels_release().size() > 1 && z14) {
            SheetValue currentValue = sheetState.getCurrentValue();
            SheetValue sheetValue = SheetValue.PartiallyExpanded;
            if (currentValue == sheetValue) {
                if (sheetState.getSwipeableState$hotels_release().getConfirmValueChange$hotels_release().invoke(SheetValue.Expanded).booleanValue()) {
                    C77035t.m241657q(semantics, null, new Function0() { // from class: com.expedia.hotels.searchresults.splitview.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(BottomSheetScaffoldExtendedKt$StandardBottomSheet$4.invoke$lambda$7$lambda$5$lambda$4$lambda$3$lambda$0(interfaceC84103o0, sheetState));
                        }
                    }, 1, null);
                }
            } else if (sheetState.getSwipeableState$hotels_release().getConfirmValueChange$hotels_release().invoke(sheetValue).booleanValue()) {
                C77035t.m241635f(semantics, null, new Function0() { // from class: com.expedia.hotels.searchresults.splitview.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(BottomSheetScaffoldExtendedKt$StandardBottomSheet$4.invoke$lambda$7$lambda$5$lambda$4$lambda$3$lambda$1(interfaceC84103o0, sheetState));
                    }
                }, 1, null);
            }
            if (!sheetState.getSkipHiddenState()) {
                C77035t.m241651n(semantics, null, new Function0() { // from class: com.expedia.hotels.searchresults.splitview.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(BottomSheetScaffoldExtendedKt$StandardBottomSheet$4.invoke$lambda$7$lambda$5$lambda$4$lambda$3$lambda$2(interfaceC84103o0, sheetState));
                    }
                }, 1, null);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$7$lambda$5$lambda$4$lambda$3$lambda$0(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState) {
        C84086k.m264625d(interfaceC84103o0, null, null, new BottomSheetScaffoldExtendedKt$StandardBottomSheet$4$1$1$1$1$1$1(sheetState, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$7$lambda$5$lambda$4$lambda$3$lambda$1(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState) {
        C84086k.m264625d(interfaceC84103o0, null, null, new BottomSheetScaffoldExtendedKt$StandardBottomSheet$4$1$1$1$1$2$1(sheetState, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$7$lambda$5$lambda$4$lambda$3$lambda$2(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState) {
        C84086k.m264625d(interfaceC84103o0, null, null, new BottomSheetScaffoldExtendedKt$StandardBottomSheet$4$1$1$1$1$3$1(sheetState, null), 3, null);
        return true;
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
            C3049b.m12472S(532158912, i14, -1, "com.expedia.hotels.searchresults.splitview.StandardBottomSheet.<anonymous> (BottomSheetScaffoldExtended.kt:242)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
        Function2<InterfaceC3048a, Integer, Unit> function2 = this.$dragHandle;
        final SheetState sheetState = this.$state;
        final boolean z14 = this.$sheetSwipeEnabled;
        final InterfaceC84103o0 interfaceC84103o0 = this.$scope;
        Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.$content;
        C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048a.mo12271u(-147761259);
        if (function2 != null) {
            Modifier modifierMo7548c = c2044s.mo7548c(companion, companion2.m12804g());
            interfaceC3048a.mo12271u(-147755238);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(sheetState) | interfaceC3048a.mo12274v(z14) | interfaceC3048a.mo12203Q(interfaceC84103o0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.splitview.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BottomSheetScaffoldExtendedKt$StandardBottomSheet$4.invoke$lambda$7$lambda$5$lambda$4(sheetState, z14, interfaceC84103o0, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierMo7548c, true, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241497e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
        }
        interfaceC3048a.mo12262r();
        function3.invoke(c2044s, interfaceC3048a, 6);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
