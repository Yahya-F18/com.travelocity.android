package com.expedia.packages.psr.sortAndFilter.compose;

import androidx.compose.foundation.C2654u;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.packages.psr.ViewType;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.C53512x1;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import p813zj.UiFloatingActionButton;
import pc3.EnumC59867a;
import qr1.C62963h;

/* compiled from: SortAndFilterButton.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001aY\u0010\f\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lzj/ad;", "action", "", "isMapEnabled", "Ln0/i1;", "Lcom/expedia/packages/psr/ViewType;", "screenState", "Lkotlin/Function0;", "", "openSortAndFilter", "onMapOpenClicked", "onMapCloseClicked", "SortAndFilterButton", "(Lzj/ad;ZLn0/i1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "button", "onClick", "UiFloatingActionButton", "(Lzj/ad;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "SortAndFilterFloatingButton", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SortAndFilterButtonKt {
    public static final void SortAndFilterButton(final UiFloatingActionButton uiFloatingActionButton, final boolean z14, @NotNull final InterfaceC53449i1<ViewType> screenState, @NotNull final Function0<Unit> openSortAndFilter, @NotNull final Function0<Unit> onMapOpenClicked, @NotNull final Function0<Unit> onMapCloseClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(openSortAndFilter, "openSortAndFilter");
        Intrinsics.checkNotNullParameter(onMapOpenClicked, "onMapOpenClicked");
        Intrinsics.checkNotNullParameter(onMapCloseClicked, "onMapCloseClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1026818305);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiFloatingActionButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(screenState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openSortAndFilter) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onMapOpenClicked) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onMapCloseClicked) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1026818305, i15, -1, "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterButton (SortAndFilterButton.kt:38)");
            }
            interfaceC3048aMo12172C.mo12271u(948011261);
            boolean z15 = ((i15 & 896) == 256) | ((57344 & i15) == 16384) | ((458752 & i15) == 131072);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.psr.sortAndFilter.compose.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SortAndFilterButtonKt.SortAndFilterButton$lambda$1$lambda$0(screenState, onMapOpenClicked, onMapCloseClicked);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (z14 && uiFloatingActionButton == null) {
                interfaceC3048aMo12172C.mo12271u(-676135942);
                UiFloatingActionButtonKt.MapOnlyPill(screenState.getValue() == ViewType.PSR, function0, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (z14 && uiFloatingActionButton != null) {
                interfaceC3048aMo12172C.mo12271u(-675940549);
                UiFloatingActionButtonKt.MapsAndFiltersPill(uiFloatingActionButton, screenState.getValue() == ViewType.PSR, openSortAndFilter, function0, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 896), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (z14 || uiFloatingActionButton == null) {
                interfaceC3048aMo12172C.mo12271u(-675532527);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-675656682);
                interfaceC3048aMo12172C.mo12271u(948037612);
                boolean z16 = (i15 & 7168) == 2048;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.packages.psr.sortAndFilter.compose.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SortAndFilterButtonKt.SortAndFilterButton$lambda$3$lambda$2(openSortAndFilter);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                UiFloatingActionButton(uiFloatingActionButton, (Function0) objMo12199O2, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.sortAndFilter.compose.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SortAndFilterButtonKt.SortAndFilterButton$lambda$4(uiFloatingActionButton, z14, screenState, openSortAndFilter, onMapOpenClicked, onMapCloseClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterButton$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, Function0 function0, Function0 function02) {
        Object value = interfaceC53449i1.getValue();
        ViewType viewType = ViewType.PSR;
        if (value == viewType) {
            function0.invoke();
            interfaceC53449i1.setValue(ViewType.MAP);
        } else {
            function02.invoke();
            interfaceC53449i1.setValue(viewType);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterButton$lambda$3$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterButton$lambda$4(UiFloatingActionButton uiFloatingActionButton, boolean z14, InterfaceC53449i1 interfaceC53449i1, Function0 function0, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SortAndFilterButton(uiFloatingActionButton, z14, interfaceC53449i1, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void SortAndFilterFloatingButton(@NotNull final UiFloatingActionButton button, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jM47708l2;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1441476720);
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
                C3049b.m12472S(-1441476720, i15, -1, "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterFloatingButton (SortAndFilterButton.kt:129)");
            }
            Modifier modifierM7563G = C2043r1.m7563G(C3519q2.m15206a(Modifier.INSTANCE, "SortAndFilterComponent"), null, false, 3, null);
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C71327f.m223050a(C18515R.dimen.button__floating__corner_radius, interfaceC3048aMo12172C, 0));
            int i16 = i15;
            C2790p c2790p = C2790p.f15262a;
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1850491680);
                jM47708l2 = C18516a.f60310a.m47651j(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1850493088);
                jM47708l2 = C18516a.f60310a.m47708l2(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            }
            boolean z14 = false;
            InterfaceC2785o interfaceC2785oM11100h = c2790p.m11100h(jM47708l2, C18516a.f60310a.m47813p2(interfaceC3048aMo12172C, C18516a.f60311b), 0L, interfaceC3048aMo12172C, C2790p.f15273l << 9, 4);
            interfaceC3048aMo12172C.mo12271u(1850517475);
            if ((i16 & 112) == 32) {
                z14 = true;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.psr.sortAndFilter.compose.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SortAndFilterButtonKt.SortAndFilterFloatingButton$lambda$11$lambda$10$lambda$9(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2808s.m11167a((Function0) objMo12199O, modifierM7563G, false, null, null, roundedCornerShapeM8720d, null, interfaceC2785oM11100h, null, C76975c.m241308e(-645690483, true, new Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterButtonKt$SortAndFilterFloatingButton$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2035o1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a3, int i17) {
                    Icon icon;
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    if ((i17 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-645690483, i17, -1, "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterFloatingButton.<anonymous>.<anonymous> (SortAndFilterButton.kt:142)");
                    }
                    UiFloatingActionButton.Icon icon2 = button.getIcon();
                    String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
                    interfaceC3048a3.mo12271u(-1789811101);
                    Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048a3, 0, 1) : null;
                    interfaceC3048a3.mo12262r();
                    int iIntValue = numM195972m != null ? numM195972m.intValue() : 0;
                    EnumC59867a enumC59867a = EnumC59867a.f237976g;
                    C18516a c18516a = C18516a.f60310a;
                    int i18 = C18516a.f60311b;
                    C18470y.m46503d(iIntValue, enumC59867a, null, null, c18516a.m47865r2(interfaceC3048a3, i18), interfaceC3048a3, 48, 12);
                    C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a3, 0)), interfaceC3048a3, 0);
                    C2711a4.m10603b(String.valueOf(button.getPrimary()), null, c18516a.m47813p2(interfaceC3048a3, i18), 0L, null, FontWeight.INSTANCE.m31075a(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a3, 196608, 0, 131034);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.sortAndFilter.compose.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SortAndFilterButtonKt.SortAndFilterFloatingButton$lambda$12(button, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterFloatingButton$lambda$11$lambda$10$lambda$9(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortAndFilterFloatingButton$lambda$12(UiFloatingActionButton uiFloatingActionButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SortAndFilterFloatingButton(uiFloatingActionButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void UiFloatingActionButton(@org.jetbrains.annotations.NotNull final p813zj.UiFloatingActionButton r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterButtonKt.UiFloatingActionButton(zj.ad, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UiFloatingActionButton$lambda$7$lambda$6$lambda$5(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UiFloatingActionButton$lambda$8(UiFloatingActionButton uiFloatingActionButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        UiFloatingActionButton(uiFloatingActionButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
