package r62;

import android.content.res.Resources;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import r62.C63738n;
import za3.C87004d;

/* compiled from: FlightsCloseFullWidthBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/material/f2;", "modalBottomSheetState", "Lkotlin/Function0;", "", "flexibleContent", "onClose", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r62.n */
/* loaded from: classes19.dex */
public final class C63738n {

    /* compiled from: FlightsCloseFullWidthBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: r62.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f254293d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f254294e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f254295f;

        /* compiled from: FlightsCloseFullWidthBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: r62.n$a$a, reason: collision with other inner class name */
        public static final class C90095a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f254296d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90095a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                this.f254296d = function2;
            }

            /* renamed from: a */
            public final void m198361a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1985699326, i14, -1, "com.eg.shareduicomponents.flights.sheets.search.FlightsCloseFullWidthBottomSheet.<anonymous>.<anonymous> (FlightsCloseFullWidthBottomSheet.kt:30)");
                }
                this.f254296d.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m198361a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<Unit> function0, C2738f2 c2738f2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f254293d = function0;
            this.f254294e = c2738f2;
            this.f254295f = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m198358i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m198359k(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241645k(semantics);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m198360h(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-423474219, i14, -1, "com.eg.shareduicomponents.flights.sheets.search.FlightsCloseFullWidthBottomSheet.<anonymous> (FlightsCloseFullWidthBottomSheet.kt:28)");
            }
            String strM223057b = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-950415335);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f254293d);
            final Function0<Unit> function0 = this.f254293d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: r62.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63738n.a.m198358i(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            AbstractC7990d.b bVar = new AbstractC7990d.b((Function0) objMo12199O, strM223057b, true, C76975c.m241308e(1985699326, true, new C90095a(this.f254295f), interfaceC3048a, 54));
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-950411372);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: r62.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63738n.a.m198359k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C87004d.m273024e(bVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null), "FlightsCloseFullWidthBottomSheet"), this.f254294e, false, false, false, C63725a.f254240a.m198328a(), interfaceC3048a, 1597440 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 40);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m198360h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m198353c(@NotNull final C2738f2 modalBottomSheetState, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> flexibleContent, @NotNull final Function0<Unit> onClose, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modalBottomSheetState, "modalBottomSheetState");
        Intrinsics.checkNotNullParameter(flexibleContent, "flexibleContent");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1424474980);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(modalBottomSheetState) : interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flexibleContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1424474980, i15, -1, "com.eg.shareduicomponents.flights.sheets.search.FlightsCloseFullWidthBottomSheet (FlightsCloseFullWidthBottomSheet.kt:21)");
            }
            interfaceC3048aMo12172C.mo12271u(614370346);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: r62.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63738n.m198354d(onClose);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C9068b.m35798d(true, false, (Function0) objMo12199O, C76975c.m241308e(-423474219, true, new a(onClose, modalBottomSheetState, flexibleContent), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3078, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: r62.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63738n.m198355e(modalBottomSheetState, flexibleContent, onClose, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m198354d(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m198355e(C2738f2 c2738f2, Function2 function2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m198353c(c2738f2, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
