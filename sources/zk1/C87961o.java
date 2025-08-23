package zk1;

import android.content.res.Resources;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18454s;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import hm1.C32392d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import p002a0.C0009e;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsAdditionalInfoFragment;
import p714wr.FlightsConnectionInformationFragment;
import p714wr.FlightsJourneySectionFragment;
import p714wr.FlightsToggle;
import p714wr.JourneyConnectionFragment;
import re.BookingServicingFlightJourneyDetailsFragment;
import re.BookingServicingFlightLegDetailsFragment;
import re.BookingServicingJourneyDetailsExpandableFragment;
import rz2.C66903q;
import s72.C68042r;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;
import z42.C86806h0;

/* compiled from: BookingServicingFlightLegDetails.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\u00042\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0017²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lre/o5;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "h", "(Lre/o5;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lre/o5$c;", "expandoSection", "n", "(Lre/o5$c;Landroidx/compose/runtime/a;I)V", "", "Lre/h5$d;", "journeySections", "l", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lwr/j3;", "information", "t", "(Lwr/j3;Landroidx/compose/runtime/a;I)V", "", "isFocused", "showExpanded", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zk1.o */
/* loaded from: classes18.dex */
public final class C87961o {

    /* compiled from: BookingServicingFlightLegDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingcancel.BookingServicingFlightLegDetailsKt$FlightLegDetailsExpandoLinkSection$1$1", m123675f = "BookingServicingFlightLegDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zk1.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f364029d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingFlightLegDetailsFragment.FlightsDetailedJourneyInformation f364030e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f364031f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingFlightLegDetailsFragment.FlightsDetailedJourneyInformation flightsDetailedJourneyInformation, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f364030e = flightsDetailedJourneyInformation;
            this.f364031f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f364030e, this.f364031f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f364029d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingJourneyDetailsExpandableFragment.DisplayAnalytic> listM202457c = this.f364030e.getBookingServicingJourneyDetailsExpandableFragment().m202457c();
            if (listM202457c != null) {
                InterfaceC74590v interfaceC74590v = this.f364031f;
                Iterator<T> it = listM202457c.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, C32392d.m95936b(((BookingServicingJourneyDetailsExpandableFragment.DisplayAnalytic) it.next()).getFlightsClientSideAnalyticsFragment()));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingFlightLegDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zk1.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingFlightLegDetailsFragment.FlightsDetailedJourneyInformation f364032d;

        public b(BookingServicingFlightLegDetailsFragment.FlightsDetailedJourneyInformation flightsDetailedJourneyInformation) {
            this.f364032d = flightsDetailedJourneyInformation;
        }

        /* renamed from: a */
        public final void m276690a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1735063372, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingcancel.FlightLegDetailsExpandoLinkSection.<anonymous>.<anonymous> (BookingServicingFlightLegDetails.kt:138)");
            }
            C87961o.m276679l(this.f364032d.getBookingServicingJourneyDetailsExpandableFragment().getFlightJourneyDetails().getBookingServicingFlightJourneyDetailsFragment().m200651c(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m276690a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m276675h(@org.jetbrains.annotations.NotNull final re.BookingServicingFlightLegDetailsFragment r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zk1.C87961o.m276675h(re.o5, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m276676i(BookingServicingFlightLegDetailsFragment bookingServicingFlightLegDetailsFragment, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, bookingServicingFlightLegDetailsFragment.getOriginAndDestination() + " \n " + bookingServicingFlightLegDetailsFragment.getOriginAndDestinationAccessibilityMessage());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m276677j(BookingServicingFlightLegDetailsFragment bookingServicingFlightLegDetailsFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, bookingServicingFlightLegDetailsFragment.getDepartureTimeAccessibilityMessage());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m276678k(BookingServicingFlightLegDetailsFragment bookingServicingFlightLegDetailsFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m276675h(bookingServicingFlightLegDetailsFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m276679l(final List<BookingServicingFlightJourneyDetailsFragment.JourneySection> list, InterfaceC3048a interfaceC3048a, final int i14) {
        JourneyConnectionFragment journeyConnectionFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(732286275);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(732286275, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingcancel.BookingServicingFlightsJourneySections (BookingServicingFlightLegDetails.kt:149)");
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
            interfaceC3048aMo12172C.mo12271u(68656395);
            if (list != null) {
                List<BookingServicingFlightJourneyDetailsFragment.JourneySection> list2 = list;
                int i16 = 10;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                for (BookingServicingFlightJourneyDetailsFragment.JourneySection journeySection : list2) {
                    interfaceC3048aMo12172C.mo12271u(68660322);
                    List<FlightsJourneySectionFragment.JourneyConnectionInformation> listM254693a = journeySection.getFlightsJourneySectionFragment().m254693a();
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM254693a, i16));
                    for (FlightsJourneySectionFragment.JourneyConnectionInformation journeyConnectionInformation : listM254693a) {
                        FlightsConnectionInformationFragment flightsConnectionInformationFragment = journeyConnectionInformation.getJourneyConnectionInformationFragment().getFlightsConnectionInformationFragment();
                        JourneyConnectionFragment.FlightsConnection flightsConnection = (flightsConnectionInformationFragment == null || (journeyConnectionFragment = flightsConnectionInformationFragment.getJourneyConnectionFragment()) == null) ? null : journeyConnectionFragment.getFlightsConnection();
                        FlightsAdditionalInfoFragment flightsAdditionalInfoFragment = journeyConnectionInformation.getJourneyConnectionInformationFragment().getFlightsAdditionalInfoFragment();
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                        InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                        C2044s c2044s2 = C2044s.f10280a;
                        C86806h0.m272463P(flightsConnection, interfaceC3048aMo12172C, 0);
                        C86806h0.m272459L(flightsConnection, null, null, null, null, null, interfaceC3048aMo12172C, 28080, 32);
                        interfaceC3048aMo12172C.mo12271u(1454271214);
                        if (flightsAdditionalInfoFragment != null) {
                            m276687t(flightsAdditionalInfoFragment, interfaceC3048aMo12172C, 0);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12244l();
                        arrayList2.add(Unit.f159932a);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(arrayList2);
                    i16 = 10;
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zk1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87961o.m276680m(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m276680m(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m276679l(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m276681n(final BookingServicingFlightLegDetailsFragment.FlightsDetailedJourneyInformation flightsDetailedJourneyInformation, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1268342792);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsDetailedJourneyInformation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1268342792, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingcancel.FlightLegDetailsExpandoLinkSection (BookingServicingFlightLegDetails.kt:106)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1549601551);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6644f = m276682o(C0009e.m10a(interfaceC0016l, interfaceC3048aMo12172C, 6)) ? BorderKt.m6644f(Modifier.INSTANCE, C1962k.m7183a(C42759h.m134762p(1), Color.INSTANCE.m13134d()), null, 2, null) : Modifier.INSTANCE;
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-1549593543);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(flightsDetailedJourneyInformation) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(flightsDetailedJourneyInformation, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-1549586292);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            final FlightsToggle flightsToggle = flightsDetailedJourneyInformation.getBookingServicingJourneyDetailsExpandableFragment().getDetails().getFlightsToggle();
            String action = flightsToggle.getExpandActionable().getAction();
            String action2 = flightsToggle.getCollapseActionable().getAction();
            EnumC72105i enumC72105i = EnumC72105i.f289076g;
            boolean zM276683p = m276683p(interfaceC53449i1);
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, "FlightsJourneySummaryEGDSExpandoLink").then(modifierM6644f), false, interfaceC0016l, 1, null);
            interfaceC3048aMo12172C.mo12271u(1265735071);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(flightsToggle) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: zk1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87961o.m276685r(flightsToggle, tracking, interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18454s.m46350a(action, action2, enumC72105i, modifierM6657c, false, zM276683p, null, (Function1) objMo12199O4, C76975c.m241308e(-1735063372, true, new b(flightsDetailedJourneyInformation), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 102236544, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zk1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87961o.m276686s(flightsDetailedJourneyInformation, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final boolean m276682o(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: p */
    public static final boolean m276683p(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: q */
    public static final void m276684q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: r */
    public static final Unit m276685r(FlightsToggle flightsToggle, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m276684q(interfaceC53449i1, z14);
        C68042r.m213549l(interfaceC74590v, C32392d.m95935a(z14 ? flightsToggle.getExpandActionable().getAnalytics().getFlightsAnalytics() : flightsToggle.getCollapseActionable().getAnalytics().getFlightsAnalytics()));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m276686s(BookingServicingFlightLegDetailsFragment.FlightsDetailedJourneyInformation flightsDetailedJourneyInformation, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m276681n(flightsDetailedJourneyInformation, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m276687t(final FlightsAdditionalInfoFragment flightsAdditionalInfoFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C18518c c18518c;
        Modifier.Companion companion;
        float f14;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1980478496);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsAdditionalInfoFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1980478496, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingcancel.FlightsAdditionalInfoContainer (BookingServicingFlightLegDetails.kt:180)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C18452r.m46347a(C1998d1.m7350m(companion2, 0.0f, c18518c2.m48120B5(interfaceC3048aMo12172C, i18), 1, null), interfaceC3048aMo12172C, 0);
            String durationAndStop = flightsAdditionalInfoFragment.getDurationAndStop();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            int i19 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(durationAndStop, cVar, null, 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 60);
            String nextFlightOriginAirport = flightsAdditionalInfoFragment.getNextFlightOriginAirport();
            interfaceC3048aMo12172C.mo12271u(912724885);
            if (nextFlightOriginAirport == null) {
                companion = companion2;
                c18518c = c18518c2;
                f14 = 0.0f;
                i17 = i18;
                i16 = 0;
            } else {
                AbstractC52073a.c cVar2 = new AbstractC52073a.c(null, EnumC52075c.f208137h, 0, null, 13, null);
                c18518c = c18518c2;
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c2.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null);
                companion = companion2;
                f14 = 0.0f;
                i16 = 0;
                i17 = i18;
                C18465v0.m46468a(nextFlightOriginAirport, cVar2, modifierM7352o, 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18452r.m46347a(C1998d1.m7350m(companion, f14, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 1, null), interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zk1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87961o.m276688u(flightsAdditionalInfoFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m276688u(FlightsAdditionalInfoFragment flightsAdditionalInfoFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m276687t(flightsAdditionalInfoFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
