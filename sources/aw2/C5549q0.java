package aw2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub0.TripsItemsGroup;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: TripsItemGroup.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u0013\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0015*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u0005*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001f\u001a\u00020\u001c*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u001a\u0010\"\u001a\u0004\u0018\u00010\u0005*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0018\u0010&\u001a\u00020#*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lub0/a;", "tripsItemsGroupFragment", "", "o", "(Lub0/a;Landroidx/compose/runtime/a;I)V", "", "heading", "k", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", C20312i.f69494e, "m", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lub0/a$b;", "button", "Lub0/a$c;", "buttonAction", "Lwt2/b;", "navigator", "g", "(Lub0/a$b;Lub0/a$c;Lwt2/b;Landroidx/compose/runtime/a;II)V", "Lke/n;", "s", "(Lub0/a;)Lke/n;", "clientSideImpressionEventAnalytics", "t", "(Lub0/a$b;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "Lke/l;", "r", "(Lub0/a$c;)Lke/l;", "analytics", "q", "(Lub0/a$c;)Ljava/lang/String;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lxb3/k;", "u", "(Lub0/a$b;)Lxb3/k;", "type", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.q0 */
/* loaded from: classes2.dex */
public final class C5549q0 {
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0169  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25469g(final ub0.TripsItemsGroup.Button r22, final ub0.TripsItemsGroup.ButtonAction r23, wt2.InterfaceC80867b r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5549q0.m25469g(ub0.a$b, ub0.a$c, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m25470h(InterfaceC74590v interfaceC74590v, TripsItemsGroup.ButtonAction buttonAction, InterfaceC80867b interfaceC80867b) {
        C68042r.m213549l(interfaceC74590v, m25480r(buttonAction));
        interfaceC80867b.navigate(C80871f.m255877h(buttonAction.getUiLinkAction()));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m25471i(TripsItemsGroup.Button button, TripsItemsGroup.ButtonAction buttonAction, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25469g(button, buttonAction, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m25472j(TripsItemsGroup.ButtonAction buttonAction, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String strM25479q = m25479q(buttonAction);
        if (strM25479q == null) {
            strM25479q = "";
        }
        C77035t.m241632d0(semantics, strM25479q);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m25473k(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(403156452);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(403156452, i15, -1, "com.eg.shareduicomponents.trips.tripItems.Heading (TripsItemGroup.kt:63)");
            }
            if (StringsKt.m130339n0(str)) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(null, new EGDSTypographyAttributes(str, null, true, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0, 42, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5549q0.m25474l(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m25474l(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25473k(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m25475m(final List<String> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1137875979);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1137875979, i15, -1, "com.eg.shareduicomponents.trips.tripItems.Messages (TripsItemGroup.kt:76)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-124742015);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5549q0.m25476n(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m25476n(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25475m(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m25477o(@NotNull final TripsItemsGroup tripsItemsGroupFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsItemsGroupFragment, "tripsItemsGroupFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(723800976);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsItemsGroupFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(723800976, i15, -1, "com.eg.shareduicomponents.trips.tripItems.TripsItemGroup (TripsItemGroup.kt:39)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsItemsSection");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM25481s = m25481s(tripsItemsGroupFragment);
            interfaceC3048aMo12172C.mo12271u(1921073822);
            if (clientSideImpressionEventAnalyticsM25481s != null) {
                InterfaceC74590v.a.m234672f(C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())), clientSideImpressionEventAnalyticsM25481s.getReferrerId(), clientSideImpressionEventAnalyticsM25481s.getLinkName(), clientSideImpressionEventAnalyticsM25481s.getEvent(), null, 8, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            String heading = tripsItemsGroupFragment.getHeading();
            if (heading == null) {
                heading = "";
            }
            m25473k(heading, interfaceC3048aMo12172C, 0);
            List<String> listM236399e = tripsItemsGroupFragment.m236399e();
            if (listM236399e == null) {
                listM236399e = C41063f.m123527n();
            }
            m25475m(listM236399e, interfaceC3048aMo12172C, 0);
            m25469g(tripsItemsGroupFragment.getButton(), tripsItemsGroupFragment.getButtonAction(), null, interfaceC3048aMo12172C, 0, 4);
            List<TripsItemsGroup.Section> listM236400f = tripsItemsGroupFragment.m236400f();
            interfaceC3048aMo12172C.mo12271u(1921089269);
            if (listM236400f != null) {
                List<TripsItemsGroup.Section> list = listM236400f;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C5561t0.m25545c(((TripsItemsGroup.Section) it.next()).getTripsItemsSection(), interfaceC3048aMo12172C, 0);
                    arrayList.add(Unit.f159932a);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5549q0.m25478p(tripsItemsGroupFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m25478p(TripsItemsGroup tripsItemsGroup, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25477o(tripsItemsGroup, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final String m25479q(TripsItemsGroup.ButtonAction buttonAction) {
        return buttonAction.getUiLinkAction().getAccessibility();
    }

    /* renamed from: r */
    public static final ClientSideAnalytics m25480r(TripsItemsGroup.ButtonAction buttonAction) {
        return buttonAction.getUiLinkAction().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: s */
    public static final ClientSideImpressionEventAnalytics m25481s(TripsItemsGroup tripsItemsGroup) {
        TripsItemsGroup.Analytics analytics = tripsItemsGroup.getAnalytics();
        if (analytics != null) {
            return analytics.getClientSideImpressionEventAnalytics();
        }
        return null;
    }

    /* renamed from: t */
    public static final String m25482t(TripsItemsGroup.Button button) {
        return button.getTripsUIButton().getPrimary();
    }

    /* renamed from: u */
    public static final AbstractC82441k m25483u(TripsItemsGroup.Button button) {
        String str = button.get__typename();
        return Intrinsics.m123810e(str, "TripsUIPrimaryButton") ? new AbstractC82441k.Primary(EnumC82438h.f340253g) : Intrinsics.m123810e(str, "TripsUITertiaryButton") ? new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null) : new AbstractC82441k.Secondary(EnumC82438h.f340253g);
    }
}
