package com.expedia.shoppingnavigation.presentation;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import sb3.EnumC68193r;

/* compiled from: ShoppingScaffold.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/shoppingnavigation/presentation/ShoppingAppState;", "appState", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f1;", "", "content", "ShoppingScaffold", "(Lcom/expedia/shoppingnavigation/presentation/ShoppingAppState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "shopping-navigation_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ShoppingScaffoldKt {
    public static final void ShoppingScaffold(@NotNull final ShoppingAppState appState, @NotNull final Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(appState, "appState");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(592021033);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(appState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(592021033, i15, -1, "com.expedia.shoppingnavigation.presentation.ShoppingScaffold (ShoppingScaffold.kt:18)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C1995c2.m7304b(Modifier.INSTANCE), null, null, null, C76975c.m241308e(-396216030, true, new Function3<C2749h3, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.shoppingnavigation.presentation.ShoppingScaffoldKt.ShoppingScaffold.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(c2749h3, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(C2749h3 it, InterfaceC3048a interfaceC3048a3, int i16) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if ((i16 & 17) == 16 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-396216030, i16, -1, "com.expedia.shoppingnavigation.presentation.ShoppingScaffold.<anonymous> (ShoppingScaffold.kt:24)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C42759h c42759hM134760k = C42759h.m134760k(appState.m280067getSnackbarBottomMarginD9Ej5fM());
                    if (Float.isNaN(c42759hM134760k.m134769v())) {
                        c42759hM134760k = null;
                    }
                    Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(0), 7, null);
                    ShoppingAppState shoppingAppState = appState;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, modifierM7352o);
                    InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                    if (interfaceC3048a3.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a3.mo12250n();
                    if (interfaceC3048a3.getInserting()) {
                        interfaceC3048a3.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a3.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a3);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    C18467w0.m46480b(null, shoppingAppState.getSnackbarHostState(), EnumC68193r.f272843e, interfaceC3048a3, 384, 1);
                    interfaceC3048a3.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-763751321, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.shoppingnavigation.presentation.ShoppingScaffoldKt.ShoppingScaffold.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a3, int i16) {
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    if ((i16 & 6) == 0) {
                        i16 |= interfaceC3048a3.mo12268t(padding) ? 4 : 2;
                    }
                    if ((i16 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-763751321, i16, -1, "com.expedia.shoppingnavigation.presentation.ShoppingScaffold.<anonymous> (ShoppingScaffold.kt:32)");
                    }
                    content.invoke(padding, interfaceC3048a3, Integer.valueOf(i16 & 14));
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048a2, 24576, 12582912, 131054);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.shoppingnavigation.presentation.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShoppingScaffoldKt.ShoppingScaffold$lambda$0(appState, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShoppingScaffold$lambda$0(ShoppingAppState shoppingAppState, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShoppingScaffold(shoppingAppState, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
