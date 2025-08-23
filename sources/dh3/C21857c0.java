package dh3;

import a40.TravelContentTextQuery;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ug3.InterfaceC75622c;
import uz2.AbstractC76863d;
import yg3.InterfaceC85419a;
import zs2.C88507g;
import zs2.InterfaceC88504d;

/* compiled from: TravelContentHeroBanner.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lyg3/a$j;", CarsTestingTags.CHECKBOX_COMPONENT, "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lug3/c;", "", "onAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyg3/a$j;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "merchandising_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dh3.c0 */
/* loaded from: classes6.dex */
public final class C21857c0 {
    /* renamed from: c */
    public static final void m64177c(@NotNull final InterfaceC85419a.TravelContentHeroBanner component, Modifier modifier, @NotNull final Function1<? super InterfaceC75622c, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1838216522);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(component) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1838216522, i16, -1, "com.experiences.merchandising.ui.component.TravelContentHeroBanner (TravelContentHeroBanner.kt:13)");
            }
            AbstractC76863d<TravelContentTextQuery.Data> abstractC76863dM268415c = component.m268415c();
            boolean showButton = component.getShowButton();
            interfaceC3048aMo12172C.mo12271u(-1714477882);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: dh3.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21857c0.m64178d(onAction, (InterfaceC88504d) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C88507g.m278387c(abstractC76863dM268415c, modifier3, null, showButton, (Function1) objMo12199O, interfaceC3048aMo12172C, AbstractC76863d.f311893d | (i16 & 112), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dh3.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21857c0.m64179e(component, modifier2, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m64178d(Function1 function1, InterfaceC88504d heroBannerAction) {
        Intrinsics.checkNotNullParameter(heroBannerAction, "heroBannerAction");
        function1.invoke(new InterfaceC75622c.HeroBannerAction(heroBannerAction));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m64179e(InterfaceC85419a.TravelContentHeroBanner travelContentHeroBanner, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64177c(travelContentHeroBanner, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
