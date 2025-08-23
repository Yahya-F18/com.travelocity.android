package yg2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jc2.C36490a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p685vy.PropertyOffersDamageAndIncidentalsQuery;
import p757xy.DamageAndIncidentals;
import rz2.C66903q;
import sy.PropertyContentSectionGroup;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import xg2.C82835d2;
import zz2.C89027h;

/* compiled from: PropertyDamageAndIncidental.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Luz2/d;", "Lvy/a$b;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luz2/d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yg2.f0 */
/* loaded from: classes19.dex */
public final class C85393f0 {
    /* renamed from: c */
    public static final void m268372c(@NotNull final AbstractC76863d<PropertyOffersDamageAndIncidentalsQuery.Data> result, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        DamageAndIncidentals damageAndIncidentals;
        DamageAndIncidentals.PropertyContentSectionGroup propertyContentSectionGroup;
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(788773385);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            modifier2 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(788773385, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyDamageAndIncidental (PropertyDamageAndIncidental.kt:21)");
            }
            if (result instanceof AbstractC76863d.Success) {
                PropertyOffersDamageAndIncidentalsQuery.Data data = (PropertyOffersDamageAndIncidentalsQuery.Data) ((AbstractC76863d.Success) result).mo240752a();
                if (data != null) {
                    PropertyOffersDamageAndIncidentalsQuery.PropertyOffers propertyOffers = data.getPropertyOffers();
                    PropertyContentSectionGroup propertyContentSectionGroup2 = (propertyOffers == null || (damageAndIncidentals = propertyOffers.getDamageAndIncidentals()) == null || (propertyContentSectionGroup = damageAndIncidentals.getPropertyContentSectionGroup()) == null) ? null : propertyContentSectionGroup.getPropertyContentSectionGroup();
                    interfaceC3048aMo12172C.mo12271u(-308543830);
                    if (propertyContentSectionGroup2 == null) {
                        C89027h.m279697d((InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T()), "PropertyDamageAndIncidental", "No Section Group data found", C41076s.m123584f(TuplesKt.m122991a("LoB", "Lodging")));
                        interfaceC3048aMo12172C.mo12262r();
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                        if (interfaceC53450i2Mo12181F != null) {
                            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yg2.d0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return C85393f0.m268373d(result, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C82835d2.m261508O0(C41062e.m123518e(TuplesKt.m122991a(propertyContentSectionGroup2, null)), modifier2, !C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())), false, null, null, null, false, interfaceC3048aMo12172C, i16 & 112, 248);
                }
            } else if (!(result instanceof AbstractC76863d.Error) && !(result instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: yg2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85393f0.m268374e(result, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m268373d(AbstractC76863d abstractC76863d, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268372c(abstractC76863d, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m268374e(AbstractC76863d abstractC76863d, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268372c(abstractC76863d, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
