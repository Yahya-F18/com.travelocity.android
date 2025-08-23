package com.expedia.cars.components;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2790p;
import androidx.compose.material.C2808s;
import androidx.compose.material.InterfaceC2785o;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarsTestingTags;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.FontWeight;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p813zj.UiFloatingActionButton;
import xb3.AbstractC82441k;

/* compiled from: SortAndFilterRevealButton.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, m122960d2 = {"Lzj/ad;", "action", "Lkotlin/Function0;", "", "openSortAndFilter", "SortAndFilterRevealButton", "(Lzj/ad;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "button", "Lxb3/k;", "buttonType", "onClick", "UiFloatingActionButton", "(Lzj/ad;Lxb3/k;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "SortAndFilterButton", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SortAndFilterRevealButtonKt {
    public static final void SortAndFilterButton(@NotNull final UiFloatingActionButton button, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1138172995);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(button) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1138172995, i15, -1, "com.expedia.cars.components.SortAndFilterButton (SortAndFilterRevealButton.kt:67)");
            }
            Modifier modifierM7563G = C2043r1.m7563G(C3519q2.m15206a(Modifier.INSTANCE, CarsTestingTags.sortAndFilterComponent), null, false, 3, null);
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48250S(interfaceC3048aMo12172C, C18518c.f60318b));
            int i16 = i15;
            C2790p c2790p = C2790p.f15262a;
            C18516a c18516a = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            boolean z14 = false;
            InterfaceC2785o interfaceC2785oM11100h = c2790p.m11100h(c18516a.m47839q2(interfaceC3048aMo12172C, i17), c18516a.m47891s2(interfaceC3048aMo12172C, i17), 0L, interfaceC3048aMo12172C, C2790p.f15273l << 9, 4);
            interfaceC3048aMo12172C.mo12271u(643539872);
            if ((i16 & 112) == 32) {
                z14 = true;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.re
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SortAndFilterRevealButtonKt.SortAndFilterButton$lambda$9$lambda$8(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2808s.m11167a((Function0) objMo12199O, modifierM7563G, false, null, null, roundedCornerShapeM8720d, null, interfaceC2785oM11100h, null, C76975c.m241308e(-277989325, true, new Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.SortAndFilterRevealButtonKt.SortAndFilterButton.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2035o1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a3, int i18) {
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    if ((i18 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-277989325, i18, -1, "com.expedia.cars.components.SortAndFilterButton.<anonymous> (SortAndFilterRevealButton.kt:78)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18516a c18516a2 = C18516a.f60310a;
                    int i19 = C18516a.f60311b;
                    Modifier modifierM6777c = C1882e.m6777c(companion, c18516a2.m47865r2(interfaceC3048a3, i19), C2329e.m8723g());
                    C18518c c18518c = C18518c.f60317a;
                    int i24 = C18518c.f60318b;
                    C18465v0.m46468a(String.valueOf(button.getBadge()), new AbstractC52073a.b(null, EnumC52075c.f208140k, C33519j.INSTANCE.m99525a(), null, 9, null), C2043r1.m7587v(modifierM6777c, c18518c.m48128C5(interfaceC3048a3, i24)), 0, 0, null, interfaceC3048a3, AbstractC52073a.b.f208126f << 3, 56);
                    C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48112A5(interfaceC3048a3, i24)), interfaceC3048a3, 0);
                    C2711a4.m10603b(String.valueOf(button.getPrimary()), null, c18516a2.m47891s2(interfaceC3048a3, i19), 0L, null, FontWeight.INSTANCE.m31075a(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a3, 196608, 0, 131034);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 805306416, 348);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.se
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SortAndFilterRevealButtonKt.SortAndFilterButton$lambda$10(button, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterButton$lambda$10(UiFloatingActionButton uiFloatingActionButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SortAndFilterButton(uiFloatingActionButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterButton$lambda$9$lambda$8(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    public static final void SortAndFilterRevealButton(@NotNull final UiFloatingActionButton action, @NotNull final Function0<Unit> openSortAndFilter, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(openSortAndFilter, "openSortAndFilter");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(261532464);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(action) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openSortAndFilter) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(261532464, i15, -1, "com.expedia.cars.components.SortAndFilterRevealButton (SortAndFilterRevealButton.kt:33)");
            }
            AbstractC82441k.b bVar = AbstractC82441k.b.f340271b;
            interfaceC3048aMo12172C.mo12271u(-113613213);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.te
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SortAndFilterRevealButtonKt.SortAndFilterRevealButton$lambda$1$lambda$0(openSortAndFilter);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            UiFloatingActionButton(action, bVar, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.ue
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SortAndFilterRevealButtonKt.SortAndFilterRevealButton$lambda$2(action, openSortAndFilter, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterRevealButton$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterRevealButton$lambda$2(UiFloatingActionButton uiFloatingActionButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SortAndFilterRevealButton(uiFloatingActionButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void UiFloatingActionButton(@org.jetbrains.annotations.NotNull final p813zj.UiFloatingActionButton r19, @org.jetbrains.annotations.NotNull xb3.AbstractC82441k r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.SortAndFilterRevealButtonKt.UiFloatingActionButton(zj.ad, xb3.k, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UiFloatingActionButton$lambda$6$lambda$5$lambda$4(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UiFloatingActionButton$lambda$7(UiFloatingActionButton uiFloatingActionButton, AbstractC82441k abstractC82441k, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        UiFloatingActionButton(uiFloatingActionButton, abstractC82441k, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
