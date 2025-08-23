package ac2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expediagroup.egds.components.core.composables.C18461t0;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.lr2;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77032q;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: ShopWithPointsToggle.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aD\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lac2/b;", "data", "Lkotlin/Function1;", "Lmd0/lr2;", "Lkotlin/ParameterName;", "name", "points", "", "onPointsToggleChanged", "d", "(Landroidx/compose/ui/Modifier;Lac2/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ac2.g */
/* loaded from: classes19.dex */
public final class C0652g {
    /* renamed from: d */
    public static final void m2060d(Modifier modifier, @NotNull final ShopWithPointsToggleData data, @NotNull final Function1<? super lr2, Unit> onPointsToggleChanged, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onPointsToggleChanged, "onPointsToggleChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-873898919);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPointsToggleChanged) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-873898919, i16, -1, "com.eg.shareduicomponents.lodging.common.shopWithPointsToggle.ShopWithPointsToggle (ShopWithPointsToggle.kt:25)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            String label = data.getLabel();
            interfaceC3048aMo12172C.mo12271u(-1158545043);
            boolean zMo12203Q = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ac2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0652g.m2061e(onPointsToggleChanged, interfaceC74590vM234673a, data, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1158534312);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ac2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0652g.m2062f(data, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18461t0.m46410a(label, function1, C77028m.m241495c(modifierM7573h, (Function1) objMo12199O2), data.getChecked(), null, data.getEnabled(), null, interfaceC3048aMo12172C, 0, 80);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ac2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0652g.m2063g(modifier2, data, onPointsToggleChanged, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m2061e(Function1 function1, InterfaceC74590v interfaceC74590v, ShopWithPointsToggleData shopWithPointsToggleData, boolean z14) {
        if (z14) {
            function1.invoke(lr2.f195198h);
        } else {
            function1.invoke(lr2.f195197g);
        }
        C68042r.m213549l(interfaceC74590v, shopWithPointsToggleData.getAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m2062f(ShopWithPointsToggleData shopWithPointsToggleData, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(shopWithPointsToggleData.getLabel(), null, null, 6, null));
        C77035t.m241632d0(clearAndSetSemantics, shopWithPointsToggleData.getAccessibilityLabel());
        C77035t.m241656p0(clearAndSetSemantics, shopWithPointsToggleData.getChecked());
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241450f());
        C77035t.m241666u0(clearAndSetSemantics, ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS);
        if (!shopWithPointsToggleData.getEnabled()) {
            clearAndSetSemantics.mo241479b(C77032q.f312889a.m241556f(), Unit.f159932a);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m2063g(Modifier modifier, ShopWithPointsToggleData shopWithPointsToggleData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2060d(modifier, shopWithPointsToggleData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
