package zg2;

import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.List;
import kotlin.C20486m1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p685vy.PropertyPriceSummaryQuery;
import sb3.EnumC68177b;

/* compiled from: ExperimentalGreatFindsBanner.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a)\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000e\u001a\u00020\r*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0011\u001a\u00020\b*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lvy/b$u;", "tnlFields", "", "g", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "", "heading", GrowthMobileProviderImpl.MESSAGE, PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "n", "(Ljava/util/List;)Z", Element.JSON_PROPERTY_KEY, "m", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.q */
/* loaded from: classes19.dex */
public final class C87299q {
    /* renamed from: f */
    public static final void m274262f(final Modifier modifier, final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-565078596);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-565078596, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.ExperimentalGreatFindsBanner (ExperimentalGreatFindsBanner.kt:41)");
            }
            if (str.length() == 0 && str2.length() == 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C87299q.m274266j(modifier, str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(2087530572);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zg2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87299q.m274267k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C20486m1.m59757z(C77028m.m241497e(modifier, true, (Function1) objMo12199O), str, str2, null, null, false, null, null, null, null, null, null, C2654u.m10476a(interfaceC3048aMo12172C, 0) ? "https://a.travel-assets.com/travel-assets-manager/pictogram-vrbo/dark__binoculars.png" : "https://a.travel-assets.com/travel-assets-manager/pictogram-vrbo/light__binoculars.png", null, null, null, null, EnumC68177b.f272714f, false, interfaceC3048a2, (i15 & 112) | 221184 | (i15 & 896), 12582912, 389064);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zg2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87299q.m274268l(modifier, str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final void m274263g(final Modifier modifier, final List<PropertyPriceSummaryQuery.TnlField> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1303290194);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1303290194, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.ExperimentalGreatFindsBanner (ExperimentalGreatFindsBanner.kt:26)");
            }
            if (!m274270n(list)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C87299q.m274264h(modifier, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            m274262f(C3519q2.m15206a(modifier, "ExperimentalGreatFindsBannerTestTag"), m274269m(list, "egtnl61090_bannerTitle"), m274269m(list, "egtnl61090_bannerText"), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zg2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87299q.m274265i(modifier, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m274264h(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274263g(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m274265i(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274263g(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m274266j(Modifier modifier, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274262f(modifier, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m274267k(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m274268l(Modifier modifier, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274262f(modifier, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final String m274269m(List<PropertyPriceSummaryQuery.TnlField> list, String str) {
        Object next;
        String value = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((PropertyPriceSummaryQuery.TnlField) next).getKey(), str)) {
                    break;
                }
            }
            PropertyPriceSummaryQuery.TnlField tnlField = (PropertyPriceSummaryQuery.TnlField) next;
            if (tnlField != null) {
                value = tnlField.getValue();
            }
        }
        return value == null ? "" : value;
    }

    /* renamed from: n */
    public static final boolean m274270n(List<PropertyPriceSummaryQuery.TnlField> list) {
        PropertyPriceSummaryQuery.TnlField tnlField;
        Object next;
        Object obj = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((PropertyPriceSummaryQuery.TnlField) next).getKey(), "egtnl61090_bannerTitle")) {
                    break;
                }
            }
            tnlField = (PropertyPriceSummaryQuery.TnlField) next;
        } else {
            tnlField = null;
        }
        if (tnlField == null) {
            return false;
        }
        Iterator<T> it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            if (Intrinsics.m123810e(((PropertyPriceSummaryQuery.TnlField) next2).getKey(), "egtnl61090_bannerText")) {
                obj = next2;
                break;
            }
        }
        return obj != null;
    }
}
