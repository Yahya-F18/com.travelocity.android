package ah2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.PropertyInfoContent;
import p497oy.PropertyInfoContentHeader;
import p497oy.PropertyInfoContentItems;
import p556qy.PropertySpacesOverviewQuery;
import p658v0.C76975c;
import rf2.C65381z;
import sy.PropertySummarySpaceOverview;
import uz2.AbstractC76863d;

/* compiled from: LodgingPropertySummarySpaceOverview.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\t\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lqy/n$b;", "state", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Luz2/d;Landroidx/compose/runtime/a;II)V", "Lsy/ip$b;", "i", "(Luz2/d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "data", "h", "(Lsy/ip$b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lsy/ip$a;", "", "n", "(Lsy/ip$a;)Ljava/lang/String;", "", "Loy/wc$b;", "o", "(Lsy/ip$a;)Ljava/util/List;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah2.d2 */
/* loaded from: classes19.dex */
public final class C0897d2 {

    /* compiled from: LodgingPropertySummarySpaceOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.d2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f4370d;

        public a(String str) {
            this.f4370d = str;
        }

        /* renamed from: a */
        public final void m2804a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-370908649, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummarySpaceOverviewContainer.<anonymous>.<anonymous> (LodgingPropertySummarySpaceOverview.kt:68)");
            }
            C65381z.m204557y(null, this.f4370d, null, interfaceC3048a, 0, 5);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2804a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertySummarySpaceOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.d2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PropertyInfoContentItems.Item> f4371d;

        public b(List<PropertyInfoContentItems.Item> list) {
            this.f4371d = list;
        }

        /* renamed from: a */
        public final void m2805a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2118555352, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummarySpaceOverviewContainer.<anonymous>.<anonymous> (LodgingPropertySummarySpaceOverview.kt:71)");
            }
            C65381z.m204523A(C65381z.m204531I(this.f4371d), 0, 0, 0, null, null, false, false, false, interfaceC3048a, 0, 510);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2805a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m2794f(final Modifier modifier, @NotNull final AbstractC76863d<PropertySpacesOverviewQuery.Data> state, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1004565218);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1004565218, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySpaceOverview (LodgingPropertySummarySpaceOverview.kt:28)");
            }
            if (state instanceof AbstractC76863d.Success) {
                m2796h(((PropertySpacesOverviewQuery.Data) ((AbstractC76863d.Success) state).mo240752a()).getPropertyInfo().getPropertySummarySpaceOverview().getSummary(), modifier, interfaceC3048aMo12172C, (i16 << 3) & 112);
            } else if (!(state instanceof AbstractC76863d.Loading) && !(state instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0897d2.m2795g(modifier, state, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m2795g(Modifier modifier, AbstractC76863d abstractC76863d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2794f(modifier, abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m2796h(final PropertySummarySpaceOverview.Summary summary, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1735706634);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(summary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1735706634, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummarySpaceOverviewContainer (LodgingPropertySummarySpaceOverview.kt:55)");
            }
            if (summary == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.z1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C0897d2.m2799k(summary, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            PropertySummarySpaceOverview.SpaceOverview spaceOverview = summary.getSpaceOverview();
            String strM2802n = spaceOverview != null ? m2802n(spaceOverview) : null;
            PropertySummarySpaceOverview.SpaceOverview spaceOverview2 = summary.getSpaceOverview();
            List<PropertyInfoContentItems.Item> listM2803o = spaceOverview2 != null ? m2803o(spaceOverview2) : null;
            List<PropertyInfoContentItems.Item> list = listM2803o;
            if (list == null || list.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ah2.a2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C0897d2.m2800l(summary, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C65381z.m204555w(C76975c.m241308e(-370908649, true, new a(strM2802n), interfaceC3048aMo12172C, 54), C76975c.m241308e(2118555352, true, new b(listM2803o), interfaceC3048aMo12172C, 54), C0909g.f4431a.m2829a(), "propertySummarySpaceOverview", null, interfaceC3048aMo12172C, 3510, 16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: ah2.b2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0897d2.m2801m(summary, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final void m2797i(@NotNull final AbstractC76863d<PropertySummarySpaceOverview.Summary> state, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1295061897);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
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
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1295061897, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummarySpaceOverviewContainer (LodgingPropertySummarySpaceOverview.kt:43)");
            }
            if (state instanceof AbstractC76863d.Success) {
                m2796h((PropertySummarySpaceOverview.Summary) ((AbstractC76863d.Success) state).mo240752a(), modifier, interfaceC3048aMo12172C, i16 & 112);
            } else if (!(state instanceof AbstractC76863d.Loading) && !(state instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.c2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0897d2.m2798j(state, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m2798j(AbstractC76863d abstractC76863d, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2797i(abstractC76863d, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m2799k(PropertySummarySpaceOverview.Summary summary, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2796h(summary, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m2800l(PropertySummarySpaceOverview.Summary summary, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2796h(summary, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m2801m(PropertySummarySpaceOverview.Summary summary, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m2796h(summary, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final String m2802n(PropertySummarySpaceOverview.SpaceOverview spaceOverview) {
        PropertyInfoContentHeader propertyInfoContentHeader;
        PropertyInfoContent.Header header = spaceOverview.getPropertyInfoContent().getHeader();
        if (header == null || (propertyInfoContentHeader = header.getPropertyInfoContentHeader()) == null) {
            return null;
        }
        return propertyInfoContentHeader.getText();
    }

    /* renamed from: o */
    public static final List<PropertyInfoContentItems.Item> m2803o(PropertySummarySpaceOverview.SpaceOverview spaceOverview) {
        return spaceOverview.getPropertyInfoContent().getPropertyInfoContentItems().m184360b();
    }
}
