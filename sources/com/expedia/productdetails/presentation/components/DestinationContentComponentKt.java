package com.expedia.productdetails.presentation.components;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import db3.C21585p;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import ld3.C43635d;
import ld3.GridContext;
import p658v0.C76975c;

/* compiled from: DestinationContentComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a%\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Ll2/h;", "screenHeight", "Lkotlin/Function0;", "", "content", "SetCompositionLocals-kHDZbjc", "(FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "SetCompositionLocals", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DestinationContentComponentKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: SetCompositionLocals-kHDZbjc, reason: not valid java name */
    public static final void m280051SetCompositionLocalskHDZbjc(float f14, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final float f15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1424807381);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            f15 = f14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1424807381, i15, -1, "com.expedia.productdetails.presentation.components.SetCompositionLocals (DestinationContentComponent.kt:106)");
            }
            f15 = f14;
            C53482q.m167586b(new C53504v1[]{C21585p.m63428i().m167645d(new GridContext(3, 0, 0.0f, f15, 6, null)), C21585p.m63427h().m167645d(C43635d.m137068a(interfaceC3048aMo12172C, 0))}, C76975c.m241308e(1499576981, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.DestinationContentComponentKt$SetCompositionLocals$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1499576981, i16, -1, "com.expedia.productdetails.presentation.components.SetCompositionLocals.<anonymous> (DestinationContentComponent.kt:114)");
                    }
                    function2.invoke(interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.components.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DestinationContentComponentKt.SetCompositionLocals_kHDZbjc$lambda$0(f15, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetCompositionLocals_kHDZbjc$lambda$0(float f14, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m280051SetCompositionLocalskHDZbjc(f14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
