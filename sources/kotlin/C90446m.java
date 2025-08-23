package kotlin;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import nd3.AbstractC54976y;
import org.jetbrains.annotations.NotNull;
import uh2.C75657s;

/* compiled from: SearchResultsToolbar.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\\\u0010\u0007\u001a\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00032\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00032\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "", "Lkotlin/ExtensionFunctionType;", "navigationContent", "mainContent", "actionsContent", "b", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: th2.m, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C90446m {
    /* renamed from: b */
    public static final void m228696b(@NotNull Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> navigationContent, @NotNull Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> mainContent, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function32;
        final Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function33;
        final Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function34;
        Intrinsics.checkNotNullParameter(navigationContent, "navigationContent");
        Intrinsics.checkNotNullParameter(mainContent, "mainContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-335942233);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(navigationContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(mainContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function32 = navigationContent;
            function33 = mainContent;
            function34 = function3;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-335942233, i15, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.SearchResultsToolbar (SearchResultsToolbar.kt:21)");
            }
            int i16 = i15 << 12;
            function32 = navigationContent;
            function33 = mainContent;
            function34 = function3;
            C72578g.m228670d(C3519q2.m15206a(Modifier.INSTANCE, "SearchFormEGDSTeamToolbar"), new AbstractC54976y.a(C75657s.m237049c(interfaceC3048aMo12172C, 0)), 0.0f, null, function32, function33, function34, interfaceC3048aMo12172C, (AbstractC54976y.a.f217507d << 3) | 6 | (57344 & i16) | (458752 & i16) | (i16 & 3670016), 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: th2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90446m.m228697c(function32, function33, function34, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m228697c(Function3 function3, Function3 function32, Function3 function33, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228696b(function3, function32, function33, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
