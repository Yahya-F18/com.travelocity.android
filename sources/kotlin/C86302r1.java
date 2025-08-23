package kotlin;

import android.content.res.Resources;
import android.text.format.DateFormat;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bc3.C6361b;
import cc3.EnumC7844b;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import db0.TripsUIDateSelector;
import du3.C23268a;
import ec3.C24584e;
import ec3.InterfaceC24583d;
import ec3.Selection;
import gc3.EGDSCalendarNavigationAttributes;
import ja3.EnumC36354b;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kw2.C42332n;
import lc3.EGDSDateSelectorAttributes;
import org.jetbrains.annotations.NotNull;
import qa3.C62169b;
import qr1.C62963h;
import rz2.C66903q;
import sb3.IconData;
import t50.TripsUIDateSelectorAttributes;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zb3.EGDSCalendarAttributes;
import zb3.EGDSCalendarDates;

/* compiled from: TripsUIDateSelector.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ldb0/e;", "date", "Lkotlin/Function0;", "", "onDateSelected", "p", "(Ldb0/e;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lt50/a2;", "dateSelectorAttributes", "dismissCalendar", "Lkotlin/Function1;", "Lec3/d;", "k", "(Lt50/a2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lsb3/s;", "z", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)Lsb3/s;", "Ljava/time/LocalDate;", "", "y", "(Ljava/time/LocalDate;)Ljava/lang/String;", "", "displayCalendar", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yw2.r1 */
/* loaded from: classes2.dex */
public final class C86302r1 {

    /* compiled from: TripsUIDateSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripScheduling.TripsUIDateSelectorKt$TripsDateSelector$2$1$1", m123675f = "TripsUIDateSelector.kt", m123676l = {Constants.SWIPE_MIN_DISTANCE}, m123677m = "invokeSuspend")
    /* renamed from: yw2.r1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f356193d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC24583d f356194e;

        /* renamed from: f */
        public final /* synthetic */ C42332n f356195f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC24583d interfaceC24583d, C42332n c42332n, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f356194e = interfaceC24583d;
            this.f356195f = c42332n;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f356194e, this.f356195f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f356193d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                int iIndexOf = this.f356195f.getDates().m273300a().indexOf(YearMonth.from((TemporalAccessor) CollectionsKt.m123361v0(this.f356194e.getSelection().m72622b())));
                C6361b scroller = this.f356195f.getScroller();
                this.f356193d = 1;
                if (scroller.m27726d(iIndexOf, 0, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: k */
    public static final void m270900k(final TripsUIDateSelectorAttributes tripsUIDateSelectorAttributes, final Function0<Unit> function0, final Function1<? super InterfaceC24583d, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2106642122);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIDateSelectorAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2106642122, i16, -1, "com.eg.shareduicomponents.trips.tripScheduling.TripsDateSelector (TripsUIDateSelector.kt:83)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-102757032);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(tripsUIDateSelectorAttributes);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                C42332n c42332n = new C42332n(tracking, tripsUIDateSelectorAttributes, null, 4, null);
                interfaceC3048aMo12172C.mo12187I(c42332n);
                objMo12199O2 = c42332n;
            }
            final C42332n c42332n2 = (C42332n) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            EnumC7844b enumC7844b = c42332n2.getIsSingle() ? EnumC7844b.f40263e : EnumC7844b.f40264f;
            final InterfaceC24583d interfaceC24583dM72624a = C24584e.m72624a(false, !c42332n2.m133377q().isEmpty() ? new Selection(c42332n2.m133377q(), c42332n2.getIsSingle()) : new Selection(null, false, 3, null), enumC7844b, c42332n2.getCalculationStrategy(), true, null, null, interfaceC3048aMo12172C, 24576, 97);
            EGDSCalendarDates dates = c42332n2.getDates();
            EGDSCalendarAttributes calendarAttributes = c42332n2.getCalendarAttributes();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "DateSelector");
            C6361b scroller = c42332n2.getScroller();
            EGDSCalendarNavigationAttributes eGDSCalendarNavigationAttributes = new EGDSCalendarNavigationAttributes(EnumC36354b.f139615f, 0, 0, null, 14, null);
            EGDSDateSelectorAttributes dateSelectorAttributes = c42332n2.getDateSelectorAttributes();
            interfaceC3048aMo12172C.mo12271u(-102719281);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: yw2.n1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86302r1.m270901l(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function02 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-102715533);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12268t(interfaceC24583dM72624a) | interfaceC3048aMo12172C.mo12203Q(c42332n2);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: yw2.o1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86302r1.m270902m(coroutineScope, interfaceC24583dM72624a, c42332n2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function03 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-102704306);
            boolean z15 = (i16 & 896) == 256;
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: yw2.p1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86302r1.m270903n(function1, (InterfaceC24583d) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62169b.m193730r(dates, calendarAttributes, scroller, eGDSCalendarNavigationAttributes, dateSelectorAttributes, modifierM15206a, null, interfaceC24583dM72624a, function02, function03, null, (Function1) objMo12199O5, interfaceC3048aMo12172C, 199680 | EGDSCalendarDates.f359993e | (EGDSDateSelectorAttributes.f174667n << 12), 0, 1088);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86302r1.m270904o(tripsUIDateSelectorAttributes, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m270901l(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m270902m(InterfaceC84103o0 interfaceC84103o0, InterfaceC24583d interfaceC24583d, C42332n c42332n) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC24583d, c42332n, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m270903n(Function1 function1, InterfaceC24583d selectionState) {
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        function1.invoke(selectionState);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m270904o(TripsUIDateSelectorAttributes tripsUIDateSelectorAttributes, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m270900k(tripsUIDateSelectorAttributes, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270905p(@org.jetbrains.annotations.NotNull final db0.TripsUIDateSelector r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C86302r1.m270905p(db0.e, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m270906q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m270907r(InterfaceC53449i1 interfaceC53449i1) {
        m270911v(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m270908s(InterfaceC53449i1 interfaceC53449i1, InterfaceC24583d selectedState) {
        String strM270914y;
        Intrinsics.checkNotNullParameter(selectedState, "selectedState");
        if (selectedState.getSelection().m72622b().size() == 1) {
            LocalDate localDate = (LocalDate) CollectionsKt.firstOrNull(selectedState.getSelection().m72622b());
            if (localDate == null || (strM270914y = m270914y(localDate)) == null) {
                strM270914y = "";
            }
            interfaceC53449i1.setValue(strM270914y);
        } else if (selectedState.getSelection().m72622b().size() > 1) {
            LocalDate localDate2 = (LocalDate) CollectionsKt.firstOrNull(selectedState.getSelection().m72622b());
            String strM270914y2 = localDate2 != null ? m270914y(localDate2) : null;
            LocalDate localDate3 = (LocalDate) CollectionsKt.m123306I0(selectedState.getSelection().m72622b());
            interfaceC53449i1.setValue(strM270914y2 + " - " + (localDate3 != null ? m270914y(localDate3) : null));
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m270909t(TripsUIDateSelector tripsUIDateSelector, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m270905p(tripsUIDateSelector, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m270910u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v */
    public static final void m270911v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: w */
    public static final Unit m270912w(InterfaceC53449i1 interfaceC53449i1) {
        m270911v(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m270913x(Function0 function0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: y */
    public static final String m270914y(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        String str = localDate.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EE, MMM d")));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* renamed from: z */
    public static final IconData m270915z(Icon icon, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(791731961);
        if (C3049b.m12463J()) {
            C3049b.m12472S(791731961, i14, -1, "com.eg.shareduicomponents.trips.tripScheduling.toEGDSIconData (TripsUIDateSelector.kt:129)");
        }
        Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048a, 0, 1);
        if (numM195972m == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        IconData iconData = new IconData(numM195972m.intValue(), icon.getDescription(), null, 4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconData;
    }
}
