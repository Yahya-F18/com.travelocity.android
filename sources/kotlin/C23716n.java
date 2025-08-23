package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p244fn.DestinationGuideHeadingQuery;
import uz2.AbstractC76863d;

/* compiled from: WishListTitleComponent.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lfn/a$c;", "state", "Lkotlin/Function0;", "", "topBar", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dz1.n */
/* loaded from: classes18.dex */
public final class C23716n {
    /* renamed from: c */
    public static final void m69676c(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<DestinationGuideHeadingQuery.Data>> state, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> topBar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DestinationGuideHeadingQuery.DestinationHeading destinationHeading;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(topBar, "topBar");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(823553571);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(topBar) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(823553571, i15, -1, "com.eg.shareduicomponents.destination.wishlist.WishlistTitleComponent (WishListTitleComponent.kt:16)");
            }
            AbstractC76863d<DestinationGuideHeadingQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1087304983);
                DestinationGuideHeadingQuery.Data dataMo240752a = state.getValue().mo240752a();
                if (dataMo240752a == null || (destinationHeading = dataMo240752a.getDestinationHeading()) == null) {
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dz1.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C23716n.m69677d(state, topBar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                C23721s.m69686h(destinationHeading.getTitle(), topBar, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-1086957783);
                C90403v.m69693e(topBar, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-727812487);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1086860691);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: dz1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23716n.m69678e(state, topBar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m69677d(InterfaceC53426d3 interfaceC53426d3, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69676c(interfaceC53426d3, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m69678e(InterfaceC53426d3 interfaceC53426d3, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m69676c(interfaceC53426d3, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
