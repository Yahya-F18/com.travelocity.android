package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p60.TripsUIOption;
import p60.TripsUISelect;
import qr1.C62963h;
import sb3.IconData;
import sb3.Option;

/* compiled from: TripsUISelectInput.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lp60/a3;", "data", "Lkotlin/Function1;", "Lp60/o2;", "", "onDataChanged", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lp60/a3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yw2.u1 */
/* loaded from: classes2.dex */
public final class C86311u1 {
    /* renamed from: c */
    public static final void m270918c(@NotNull final Modifier modifier, @NotNull final TripsUISelect data, @NotNull final Function1<? super TripsUIOption, Unit> onDataChanged, InterfaceC3048a interfaceC3048a, final int i14) {
        Icon icon;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDataChanged, "onDataChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-39070135);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDataChanged) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-39070135, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripsUISelectInput (TripsUISelectInput.kt:19)");
            }
            interfaceC3048aMo12172C.mo12271u(1314626563);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            IconData iconData = null;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            List<TripsUISelect.Option> listM186087g = data.m186087g();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM186087g, 10));
            int i16 = 0;
            for (Object obj : listM186087g) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                arrayList.add(new Option(((TripsUISelect.Option) obj).getTripsUIOption().getLabel(), String.valueOf(i16)));
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12271u(1314632405);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Iterator<TripsUISelect.Option> it = data.m186087g().iterator();
                int i18 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i18 = -1;
                        break;
                    } else if (Intrinsics.m123810e(it.next().getTripsUIOption().getSelected(), Boolean.TRUE)) {
                        break;
                    } else {
                        i18++;
                    }
                }
                Option option = (Option) CollectionsKt.m123365x0(arrayList, i18);
                if (option == null) {
                    option = (Option) CollectionsKt.firstOrNull(arrayList);
                }
                objMo12199O2 = C53513x2.m167685f(option, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            TripsUISelect.Icon icon2 = data.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(1314639306);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            Integer num = numM195972m;
            String label = data.getLabel();
            if (num != null && num.intValue() != 0) {
                iconData = new IconData(num.intValue(), null, null, 6, null);
            }
            Option option2 = (Option) interfaceC53449i12.getValue();
            Boolean required = data.getRequired();
            boolean zBooleanValue = required != null ? required.booleanValue() : true;
            boolean z14 = !data.getDisabled();
            interfaceC3048aMo12172C.mo12271u(1314647919);
            boolean z15 = (i15 & 896) == 256;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: yw2.s1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C86311u1.m270919d(interfaceC53449i12, interfaceC53449i1, onDataChanged, (Option) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75354a.m236218b(arrayList, option2, (Function1) objMo12199O3, interfaceC53449i1, modifier, null, label, null, iconData, zBooleanValue, null, false, z14, null, interfaceC3048aMo12172C, ((i15 << 12) & 57344) | 3072 | (IconData.f272847d << 24), 0, 11424);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.t1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C86311u1.m270920e(modifier, data, onDataChanged, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m270919d(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        interfaceC53449i12.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m270920e(Modifier modifier, TripsUISelect tripsUISelect, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270918c(modifier, tripsUISelect, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
