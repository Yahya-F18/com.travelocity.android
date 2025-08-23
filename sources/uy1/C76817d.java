package uy1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.C90437f0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ly1.C45622e0;
import org.jetbrains.annotations.NotNull;
import p244fn.DestinationGuideHeadingQuery;
import uz2.AbstractC76863d;

/* compiled from: DestinationHeroContainer.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Luz2/d;", "Lfn/a$c;", "result", "", "enableChoreography", "Lkotlin/Function1;", "", "", "onTravelGuideClick", "b", "(Luz2/d;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy1.d */
/* loaded from: classes18.dex */
public final class C76817d {
    /* renamed from: b */
    public static final void m240616b(@NotNull final AbstractC76863d<DestinationGuideHeadingQuery.Data> result, boolean z14, @NotNull final Function1<? super String, Unit> onTravelGuideClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(onTravelGuideClick, "onTravelGuideClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1240252010);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTravelGuideClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1240252010, i15, -1, "com.eg.shareduicomponents.destination.hero.DestinationHeroContainer (DestinationHeroContainer.kt:15)");
            }
            if (result instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(1623818259);
                interfaceC3048aMo12172C.mo12262r();
                z15 = z14;
            } else if (result instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1623857505);
                z15 = z14;
                C90437f0.m197478i(C76814a.f311674a.m240610a(), true, z15, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 54, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                z15 = z14;
                if (!(result instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(1022211670);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1624070165);
                DestinationGuideHeadingQuery.DestinationHeading destinationHeading = ((DestinationGuideHeadingQuery.Data) ((AbstractC76863d.Success) result).mo240752a()).getDestinationHeading();
                if (destinationHeading != null) {
                    C76828o.m240638j(C45622e0.m143755u1(destinationHeading), onTravelGuideClick, interfaceC3048aMo12172C, (i15 >> 3) & 112);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uy1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76817d.m240617c(result, z15, onTravelGuideClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m240617c(AbstractC76863d abstractC76863d, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240616b(abstractC76863d, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
