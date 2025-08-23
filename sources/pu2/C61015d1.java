package pu2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b50.TripsUITextAvatar;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsHeading;
import ge.EgdsStandardBadge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import k50.TripsUIEGClickstreamEvent;
import kb3.EnumC39133a;
import kotlin.C20475j;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C66040k;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m70.BookingSummaryInformationFragment;
import m70.TripsUIBookedByInfoFragment;
import m70.TripsUIBookingSummaryCTAFragment;
import m70.TripsUIBookingSummaryContentFragment;
import m70.TripsUIBookingSummarySuccessResponse;
import m70.TripsUICopyTextButtonFragment;
import m70.TripsUITravelDetailFragment;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import ot2.C58336b;
import p307i2.C33529t;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.EGDSStylizedTextFragment;
import pc3.EnumC59867a;
import qq1.C62931l;
import qr1.C62963h;
import rt2.C65978l;
import rz2.C66903q;
import t50.TripsUIButton;
import t50.TripsUITertiaryButton;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wt2.InterfaceC80868c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv2.C84037a;
import y40.TripsUICopyActionFragment;

/* compiled from: TripsBookingSummarySuccessComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a-\u0010\u0006\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u0018\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a3\u0010!\u001a\u00020\u00042\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0019\u0010%\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b%\u0010&\u001a5\u0010.\u001a\u00020\u00042\b\b\u0002\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/\u001a3\u00102\u001a\u00020\u00042\u000e\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u001e2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b2\u0010\"\u001a3\u00107\u001a\u00020\u00042\u000e\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u001e2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u00106\u001a\u000205H\u0003¢\u0006\u0004\b7\u00108\u001a\u001f\u0010;\u001a\u00020\u00042\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u001eH\u0007¢\u0006\u0004\b;\u0010<¨\u0006?²\u0006\u000e\u0010>\u001a\u00020=8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lm70/f0;", "tripsUIBookingSummarySuccessResponse", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "l0", "(Lm70/f0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lm70/a;", "bookingInformationFragment", "J", "(Lm70/a;Landroidx/compose/runtime/a;I)V", "Lm70/a$a;", "bookingInformation", "Lm70/m0;", "copyTextButtonFragment", "Lkotlin/Function0;", "onCopyButtonClick", "P", "(Lm70/a$a;Lm70/m0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "copyTextButton", "Ly40/n$c;", "toast", "onCopyHandled", "e0", "(Lm70/m0;Ly40/n$c;Lm70/a$a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lm70/u0;", "tripsBookingElements", "F", "(Lm70/u0;Landroidx/compose/runtime/a;I)V", "", "Lm70/r$e;", "tripBookingSummaryCTAs", "V", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lm70/g;", "tripsBookedByInfo", "C", "(Lm70/g;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "Lmd3/a;", "egdsTextStyle", "b0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lmd3/a;Landroidx/compose/runtime/a;II)V", "Lm70/r$a;", "tripsBookingSummaryQuickActions", "Y", "Lwr/h1;", "details", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "h0", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c$b;Landroidx/compose/runtime/a;II)V", "Lm70/r$b;", "additionalInformation", "S", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "", "isCopyButtonClicked", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pu2.d1 */
/* loaded from: classes2.dex */
public final class C61015d1 {

    /* compiled from: TripsBookingSummarySuccessComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu2.d1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f242787a;

        static {
            int[] iArr = new int[EnumC52076d.values().length];
            try {
                iArr[EnumC52076d.f208150g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f242787a = iArr;
        }
    }

    /* renamed from: C */
    public static final void m190585C(final TripsUIBookedByInfoFragment tripsUIBookedByInfoFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2076442212);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIBookedByInfoFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2076442212, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.BookedByView (TripsBookingSummarySuccessComponent.kt:434)");
            }
            interfaceC3048aMo12172C.mo12271u(252015750);
            if (tripsUIBookedByInfoFragment != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48240Q5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "TripsBookingSummaryBookedByBlock");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "TripsBookingSummaryBookedByAvatar");
                interfaceC3048aMo12172C.mo12271u(2032423911);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: pu2.c1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61015d1.m190586D((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O);
                TripsUITextAvatar tripsUITextAvatar = tripsUIBookedByInfoFragment.getGraphic().getTripsUIAvatar().getTripsUITextAvatar();
                String text = tripsUITextAvatar != null ? tripsUITextAvatar.getText() : null;
                if (text == null) {
                    text = "";
                }
                C18407a.m45697b(new AbstractC75423c.c(text), EnumC75422b.f305394j, modifierM241495c, false, interfaceC3048aMo12172C, 3120, 0);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                m190612b0(C3519q2.m15206a(companion, "TripsBookingSummaryBookedByUser"), tripsUIBookedByInfoFragment.getPrimary(), null, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 9) | 390, 0);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<String> listM146052c = tripsUIBookedByInfoFragment != null ? tripsUIBookedByInfoFragment.m146052c() : null;
            if (listM146052c != null) {
                Iterator<T> it = listM146052c.iterator();
                while (it.hasNext()) {
                    m190612b0(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), (String) it.next(), null, new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 9) | 384, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61015d1.m190587E(tripsUIBookedByInfoFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m190586D(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m190587E(TripsUIBookedByInfoFragment tripsUIBookedByInfoFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190585C(tripsUIBookedByInfoFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m190588F(final TripsUITravelDetailFragment tripsUITravelDetailFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ArrayList arrayList;
        int i16;
        List<TripsUITravelDetailFragment.FinalTravelDetail> listM146158a;
        TripsUITravelDetailFragment.Icon icon;
        Icon icon2;
        TripsUITravelDetailFragment.Icon icon3;
        Icon icon4;
        List<TripsUITravelDetailFragment.InitialTravelDetail> listM146160c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1523326170);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUITravelDetailFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1523326170, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.BookedEntityView (TripsBookingSummarySuccessComponent.kt:332)");
            }
            ArrayList arrayList2 = null;
            List<TripsUITravelDetailFragment.InitialTravelDetail> listM146160c2 = tripsUITravelDetailFragment != null ? tripsUITravelDetailFragment.m146160c() : null;
            if (listM146160c2 != null && !listM146160c2.isEmpty()) {
                List<TripsUITravelDetailFragment.FinalTravelDetail> listM146158a2 = tripsUITravelDetailFragment != null ? tripsUITravelDetailFragment.m146158a() : null;
                if (listM146158a2 != null && !listM146158a2.isEmpty()) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48184J5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TripsBookingSummaryBookedEntityView");
                    InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                    InterfaceC3070c.c cVarM12806i = companion2.m12806i();
                    C2008g c2008g = C2008g.f10113a;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7424e(), cVarM12806i, interfaceC3048aMo12172C, 54);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    interfaceC3048aMo12172C.mo12271u(-1012895856);
                    Modifier modifierM15206a2 = C3519q2.m15206a(companion, "TripsBookingSummaryInitialTravelDetailBlock");
                    interfaceC3048aMo12172C.mo12271u(-1325620238);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: pu2.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C61015d1.m190589G((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241497e = C77028m.m241497e(modifierM15206a2, true, (Function1) objMo12199O);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
                    Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    if (tripsUITravelDetailFragment == null || (listM146160c = tripsUITravelDetailFragment.m146160c()) == null) {
                        arrayList = null;
                    } else {
                        List<TripsUITravelDetailFragment.InitialTravelDetail> list = listM146160c;
                        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(((TripsUITravelDetailFragment.InitialTravelDetail) it.next()).getEGDSStylizedTextFragment());
                        }
                        arrayList = arrayList3;
                    }
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier modifierM15206a3 = C3519q2.m15206a(companion4, "TripsBookingSummaryInitialTravelDetailBlock");
                    InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
                    m190624h0(arrayList, modifierM15206a3, companion5.m12808k(), interfaceC3048aMo12172C, 432, 0);
                    interfaceC3048aMo12172C.mo12244l();
                    String id4 = (tripsUITravelDetailFragment == null || (icon3 = tripsUITravelDetailFragment.getIcon()) == null || (icon4 = icon3.getIcon()) == null) ? null : icon4.getId();
                    interfaceC3048aMo12172C.mo12271u(-1012876726);
                    Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1012877454);
                    if (numM195972m == null) {
                        String token = (tripsUITravelDetailFragment == null || (icon = tripsUITravelDetailFragment.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
                        numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1012871625);
                    interfaceC3048aMo12172C.mo12271u(-1012870527);
                    if (numM195972m != null) {
                        i16 = 48;
                        C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237977h, C3519q2.m15206a(C1998d1.m7352o(companion4, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TripsBookingSummaryBookedEntityIcon"), null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048aMo12172C, 48, 8);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    } else {
                        i16 = 48;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Unit unit = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM15206a4 = C3519q2.m15206a(companion4, "TripsBookingSummaryFinalTravelDetailBlock");
                    interfaceC3048aMo12172C.mo12271u(-1325578574);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: pu2.j0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C61015d1.m190590H((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241497e2 = C77028m.m241497e(modifierM15206a4, true, (Function1) objMo12199O2);
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), companion5.m12807j(), interfaceC3048aMo12172C, i16);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e2);
                    InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion6.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
                    C2044s c2044s2 = C2044s.f10280a;
                    if (tripsUITravelDetailFragment != null && (listM146158a = tripsUITravelDetailFragment.m146158a()) != null) {
                        List<TripsUITravelDetailFragment.FinalTravelDetail> list2 = listM146158a;
                        arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                        Iterator<T> it4 = list2.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(((TripsUITravelDetailFragment.FinalTravelDetail) it4.next()).getEGDSStylizedTextFragment());
                        }
                    }
                    m190624h0(arrayList2, C3519q2.m15206a(Modifier.INSTANCE, "TripsBookingSummaryFinalTravelDetailBlock"), InterfaceC3070c.INSTANCE.m12807j(), interfaceC3048aMo12172C, 432, 0);
                    interfaceC3048aMo12172C.mo12244l();
                    Unit unit2 = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61015d1.m190591I(tripsUITravelDetailFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m190589G(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m190590H(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m190591I(TripsUITravelDetailFragment tripsUITravelDetailFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190588F(tripsUITravelDetailFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m190592J(@NotNull final BookingSummaryInformationFragment bookingInformationFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUICopyTextButtonFragment tripsUICopyTextButtonFragment;
        TripsUICopyTextButtonFragment.Action action;
        TripsUICopyActionFragment tripsUICopyActionFragment;
        Intrinsics.checkNotNullParameter(bookingInformationFragment, "bookingInformationFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(875141214);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bookingInformationFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(875141214, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.BookingInfoComponent (TripsBookingSummarySuccessComponent.kt:213)");
            }
            interfaceC3048aMo12172C.mo12271u(-1784690470);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            TripsUICopyActionFragment.Toast toast = null;
            BookingSummaryInformationFragment.BookingInformation bookingInformation = bookingInformationFragment.getBookingInformation();
            BookingSummaryInformationFragment.CopyTextButton copyTextButton = bookingInformationFragment.getCopyTextButton();
            TripsUICopyTextButtonFragment tripsUICopyTextButtonFragment2 = copyTextButton != null ? copyTextButton.getTripsUICopyTextButtonFragment() : null;
            BookingSummaryInformationFragment.CopyTextButton copyTextButton2 = bookingInformationFragment.getCopyTextButton();
            if (copyTextButton2 != null && (tripsUICopyTextButtonFragment = copyTextButton2.getTripsUICopyTextButtonFragment()) != null && (action = tripsUICopyTextButtonFragment.getAction()) != null && (tripsUICopyActionFragment = action.getTripsUICopyActionFragment()) != null) {
                toast = tripsUICopyActionFragment.getToast();
            }
            if (bookingInformation != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsBookingSummaryBookingInfo");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                interfaceC3048aMo12172C.mo12271u(-1032801996);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: pu2.d0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61015d1.m190595M(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m190598P(bookingInformation, tripsUICopyTextButtonFragment2, (Function0) objMo12199O2, interfaceC3048aMo12172C, 384);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12271u(-1784667002);
                if (m190593K(interfaceC53449i1)) {
                    interfaceC3048aMo12172C.mo12271u(2118945910);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: pu2.e0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C61015d1.m190596N(interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m190618e0(tripsUICopyTextButtonFragment2, toast, bookingInformation, (Function0) objMo12199O3, interfaceC3048aMo12172C, 3072);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61015d1.m190597O(bookingInformationFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final boolean m190593K(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: L */
    public static final void m190594L(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: M */
    public static final Unit m190595M(InterfaceC53449i1 interfaceC53449i1) {
        m190594L(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m190596N(InterfaceC53449i1 interfaceC53449i1) {
        m190594L(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m190597O(BookingSummaryInformationFragment bookingSummaryInformationFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190592J(bookingSummaryInformationFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m190598P(@NotNull final BookingSummaryInformationFragment.BookingInformation bookingInformation, final TripsUICopyTextButtonFragment tripsUICopyTextButtonFragment, @NotNull final Function0<Unit> onCopyButtonClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        TripsUIButton.Icon icon;
        Icon icon2;
        TripsUICopyTextButtonFragment.Button button;
        TripsUITertiaryButton tripsUITertiaryButton;
        Intrinsics.checkNotNullParameter(bookingInformation, "bookingInformation");
        Intrinsics.checkNotNullParameter(onCopyButtonClick, "onCopyButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1965396308);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(bookingInformation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUICopyTextButtonFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCopyButtonClick) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1965396308, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.BookingInfoContent (TripsBookingSummarySuccessComponent.kt:247)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion3.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m190612b0(C3519q2.m15206a(companion2, "TripsBookingSummaryBookingInformationKey"), bookingInformation.getTripsBookingInformationFragment().getBookingInfoLabel(), null, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 9) | 390, 0);
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "TripsBookingSummaryBookingInformationValue");
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null);
            String value = bookingInformation.getTripsBookingInformationFragment().getValue();
            char[] charArray = bookingInformation.getTripsBookingInformationFragment().getValue().toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            m190612b0(modifierM7352o, value, ArraysKt___ArraysKt.m123284v0(charArray, " ", null, null, 0, null, null, 62, null), null, interfaceC3048aMo12172C, 0, 8);
            Unit unit = null;
            TripsUIButton tripsUIButton = (tripsUICopyTextButtonFragment == null || (button = tripsUICopyTextButtonFragment.getButton()) == null || (tripsUITertiaryButton = button.getTripsUITertiaryButton()) == null) ? null : tripsUITertiaryButton.getTripsUIButton();
            final String accessibility = tripsUIButton != null ? tripsUIButton.getAccessibility() : null;
            String token = (tripsUIButton == null || (icon = tripsUIButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(1177605164);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__copy_content;
            TripsUICopyTextButtonFragment.Button button2 = tripsUICopyTextButtonFragment != null ? tripsUICopyTextButtonFragment.getButton() : null;
            interfaceC3048aMo12172C.mo12271u(1177609337);
            if (button2 == null) {
                companion = companion2;
            } else {
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7563G(c2038p1.mo7513c(companion2, companion3.m12806i()), null, false, 3, null), "TripsBookingSummaryBookingInformationCopyButton");
                interfaceC3048aMo12172C.mo12271u(463557341);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibility);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: pu2.o0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61015d1.m190599Q(accessibility, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                companion = companion2;
                EGDSButtonKt.m45618g(new AbstractC82441k.Tertiary(EnumC82438h.f340255i, null, 2, null), onCopyButtonClick, C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O, 1, null), new AbstractC82436f.IconOnly(iIntValue, null, 2, null), null, null, false, false, false, null, interfaceC3048aMo12172C, ((i16 >> 3) & 112) | 6, 1008);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1177608421);
            if (unit == null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48168H5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61015d1.m190600R(bookingInformation, tripsUICopyTextButtonFragment, onCopyButtonClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m190599Q(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(str));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m190600R(BookingSummaryInformationFragment.BookingInformation bookingInformation, TripsUICopyTextButtonFragment tripsUICopyTextButtonFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190598P(bookingInformation, tripsUICopyTextButtonFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m190601S(final List<TripsUIBookingSummaryContentFragment.AdditionalInformation> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2089174353);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2089174353, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.BookingSummaryAdditionalInformation (TripsBookingSummarySuccessComponent.kt:580)");
            }
            if (list != null) {
                for (final TripsUIBookingSummaryContentFragment.AdditionalInformation additionalInformation : list) {
                    String text = additionalInformation.getText();
                    AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null);
                    int iM99605c = C33529t.INSTANCE.m99605c();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(483829175);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(additionalInformation);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: pu2.g0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C61015d1.m190602T(additionalInformation, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    C18465v0.m46468a(text, cVar, C3519q2.m15206a(C1998d1.m7352o(modifierM241498f, 0.0f, c18518c.m48240Q5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48264T5(interfaceC3048aMo12172C, i16), 5, null), "TripsBookingAdditionalInformation"), iM99605c, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 3072, 48);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61015d1.m190603U(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m190602T(TripsUIBookingSummaryContentFragment.AdditionalInformation additionalInformation, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(String.valueOf(additionalInformation.getAccessibility()), additionalInformation.getText()));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m190603U(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190601S(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01fd  */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.expediagroup.egds.tokens.c] */
    /* JADX WARN: Type inference failed for: r5v0, types: [cq1.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [cq1.z, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190604V(final java.util.List<m70.TripsUIBookingSummaryContentFragment.BookingSummaryCTA> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pu2.C61015d1.m190604V(java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: W */
    public static final Unit m190605W(TripsUIBookingSummaryCTAFragment tripsUIBookingSummaryCTAFragment, Function1 function1, InterfaceC74590v interfaceC74590v, C20475j c20475j, AbstractC74583o abstractC74583o, C20520z c20520z) {
        C61020g.m190665n(tripsUIBookingSummaryCTAFragment.getAction(), function1, interfaceC74590v, c20475j, abstractC74583o, c20520z);
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIBookingSummaryCTAFragment.getButton().getTripsUIButton().getClickAnalytics();
        C84037a.m264407d(interfaceC74590v, clickAnalytics != null ? clickAnalytics.getUisPrimeClientSideAnalytics() : null, null, null, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m190606X(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190604V(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m190607Y(final List<TripsUIBookingSummaryContentFragment.ActionCard> list, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        Object obj;
        int i15;
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1320664281);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 32 : 16;
        }
        int i17 = i16;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1320664281, i17, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.BookingSummaryQuickActionView (TripsBookingSummarySuccessComponent.kt:495)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1557872181);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            final AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            interfaceC3048aMo12172C.mo12271u(-1557867925);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            if (list != null) {
                Object obj2 = null;
                Modifier modifierM15206a = C3519q2.m15206a(C2042r0.m7555a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), EnumC2048t0.Min), "TripsBookingSummaryQuickActionBlock");
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48240Q5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i18)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(-186411488);
                for (final TripsUIBookingSummaryContentFragment.ActionCard actionCard : CollectionsKt.m123336i1(list, 3)) {
                    Icon icon = actionCard.getTripsUIBookingSummaryActionCardFragment().getGraphic().getIcon();
                    interfaceC3048aMo12172C.mo12271u(-186408247);
                    if (icon == null) {
                        i15 = i17;
                        obj = obj2;
                    } else {
                        Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7569d(InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, obj2), "TripsBookingSummaryQuickActionButton");
                        String primary = actionCard.getTripsUIBookingSummaryActionCardFragment().getPrimary();
                        String accessibility = actionCard.getTripsUIBookingSummaryActionCardFragment().getAccessibility();
                        interfaceC3048aMo12172C.mo12271u(58870884);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(actionCard) | ((i17 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(abstractC74583o) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12203Q(c20475j);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            Object obj3 = new Function0() { // from class: pu2.y0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C61015d1.m190608Z(actionCard, navAction, tracking, abstractC74583o, c20520z, c20475j);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(obj3);
                            objMo12199O = obj3;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        obj = obj2;
                        i15 = i17;
                        C65978l.m207039c(modifierM15206a2, primary, accessibility, icon, (Function0) objMo12199O, interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    obj2 = obj;
                    i17 = i15;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return C61015d1.m190610a0(list, navAction, i14, (InterfaceC3048a) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m190608Z(TripsUIBookingSummaryContentFragment.ActionCard actionCard, Function1 function1, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, C20520z c20520z, C20475j c20475j) {
        C61020g.m190667p(actionCard.getTripsUIBookingSummaryActionCardFragment().getAction(), function1, interfaceC74590v, abstractC74583o, c20520z, c20475j);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m190610a0(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190607Y(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190612b0(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, final java.lang.String r22, md3.AbstractC52073a r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pu2.C61015d1.m190612b0(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m190614c0(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(str, str2));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m190616d0(Modifier modifier, String str, String str2, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190612b0(modifier, str, str2, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m190618e0(final TripsUICopyTextButtonFragment tripsUICopyTextButtonFragment, final TripsUICopyActionFragment.Toast toast, @NotNull final BookingSummaryInformationFragment.BookingInformation bookingInformation, @NotNull final Function0<Unit> onCopyHandled, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUICopyTextButtonFragment.Action action;
        TripsUICopyActionFragment tripsUICopyActionFragment;
        TripsUICopyActionFragment.ClickstreamAnalytics clickstreamAnalytics;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        TripsUICopyTextButtonFragment.Action action2;
        TripsUICopyActionFragment tripsUICopyActionFragment2;
        TripsUICopyActionFragment.ClickstreamAnalytics clickstreamAnalytics2;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics2;
        TripsUIClickstreamAnalytics.ClickstreamEvent clickstreamEvent;
        Intrinsics.checkNotNullParameter(bookingInformation, "bookingInformation");
        Intrinsics.checkNotNullParameter(onCopyHandled, "onCopyHandled");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(296193914);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUICopyTextButtonFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(toast) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bookingInformation) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCopyHandled) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(296193914, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.HandleCopyButtonClick (TripsBookingSummarySuccessComponent.kt:294)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent = (tripsUICopyTextButtonFragment == null || (action2 = tripsUICopyTextButtonFragment.getAction()) == null || (tripsUICopyActionFragment2 = action2.getTripsUICopyActionFragment()) == null || (clickstreamAnalytics2 = tripsUICopyActionFragment2.getClickstreamAnalytics()) == null || (tripsUIClickstreamAnalytics2 = clickstreamAnalytics2.getTripsUIClickstreamAnalytics()) == null || (clickstreamEvent = tripsUIClickstreamAnalytics2.getClickstreamEvent()) == null) ? null : clickstreamEvent.getTripsUIEGClickstreamEvent();
            final String payload = (tripsUICopyTextButtonFragment == null || (action = tripsUICopyTextButtonFragment.getAction()) == null || (tripsUICopyActionFragment = action.getTripsUICopyActionFragment()) == null || (clickstreamAnalytics = tripsUICopyActionFragment.getClickstreamAnalytics()) == null || (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) == null) ? null : tripsUIClickstreamAnalytics.getPayload();
            TripsUICopyTextButtonFragment.Action action3 = tripsUICopyTextButtonFragment != null ? tripsUICopyTextButtonFragment.getAction() : null;
            interfaceC3048aMo12172C.mo12271u(-1892248321);
            if (action3 != null) {
                interfaceC3048aMo12172C.mo12271u(-1892247390);
                if (toast != null) {
                    C61020g.m190657f(bookingInformation.getTripsBookingInformationFragment().getValue(), null, toast.getTripsUIToast(), action3, interfaceC3048aMo12172C, 48);
                }
                interfaceC3048aMo12172C.mo12262r();
                onCopyHandled.invoke();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1892238414);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(tripsUIEGClickstreamEvent) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(payload);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pu2.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61015d1.m190620f0(tripsUIEGClickstreamEvent, tracking, payload);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61015d1.m190622g0(tripsUICopyTextButtonFragment, toast, bookingInformation, onCopyHandled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m190620f0(TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent, InterfaceC74590v interfaceC74590v, String str) {
        if (tripsUIEGClickstreamEvent != null) {
            interfaceC74590v.track(C61032m.m190684b(tripsUIEGClickstreamEvent), str);
        }
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m190622g0(TripsUICopyTextButtonFragment tripsUICopyTextButtonFragment, TripsUICopyActionFragment.Toast toast, BookingSummaryInformationFragment.BookingInformation bookingInformation, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190618e0(tripsUICopyTextButtonFragment, toast, bookingInformation, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0249  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190624h0(final java.util.List<p714wr.EGDSStylizedTextFragment> r25, androidx.compose.p019ui.Modifier r26, androidx.compose.p019ui.InterfaceC3070c.b r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pu2.C61015d1.m190624h0(java.util.List, androidx.compose.ui.Modifier, androidx.compose.ui.c$b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i0 */
    public static final Unit m190626i0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m190628j0(EGDSStylizedTextFragment eGDSStylizedTextFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(eGDSStylizedTextFragment.getAccessibility(), eGDSStylizedTextFragment.getText()));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m190630k0(List list, Modifier modifier, InterfaceC3070c.b bVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190624h0(list, modifier, bVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m190632l0(final TripsUIBookingSummarySuccessResponse tripsUIBookingSummarySuccessResponse, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        EnumC77615i enumC77615iM182572a;
        C18518c c18518c;
        int i15;
        TripsUIBookedByInfoFragment tripsUIBookedByInfoFragment;
        TripsUIBookingSummarySuccessResponse.ClickstreamImpressionAnalytics clickstreamImpressionAnalytics;
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(637864566);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripsUIBookingSummarySuccessResponse) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 32 : 16;
        }
        int i17 = i16;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(637864566, i17, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.TripsBookingSummarySuccessComponent (TripsBookingSummarySuccessComponent.kt:113)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = (tripsUIBookingSummarySuccessResponse == null || (clickstreamImpressionAnalytics = tripsUIBookingSummarySuccessResponse.getClickstreamImpressionAnalytics()) == null) ? null : clickstreamImpressionAnalytics.getTripsUIClickstreamAnalytics();
            final TripsUIClickstreamAnalytics.ClickstreamEvent clickstreamEvent = tripsUIClickstreamAnalytics != null ? tripsUIClickstreamAnalytics.getClickstreamEvent() : null;
            interfaceC3048aMo12172C.mo12271u(-227698294);
            if (clickstreamEvent != null) {
                interfaceC3048aMo12172C.mo12271u(850893601);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(clickstreamEvent) | interfaceC3048aMo12172C.mo12268t(tripsUIClickstreamAnalytics);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: pu2.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61015d1.m190642q0(tracking, clickstreamEvent, tripsUIClickstreamAnalytics);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7561E, 0.0f, c18518c2.m48240Q5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), "TripsBookingSummarySuccessComponent");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(502177436);
            if (tripsUIBookingSummarySuccessResponse != null) {
                TripsUIBookingSummarySuccessResponse.Badge badge = tripsUIBookingSummarySuccessResponse.getBadge();
                final EgdsStandardBadge egdsStandardBadge = badge != null ? badge.getEgdsStandardBadge() : null;
                interfaceC3048aMo12172C.mo12271u(502176947);
                if (egdsStandardBadge == null) {
                    c18518c = c18518c2;
                    i15 = i18;
                } else {
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c2.m48184J5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                    Modifier modifierM12843a = C3080h.m12843a(C3519q2.m15206a(companion, "TripsBookingSummaryBadge"), C2329e.m8720d(c18518c2.m48407m(interfaceC3048aMo12172C, i18)));
                    interfaceC3048aMo12172C.mo12271u(-816225251);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: pu2.m0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C61015d1.m190638o0(egdsStandardBadge, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241495c = C77028m.m241495c(modifierM12843a, (Function1) objMo12199O2);
                    String text = egdsStandardBadge.getText();
                    EnumC77608b enumC77608b = EnumC77608b.f316457k;
                    String theme = egdsStandardBadge.getTheme();
                    if (theme == null || (enumC77615iM182572a = C58336b.m182572a(theme)) == null) {
                        enumC77615iM182572a = EnumC77615i.f316550k;
                    }
                    c18518c = c18518c2;
                    i15 = i18;
                    C7810a.m32195a(new AbstractC77610d.Standard(enumC77615iM182572a, enumC77608b), modifierM241495c, text, null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e, 24);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(502213599);
                final TripsUIBookingSummaryContentFragment tripsUIBookingSummaryContentFragment = tripsUIBookingSummarySuccessResponse.getContent().getTripsUIBookingSummaryContentFragment();
                EgdsHeading egdsHeading = new EgdsHeading(tripsUIBookingSummaryContentFragment.getPrimary(), um0.f202304k);
                EnumC39133a enumC39133a = EnumC39133a.f151750h;
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48240Q5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 13, null), "TripsBookingSummaryPropertyHeading");
                interfaceC3048aMo12172C.mo12271u(-816186064);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(tripsUIBookingSummaryContentFragment);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: pu2.v0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61015d1.m190636n0(tripsUIBookingSummaryContentFragment, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62931l.m195906b(C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O3, 1, null), egdsHeading, enumC39133a, null, 0, interfaceC3048aMo12172C, 384, 24);
                List<TripsUIBookingSummaryContentFragment.Secondary> listM146131h = tripsUIBookingSummaryContentFragment.m146131h();
                interfaceC3048aMo12172C.mo12271u(502238583);
                if (listM146131h == null) {
                    tripsUIBookedByInfoFragment = null;
                } else {
                    for (final TripsUIBookingSummaryContentFragment.Secondary secondary : listM146131h) {
                        String text2 = secondary.getText();
                        AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null);
                        int iM99605c = C33529t.INSTANCE.m99605c();
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(-1139167328);
                        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(secondary);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: pu2.w0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C61015d1.m190634m0(secondary, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM241498f = C77028m.m241498f(companion4, false, (Function1) objMo12199O4, 1, null);
                        C18518c c18518c3 = C18518c.f60317a;
                        int i19 = C18518c.f60318b;
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        C18465v0.m46468a(text2, cVar, C3519q2.m15206a(C1998d1.m7352o(modifierM241498f, 0.0f, c18518c3.m48240Q5(interfaceC3048aMo12172C, i19), 0.0f, c18518c3.m48264T5(interfaceC3048aMo12172C, i19), 5, null), "TripsBookingSummaryDescription"), iM99605c, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 3072, 48);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                    }
                    tripsUIBookedByInfoFragment = null;
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                List<TripsUIBookingSummaryContentFragment.BookingSummaryInformation> listM146129f = tripsUIBookingSummaryContentFragment.m146129f();
                interfaceC3048aMo12172C.mo12271u(502269611);
                if (listM146129f != null) {
                    Iterator<T> it = listM146129f.iterator();
                    while (it.hasNext()) {
                        m190592J(((TripsUIBookingSummaryContentFragment.BookingSummaryInformation) it.next()).getBookingSummaryInformationFragment(), interfaceC3048aMo12172C, 0);
                    }
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                m190601S(tripsUIBookingSummaryContentFragment.m146125b(), interfaceC3048aMo12172C, 0);
                TripsUIBookingSummaryContentFragment.BookedByInfo bookedByInfo = tripsUIBookingSummaryContentFragment.getBookedByInfo();
                m190585C(bookedByInfo != null ? bookedByInfo.getTripsUIBookedByInfoFragment() : tripsUIBookedByInfoFragment, interfaceC3048aMo12172C, 0);
                int i24 = i17 & 112;
                m190607Y(tripsUIBookingSummaryContentFragment.m146124a(), navAction, interfaceC3048aMo12172C, i24);
                m190588F(tripsUIBookingSummaryContentFragment.getBookingElements().getTripsUITravelDetailFragment(), interfaceC3048aMo12172C, 0);
                m190604V(tripsUIBookingSummaryContentFragment.m146128e(), navAction, interfaceC3048aMo12172C, i24);
                Unit unit5 = Unit.f159932a;
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61015d1.m190640p0(tripsUIBookingSummarySuccessResponse, navAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m190634m0(TripsUIBookingSummaryContentFragment.Secondary secondary, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(String.valueOf(secondary.getAccessibility()), secondary.getText()));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m190636n0(TripsUIBookingSummaryContentFragment tripsUIBookingSummaryContentFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(tripsUIBookingSummaryContentFragment.getPrimary(), ""));
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m190638o0(EgdsStandardBadge egdsStandardBadge, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, C66040k.f265250a.m207186a(String.valueOf(egdsStandardBadge.getAccessibility()), String.valueOf(egdsStandardBadge.getText())));
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m190640p0(TripsUIBookingSummarySuccessResponse tripsUIBookingSummarySuccessResponse, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190632l0(tripsUIBookingSummarySuccessResponse, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m190642q0(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics.ClickstreamEvent clickstreamEvent, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C61032m.m190683a(clickstreamEvent.getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
        return Unit.f159932a;
    }
}
