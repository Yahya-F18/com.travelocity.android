package jw2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import g60.TripsUIItemCardMenuItemMoveConnectedItem;
import g60.TripsUIMoveConnectedItemDialog;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68042r;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import za2.C86982b;

/* compiled from: TripsMenuMoveConnectedItem.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aR\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0018\u001a\u00020\u0015*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001c\u001a\u00020\u0015*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f²\u0006\u000e\u0010\u001e\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lg60/y;", "item", "Lkotlin/Function0;", "", "dismissMenu", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", "m", "(Lg60/y;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onClick", "h", "(Lg60/y;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lg60/m1$a;", "u", "(Lg60/y;)Lg60/m1$a;", "moveDialog", "Lke/l;", "t", "(Lg60/y;)Lke/l;", "closeAnalytics", "Lg60/y$b;", "s", "(Lg60/y$b;)Lke/l;", "analytics", "", "showDialog", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw2.w0 */
/* loaded from: classes2.dex */
public final class C38396w0 {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114837h(@org.jetbrains.annotations.NotNull final g60.TripsUIItemCardMenuItemMoveConnectedItem r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw2.C38396w0.m114837h(g60.y, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m114838i(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m114839j(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m114840k(TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114837h(tripsUIItemCardMenuItemMoveConnectedItem, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m114841l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m114842m(@NotNull final TripsUIItemCardMenuItemMoveConnectedItem item, @NotNull final Function0<Unit> dismissMenu, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem;
        final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(dismissMenu, "dismissMenu");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1568561350);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissMenu) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            tripsUIItemCardMenuItemMoveConnectedItem = item;
            function1 = onResult;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1568561350, i15, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.TripsMenuMoveConnectedItem (TripsMenuMoveConnectedItem.kt:43)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(953662057);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(953664337);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(item);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: jw2.p0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C38396w0.m114845p(tracking, item, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 & 14;
            m114837h(item, (Function0) objMo12199O2, interfaceC3048aMo12172C, i16, 0);
            if (m114843n(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(953673195);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(item) | ((i15 & 112) == 32);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: jw2.q0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38396w0.m114846q(tracking, item, dismissMenu, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i17 = i16 | ((i15 >> 3) & 112);
                tripsUIItemCardMenuItemMoveConnectedItem = item;
                function1 = onResult;
                C38347e1.m114727f(tripsUIItemCardMenuItemMoveConnectedItem, function1, (Function0) objMo12199O3, interfaceC3048aMo12172C, i17, 0);
            } else {
                tripsUIItemCardMenuItemMoveConnectedItem = item;
                function1 = onResult;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jw2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38396w0.m114847r(tripsUIItemCardMenuItemMoveConnectedItem, dismissMenu, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final boolean m114843n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m114844o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final Unit m114845p(InterfaceC74590v interfaceC74590v, TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem, InterfaceC53449i1 interfaceC53449i1) {
        C68042r.m213549l(interfaceC74590v, tripsUIItemCardMenuItemMoveConnectedItem.getAnalytics().getClientSideAnalytics());
        C68042r.m213549l(interfaceC74590v, m114848s(tripsUIItemCardMenuItemMoveConnectedItem.getDialog()));
        m114844o(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m114846q(InterfaceC74590v interfaceC74590v, TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem, Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        C68042r.m213549l(interfaceC74590v, m114849t(tripsUIItemCardMenuItemMoveConnectedItem));
        function0.invoke();
        m114844o(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m114847r(TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114842m(tripsUIItemCardMenuItemMoveConnectedItem, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final ClientSideAnalytics m114848s(TripsUIItemCardMenuItemMoveConnectedItem.Dialog dialog) {
        return C86982b.m272981b(dialog.getTripsUIMoveConnectedItemDialog().getDialog().getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics(), vr0.f205001h);
    }

    /* renamed from: t */
    public static final ClientSideAnalytics m114849t(TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem) {
        return m114850u(tripsUIItemCardMenuItemMoveConnectedItem).getTripsUIDialog().getCloseAnalytics().getClientSideAnalytics();
    }

    /* renamed from: u */
    public static final TripsUIMoveConnectedItemDialog.Dialog m114850u(TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem) {
        return tripsUIItemCardMenuItemMoveConnectedItem.getDialog().getTripsUIMoveConnectedItemDialog().getDialog();
    }
}
