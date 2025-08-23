package xg2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.List;
import jc2.C36490a;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertySpacesQuery;
import rz2.C66903q;
import sy.PropertyContentSectionGroup;
import tz2.AbstractC74583o;
import uz2.AbstractC76863d;
import zz2.C89025f;

/* compiled from: PropertySpaces.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lqy/o$c;", "result", "", "b", "(Landroidx/compose/ui/Modifier;Luz2/d;Landroidx/compose/runtime/a;II)V", "Lsy/hh;", "d", "(Lsy/hh;)Lsy/hh;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xg2.t2 */
/* loaded from: classes19.dex */
public final class C82899t2 {
    /* renamed from: b */
    public static final void m261745b(final Modifier modifier, @NotNull final AbstractC76863d<PropertySpacesQuery.Data> result, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        PropertyContentSectionGroup propertyContentSectionGroup;
        List<PropertyContentSectionGroup.Section> listM220119i;
        PropertyContentSectionGroup propertyContentSectionGroup2;
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1280075457);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1280075457, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertySpaces (PropertySpaces.kt:28)");
            }
            if (result instanceof AbstractC76863d.Success) {
                PropertySpacesQuery.Data data = (PropertySpacesQuery.Data) ((AbstractC76863d.Success) result).mo240752a();
                if (data != null) {
                    PropertySpacesQuery.PropertySpaces propertySpaces = data.getPropertySpaces();
                    PropertyContentSectionGroup propertyContentSectionGroup3 = propertySpaces != null ? propertySpaces.getPropertyContentSectionGroup() : null;
                    interfaceC3048aMo12172C.mo12271u(1384601032);
                    if (propertyContentSectionGroup3 == null) {
                        C89025f.m279683f("PropertySpaces", "No Section Group data found", null, C41076s.m123584f(TuplesKt.m122991a("LoB", "Lodging")), interfaceC3048aMo12172C, 3126, 4);
                        interfaceC3048aMo12172C.mo12262r();
                        modifier2 = modifier;
                    } else {
                        interfaceC3048aMo12172C.mo12262r();
                        PropertySpacesQuery.Detailed detailed = data.getDetailed();
                        List listM123533t = C41063f.m123533t(TuplesKt.m122991a(m261747d(propertyContentSectionGroup3), detailed != null ? detailed.getPropertyContentSectionGroup() : null));
                        PropertySpacesQuery.Card card = data.getCard();
                        if (card != null && (propertyContentSectionGroup2 = card.getPropertyContentSectionGroup()) != null) {
                            listM123533t.add(TuplesKt.m122991a(propertyContentSectionGroup2, null));
                        }
                        PropertySpacesQuery.Card card2 = data.getCard();
                        int i18 = ((i16 << 3) & 112) | 3072;
                        modifier2 = modifier;
                        C82835d2.m261508O0(listM123533t, modifier2, !C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())), true, null, null, null, (card2 == null || (propertyContentSectionGroup = card2.getPropertyContentSectionGroup()) == null || (listM220119i = propertyContentSectionGroup.m220119i()) == null || !(listM220119i.isEmpty() ^ true)) ? false : true, interfaceC3048aMo12172C, i18, 112);
                    }
                } else {
                    modifier2 = modifier;
                }
            } else {
                modifier2 = modifier;
                if (!(result instanceof AbstractC76863d.Error) && !(result instanceof AbstractC76863d.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.s2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82899t2.m261746c(modifier, result, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m261746c(Modifier modifier, AbstractC76863d abstractC76863d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261745b(modifier, abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final PropertyContentSectionGroup m261747d(PropertyContentSectionGroup propertyContentSectionGroup) {
        return propertyContentSectionGroup.getImpressionAnalytics() == null ? PropertyContentSectionGroup.m220111b(propertyContentSectionGroup, null, null, null, null, null, new PropertyContentSectionGroup.ImpressionAnalytics1("ClientSideAnalytics", new ClientSideImpressionEventAnalytics("impression", "HOT.HIS.PropertySpaceDetails", "Property Space Details")), null, null, 223, null) : propertyContentSectionGroup;
    }
}
