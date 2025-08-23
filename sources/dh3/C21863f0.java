package dh3;

import a40.TravelContentTextQuery;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bt2.C7006d;
import bt2.EnumC7011i;
import bt2.InterfaceC7003a;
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

/* compiled from: TravelContentText.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lyg3/a$k;", CarsTestingTags.CHECKBOX_COMPONENT, "Lkotlin/Function1;", "Lug3/c;", "", "onAction", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyg3/a$k;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "merchandising_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dh3.f0 */
/* loaded from: classes6.dex */
public final class C21863f0 {
    /* renamed from: c */
    public static final void m64187c(@NotNull final InterfaceC85419a.TravelContentText component, @NotNull final Function1<? super InterfaceC75622c, Unit> onAction, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(265261543);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(component) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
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
                C3049b.m12472S(265261543, i16, -1, "com.experiences.merchandising.ui.component.TravelContentText (TravelContentText.kt:12)");
            }
            AbstractC76863d<TravelContentTextQuery.Data> abstractC76863dM268418b = component.m268418b();
            EnumC7011i style = component.getStyle();
            interfaceC3048aMo12172C.mo12271u(1074391899);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: dh3.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21863f0.m64188d(onAction, (InterfaceC7003a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C7006d.m29872c(abstractC76863dM268418b, style, modifier3, (Function1) objMo12199O, interfaceC3048aMo12172C, AbstractC76863d.f311893d | (i16 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dh3.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21863f0.m64189e(component, onAction, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m64188d(Function1 function1, InterfaceC7003a textAction) {
        Intrinsics.checkNotNullParameter(textAction, "textAction");
        function1.invoke(new InterfaceC75622c.TextAction(textAction));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m64189e(InterfaceC85419a.TravelContentText travelContentText, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64187c(travelContentText, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
