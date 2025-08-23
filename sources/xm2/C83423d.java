package xm2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p214em.ShoppingProductContentSectionGroup;
import sl2.AbstractC69301z;
import sl2.C69291v1;
import yn2.C85786j;
import yn2.C85788l;

/* compiled from: ProductPolicies.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lem/y1;", "shoppingProductContentSectionGroup", "Lkotlin/Function1;", "", "", "onActionInvoked", "d", "(Landroidx/compose/ui/Modifier;Lem/y1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xm2.d */
/* loaded from: classes2.dex */
public final class C83423d {
    /* renamed from: d */
    public static final void m262950d(Modifier modifier, final ShoppingProductContentSectionGroup shoppingProductContentSectionGroup, Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function1<? super String, Unit> function12;
        final Function1<? super String, Unit> function13;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1510174909);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(shoppingProductContentSectionGroup) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function13 = function1;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-680565022);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: xm2.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C83423d.m262951e((String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function12 = (Function1) objMo12199O;
            } else {
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1510174909, i16, -1, "com.eg.shareduicomponents.product.policies.ProductPolicies (ProductPolicies.kt:22)");
            }
            if (shoppingProductContentSectionGroup != null) {
                Modifier modifierM15206a = C3519q2.m15206a(modifier3, "policies");
                C85786j c85786jM269369b = C85788l.m269369b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-613787500);
                boolean z14 = (i16 & 896) == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: xm2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C83423d.m262952f(function12, (AbstractC69301z) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C69291v1.m216438L(modifierM15206a, shoppingProductContentSectionGroup, null, c85786jM269369b, (Function1) objMo12199O2, interfaceC3048aMo12172C, 384, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function13 = function12;
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xm2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83423d.m262953g(modifier2, shoppingProductContentSectionGroup, function13, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m262951e(String str) {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m262952f(Function1 function1, AbstractC69301z interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof AbstractC69301z.OnActionInvoked) {
            function1.invoke(((AbstractC69301z.OnActionInvoked) interaction).getAction());
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m262953g(Modifier modifier, ShoppingProductContentSectionGroup shoppingProductContentSectionGroup, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m262950d(modifier, shoppingProductContentSectionGroup, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
