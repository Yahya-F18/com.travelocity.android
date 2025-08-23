package w22;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18422e0;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l22.C42805r;
import md0.FlightsAncillaryCriteriaInput;
import n22.C53626d;
import n22.MessagingCardUiModel;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import p786yr.FlightsAncillarySeatsUpdateMutation;
import p786yr.SeatFooterOnSelectionQuery;
import rz2.C66892f0;
import sb3.AbstractC68185j;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsSeatLoaded.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u0010\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lyr/b$c;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lw22/b;", "loadingData", "", PhoneLaunchActivity.TAG, "(Ln0/d3;Landroidx/compose/ui/Modifier;Lw22/b;Landroidx/compose/runtime/a;II)V", "h", "(Lw22/b;Landroidx/compose/runtime/a;I)V", "La03/e;", "Lyr/c$b;", "bookingViewModel", "d", "(La03/e;Lw22/b;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w22.e0 */
/* loaded from: classes19.dex */
public final class C78725e0 {

    /* compiled from: FlightsSeatLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatLoadedKt$BookingEvent$1$1", m123675f = "FlightsSeatLoaded.kt", m123676l = {SuggestionResultType.FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: w22.e0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323007d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> f323008e;

        /* renamed from: f */
        public final /* synthetic */ AncillarySeatSelectionDataModel f323009f;

        /* compiled from: FlightsSeatLoaded.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w22.e0$a$a, reason: collision with other inner class name */
        public static final class C90271a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ AncillarySeatSelectionDataModel f323010d;

            public C90271a(AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel) {
                this.f323010d = ancillarySeatSelectionDataModel;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsAncillarySeatsUpdateMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f323010d.m247179f().invoke(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> interfaceC0078e, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f323008e = interfaceC0078e;
            this.f323009f = ancillarySeatSelectionDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f323008e, this.f323009f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f323007d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 state = this.f323008e.getState();
                C90271a c90271a = new C90271a(this.f323009f);
                this.f323007d = 1;
                if (state.collect(c90271a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsSeatLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w22.e0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data>> f323011d;

        /* renamed from: e */
        public final /* synthetic */ AncillarySeatSelectionDataModel f323012e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data>> interfaceC53426d3, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel) {
            this.f323011d = interfaceC53426d3;
            this.f323012e = ancillarySeatSelectionDataModel;
        }

        /* renamed from: a */
        public final void m247288a(InterfaceC3048a interfaceC3048a, int i14) {
            AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel;
            AndroidSeatMapDetailsLoadedQuery.FlightsAncillary flightsAncillary;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1797713613, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatLoaded.<anonymous> (FlightsSeatLoaded.kt:38)");
            }
            AbstractC76863d<AndroidSeatMapDetailsLoadedQuery.Data> value = this.f323011d.getValue();
            Unit unit = null;
            Unit unit2 = null;
            InterfaceC0087n interfaceC0087nM209699x = null;
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048a2.mo12271u(374241792);
                AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel2 = this.f323012e;
                Modifier.Companion companion = Modifier.INSTANCE;
                C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a2, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C42805r.m135018b(ancillarySeatSelectionDataModel2.getToolbarData(), interfaceC3048a2, 0);
                Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C18422e0.m45865a(C2024l.f10204a.mo7508d(companion, companion2.m12802e()), AbstractC68185j.c.f272777i, true, null, interfaceC3048a, (AbstractC68185j.c.f272778j << 3) | 384, 8);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a2.mo12271u(374774217);
                AndroidSeatMapDetailsLoadedQuery.Data dataMo240752a = this.f323011d.getValue().mo240752a();
                AndroidSeatMapDetailsLoadedQuery.SeatAncillaryDetails seatAncillaryDetails = (dataMo240752a == null || (flightsAncillary = dataMo240752a.getFlightsAncillary()) == null) ? null : flightsAncillary.getSeatAncillaryDetails();
                interfaceC3048a2.mo12271u(-1927570868);
                if (seatAncillaryDetails != null) {
                    AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel3 = this.f323012e;
                    AndroidSeatMapDetailsLoadedQuery.OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded = seatAncillaryDetails.getOnFlightsSeatAncillaryDetailsLoaded();
                    interfaceC3048a2.mo12271u(-1927567589);
                    if (onFlightsSeatAncillaryDetailsLoaded == null) {
                        ancillarySeatSelectionDataModel = ancillarySeatSelectionDataModel3;
                    } else {
                        InterfaceC0078e interfaceC0078eM209693r = C66892f0.m209693r(interfaceC3048a2, 0);
                        FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputM146515a = C78753n1.f323197a.m247383c().m146515a();
                        interfaceC3048a2.mo12271u(-407661948);
                        if (flightsAncillaryCriteriaInputM146515a != null) {
                            interfaceC0087nM209699x = C66892f0.m209699x(new SeatFooterOnSelectionQuery(C66892f0.m209675E(interfaceC3048a2, 0), flightsAncillaryCriteriaInputM146515a, null, 4, null), null, false, false, interfaceC3048a, 0, 14);
                            interfaceC3048a2 = interfaceC3048a;
                        }
                        InterfaceC0087n interfaceC0087n = interfaceC0087nM209699x;
                        interfaceC3048a2.mo12262r();
                        interfaceC3048a2.mo12197N(1729797275);
                        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a2, 6);
                        if (interfaceC4101i1M258235a == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        }
                        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C78730g.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a2, 0, 0);
                        interfaceC3048a.mo12221Z();
                        C78730g c78730g = (C78730g) abstractC4086d1M258242e;
                        interfaceC3048a2 = interfaceC3048a;
                        ancillarySeatSelectionDataModel = ancillarySeatSelectionDataModel3;
                        C78723d1.m247243y(ancillarySeatSelectionDataModel, onFlightsSeatAncillaryDetailsLoaded, interfaceC0087n, interfaceC0078eM209693r, c78730g, interfaceC3048a2, 0);
                        C78725e0.m247281d(interfaceC0078eM209693r, ancillarySeatSelectionDataModel, interfaceC3048a2, 0);
                        unit2 = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12271u(-1927569336);
                    if (unit2 == null) {
                        C78725e0.m247285h(ancillarySeatSelectionDataModel, interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                if (unit == null) {
                    C78725e0.m247285h(this.f323012e, interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048a2.mo12271u(-1927590590);
                    interfaceC3048a2.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a2.mo12271u(376087315);
                C78725e0.m247285h(this.f323012e, interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m247288a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m247281d(@NotNull final InterfaceC0078e<FlightsAncillarySeatsUpdateMutation.Data> bookingViewModel, @NotNull final AncillarySeatSelectionDataModel loadingData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(bookingViewModel, "bookingViewModel");
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1925004695);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bookingViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loadingData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1925004695, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.BookingEvent (FlightsSeatLoaded.kt:93)");
            }
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(1760070633);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(bookingViewModel) | interfaceC3048aMo12172C.mo12203Q(loadingData);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(bookingViewModel, loadingData, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78725e0.m247282e(bookingViewModel, loadingData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m247282e(InterfaceC0078e interfaceC0078e, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247281d(interfaceC0078e, ancillarySeatSelectionDataModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247283f(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p786yr.AndroidSeatMapDetailsLoadedQuery.Data>> r17, androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final w22.AncillarySeatSelectionDataModel r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r1 = r17
            r3 = r19
            r4 = r21
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "loadingData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 1959305463(0x74c8a0f7, float:1.2716359E32)
            r2 = r20
            androidx.compose.runtime.a r14 = r2.mo12172C(r0)
            r2 = r22 & 1
            if (r2 == 0) goto L20
            r2 = r4 | 6
            goto L30
        L20:
            r2 = r4 & 6
            if (r2 != 0) goto L2f
            boolean r2 = r14.mo12268t(r1)
            if (r2 == 0) goto L2c
            r2 = 4
            goto L2d
        L2c:
            r2 = 2
        L2d:
            r2 = r2 | r4
            goto L30
        L2f:
            r2 = r4
        L30:
            r5 = r22 & 2
            if (r5 == 0) goto L39
            r2 = r2 | 48
        L36:
            r6 = r18
            goto L4b
        L39:
            r6 = r4 & 48
            if (r6 != 0) goto L36
            r6 = r18
            boolean r7 = r14.mo12268t(r6)
            if (r7 == 0) goto L48
            r7 = 32
            goto L4a
        L48:
            r7 = 16
        L4a:
            r2 = r2 | r7
        L4b:
            r7 = r22 & 4
            if (r7 == 0) goto L52
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L62
        L52:
            r7 = r4 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L62
            boolean r7 = r14.mo12203Q(r3)
            if (r7 == 0) goto L5f
            r7 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r7 = 128(0x80, float:1.794E-43)
        L61:
            r2 = r2 | r7
        L62:
            r7 = r2 & 147(0x93, float:2.06E-43)
            r8 = 146(0x92, float:2.05E-43)
            if (r7 != r8) goto L74
            boolean r7 = r14.mo12229d()
            if (r7 != 0) goto L6f
            goto L74
        L6f:
            r14.mo12256p()
            r2 = r6
            goto Lb3
        L74:
            if (r5 == 0) goto L79
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L7a
        L79:
            r5 = r6
        L7a:
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L86
            r6 = -1
            java.lang.String r7 = "com.eg.shareduicomponents.flights.ancillary.seats.FlightsSeatLoaded (FlightsSeatLoaded.kt:36)"
            androidx.compose.runtime.C3049b.m12472S(r0, r2, r6, r7)
        L86:
            w22.e0$b r0 = new w22.e0$b
            r0.<init>(r1, r3)
            r6 = 54
            r7 = -1797713613(0xffffffff94d91133, float:-2.1918184E-26)
            r8 = 1
            v0.a r13 = p658v0.C76975c.m241308e(r7, r8, r0, r14, r6)
            int r0 = r2 >> 3
            r0 = r0 & 14
            r2 = 1572864(0x180000, float:2.204052E-39)
            r15 = r0 | r2
            r16 = 62
            r6 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            androidx.compose.material.C2774l3.m10993a(r5, r6, r7, r9, r11, r12, r13, r14, r15, r16)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto Lb2
            androidx.compose.runtime.C3049b.m12471R()
        Lb2:
            r2 = r5
        Lb3:
            n0.i2 r6 = r14.mo12181F()
            if (r6 == 0) goto Lc3
            w22.b0 r0 = new w22.b0
            r5 = r22
            r0.<init>()
            r6.mo12535a(r0)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w22.C78725e0.m247283f(n0.d3, androidx.compose.ui.Modifier, w22.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m247284g(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247283f(interfaceC53426d3, modifier, ancillarySeatSelectionDataModel, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m247285h(@NotNull final AncillarySeatSelectionDataModel loadingData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(300584655);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loadingData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(300584655, i15, -1, "com.eg.shareduicomponents.flights.ancillary.seats.SeatMapError (FlightsSeatLoaded.kt:82)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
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
            C42805r.m135018b(loadingData.getToolbarData(), interfaceC3048aMo12172C, 0);
            MessagingCardUiModel errorCard = loadingData.getErrorCard();
            interfaceC3048aMo12172C.mo12271u(-248053031);
            if (errorCard != null) {
                C53626d.m168096d(errorCard, null, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w22.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78725e0.m247286i(loadingData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m247286i(AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247285h(ancillarySeatSelectionDataModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
