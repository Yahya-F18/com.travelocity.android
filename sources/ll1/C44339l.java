package ll1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import du3.C23268a;
import java.util.Iterator;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import re.BookingServicingFlightsTripDetailedCardFragment;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingFlightsTripDetailedCard.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/r6;", "data", "", "b", "(Landroidx/compose/ui/Modifier;Lre/r6;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ll1.l */
/* loaded from: classes18.dex */
public final class C44339l {

    /* compiled from: BookingServicingFlightsTripDetailedCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.flighttripdetailcard.BookingServicingFlightsTripDetailedCardKt$BookingServicingFlightsTripDetailedCard$1$1", m123675f = "BookingServicingFlightsTripDetailedCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ll1.l$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f177876d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingFlightsTripDetailedCardFragment f177877e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f177878f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingFlightsTripDetailedCardFragment bookingServicingFlightsTripDetailedCardFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f177877e = bookingServicingFlightsTripDetailedCardFragment;
            this.f177878f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f177877e, this.f177878f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ClientSideAnalytics clientSideAnalytics;
            C23268a.m68194g();
            if (this.f177876d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            BookingServicingFlightsTripDetailedCardFragment.TripDetailedCardAnalytics tripDetailedCardAnalytics = this.f177877e.getTripDetailedCardAnalytics();
            if (tripDetailedCardAnalytics != null && (clientSideAnalytics = tripDetailedCardAnalytics.getClientSideAnalytics()) != null) {
                C68042r.m213549l(this.f177878f, clientSideAnalytics);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingFlightsTripDetailedCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ll1.l$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingFlightsTripDetailedCardFragment f177879d;

        public b(BookingServicingFlightsTripDetailedCardFragment bookingServicingFlightsTripDetailedCardFragment) {
            this.f177879d = bookingServicingFlightsTripDetailedCardFragment;
        }

        /* renamed from: a */
        public final void m139651a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-385095806, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.flighttripdetailcard.BookingServicingFlightsTripDetailedCard.<anonymous> (BookingServicingFlightsTripDetailedCard.kt:26)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, it);
            BookingServicingFlightsTripDetailedCardFragment bookingServicingFlightsTripDetailedCardFragment = this.f177879d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(1104041259);
            Iterator<T> it4 = bookingServicingFlightsTripDetailedCardFragment.m202623a().iterator();
            while (it4.hasNext()) {
                C44335h.m139643b(((BookingServicingFlightsTripDetailedCardFragment.Section) it4.next()).getBookingServicingFlightsDetailedCardSectionFragment(), null, interfaceC3048a, 0, 2);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m139651a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m139649b(Modifier modifier, @NotNull final BookingServicingFlightsTripDetailedCardFragment data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1626106500);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1626106500, i16, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.flighttripdetailcard.BookingServicingFlightsTripDetailedCard (BookingServicingFlightsTripDetailedCard.kt:17)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(103691366);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(data, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            modifier3 = modifier4;
            C18436j.m46020j(true, C3519q2.m15206a(modifier4, "BookingServicingFlightsTripDetailedCard"), null, null, null, false, false, false, null, null, C76975c.m241308e(-385095806, true, new b(data), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6, 6, 1020);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ll1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44339l.m139650c(modifier3, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m139650c(Modifier modifier, BookingServicingFlightsTripDetailedCardFragment bookingServicingFlightsTripDetailedCardFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139649b(modifier, bookingServicingFlightsTripDetailedCardFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
