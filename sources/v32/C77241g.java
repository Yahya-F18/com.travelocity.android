package v32;

import a42.FlightsBagSizeAndWeightLimitSheetData;
import a42.FlightsBagsSizeAndWeightInfoLink;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import b42.C6011p;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsParagraph;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md3.AbstractC52077e;
import mp.FlightsClickStreamAnalyticsFragment;
import p396l2.C42759h;
import p658v0.C76975c;
import qq1.C62940u;
import rz2.C66903q;
import t32.C71604a;
import tz2.InterfaceC74575g;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import u32.C74749e;
import u32.SeatAndBagsCardUnavailabilityDescriptionData;
import u32.SeatAndBagsUnavailabilityCardData;
import uz2.InterfaceC76873n;
import v32.C77241g;
import w32.C78811c;
import xv3.InterfaceC84103o0;
import z32.C86765z0;

/* compiled from: SeatAndBagsUnavailabilityCardWrapper.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lk42/f;", "inputParams", "", "tripType", "Law3/s0;", "refreshFlow", "Landroidx/compose/ui/Modifier;", "modifier", "", "k", "(Lk42/f;Ljava/lang/String;Law3/s0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lu32/b;", "data", "i", "(Lu32/b;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lcq1/j;", "bottomSheetDialogHelper", "Landroidx/compose/material/f2;", "modalBottomSheetState", "La42/a;", "sizeAndWeightLimitSheetData", PhoneLaunchActivity.TAG, "(Lcq1/j;Landroidx/compose/material/f2;Ljava/lang/String;La42/a;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v32.g */
/* loaded from: classes19.dex */
public final class C77241g {

    /* compiled from: SeatAndBagsUnavailabilityCardWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v32.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f313868d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f313869e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f313870f;

        /* renamed from: g */
        public final /* synthetic */ FlightsBagSizeAndWeightLimitSheetData f313871g;

        public a(String str, C2738f2 c2738f2, C20475j c20475j, FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData) {
            this.f313868d = str;
            this.f313869e = c2738f2;
            this.f313870f = c20475j;
            this.f313871g = flightsBagSizeAndWeightLimitSheetData;
        }

        /* renamed from: a */
        public final void m242465a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1557129837, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.presentation.BagsSizeAndWeightBottomSheet.<anonymous> (SeatAndBagsUnavailabilityCardWrapper.kt:172)");
            }
            C6011p.m26761D(this.f313868d, this.f313869e, this.f313870f, this.f313871g, interfaceC3048a, (C2738f2.f14586e << 3) | (C20475j.f70343e << 6));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m242465a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAndBagsUnavailabilityCardWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v32.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SeatAndBagsUnavailabilityCardData f313872d;

        /* renamed from: e */
        public final /* synthetic */ String f313873e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f313874f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f313875g;

        public b(SeatAndBagsUnavailabilityCardData seatAndBagsUnavailabilityCardData, String str, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            this.f313872d = seatAndBagsUnavailabilityCardData;
            this.f313873e = str;
            this.f313874f = interfaceC84103o0;
            this.f313875g = c2738f2;
        }

        /* renamed from: h */
        public static final Unit m242467h(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            C86765z0.m272384u0(interfaceC84103o0, c2738f2);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m242468g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1852731177, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.presentation.SeatAndBagsUnavailabilityCard.<anonymous>.<anonymous> (SeatAndBagsUnavailabilityCardWrapper.kt:119)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b));
            SeatAndBagsUnavailabilityCardData seatAndBagsUnavailabilityCardData = this.f313872d;
            String str = this.f313873e;
            final InterfaceC84103o0 interfaceC84103o0 = this.f313874f;
            final C2738f2 c2738f2 = this.f313875g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18400a1.m45686b(seatAndBagsUnavailabilityCardData.getHeading(), AbstractC52077e.g.f208213b, null, null, false, null, null, 0, interfaceC3048a2, AbstractC52077e.g.f208222k << 3, 252);
            interfaceC3048a2.mo12271u(1944322825);
            for (SeatAndBagsCardUnavailabilityDescriptionData seatAndBagsCardUnavailabilityDescriptionData : seatAndBagsUnavailabilityCardData.m235025a()) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C2049t1.m7612a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48128C5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null), interfaceC3048a2, 0);
                String heading = seatAndBagsCardUnavailabilityDescriptionData.getHeading();
                interfaceC3048a2.mo12271u(1944327480);
                if (heading != null) {
                    C18400a1.m45686b(heading, AbstractC52077e.i.f208233b, C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, C42759h.m134762p(c18518c.m48469t5(interfaceC3048a2, i15) + c18518c.m48517z5(interfaceC3048a2, i15)), 7, null), null, false, null, null, 0, interfaceC3048a2, AbstractC52077e.i.f208242k << 3, 248);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1944341492);
                Iterator<T> it = seatAndBagsCardUnavailabilityDescriptionData.m235023a().iterator();
                while (it.hasNext()) {
                    C62940u.m195924b(null, null, false, null, null, 0, new EgdsParagraph((String) it.next(), io0.f193082h), interfaceC3048a, 0, 63);
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            FlightsBagsSizeAndWeightInfoLink sizeAndWeightLimitLink = seatAndBagsUnavailabilityCardData.getSizeAndWeightLimitLink();
            interfaceC3048a2.mo12271u(1944349767);
            if (sizeAndWeightLimitLink != null) {
                FlightsBagsSizeAndWeightInfoLink sizeAndWeightLimitLink2 = seatAndBagsUnavailabilityCardData.getSizeAndWeightLimitLink();
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048a2.mo12271u(337060930);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC84103o0) | interfaceC3048a2.mo12203Q(c2738f2);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: v32.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C77241g.b.m242467h(interfaceC84103o0, c2738f2);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C86765z0.m272321E(sizeAndWeightLimitLink2, str, (Function0) objMo12199O, modifierM7352o, interfaceC3048a2, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m242468g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SeatAndBagsUnavailabilityCardWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.presentation.SeatAndBagsUnavailabilityCardWrapperKt$SeatAndBagsUnavailabilityCardWrapper$1$1", m123675f = "SeatAndBagsUnavailabilityCardWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: v32.g$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f313876d;

        /* renamed from: e */
        public final /* synthetic */ FlightInfoSiteDetailsStepInputParams f313877e;

        /* renamed from: f */
        public final /* synthetic */ C77235a f313878f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, C77235a c77235a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f313877e = flightInfoSiteDetailsStepInputParams;
            this.f313878f = c77235a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f313877e, this.f313878f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f313876d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams = this.f313877e;
            if (flightInfoSiteDetailsStepInputParams != null) {
                this.f313878f.m242450s3(flightInfoSiteDetailsStepInputParams);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m242457f(final C20475j c20475j, final C2738f2 c2738f2, final String str, final FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<FlightsClickStreamAnalyticsFragment> listM680b;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-476724749);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsBagSizeAndWeightLimitSheetData) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-476724749, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.presentation.BagsSizeAndWeightBottomSheet (SeatAndBagsUnavailabilityCardWrapper.kt:166)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (c2738f2.m10812l()) {
                interfaceC3048aMo12172C.mo12271u(-1701856369);
                boolean z14 = false;
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(flightsBagSizeAndWeightLimitSheetData) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256);
                if ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(c20475j))) {
                    z14 = true;
                }
                boolean z15 = zMo12203Q | z14;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: v32.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C77241g.m242458g(flightsBagSizeAndWeightLimitSheetData, c20475j, tracking, str);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20475j.m59705i(c20475j, new BottomSheetDialogData((Function0) objMo12199O, C76975c.m241308e(-1557129837, true, new a(str, c2738f2, c20475j, flightsBagSizeAndWeightLimitSheetData), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            } else {
                if (flightsBagSizeAndWeightLimitSheetData != null && (listM680b = flightsBagSizeAndWeightLimitSheetData.m680b()) != null) {
                    List<FlightsClickStreamAnalyticsFragment> list = listM680b;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        C78811c.m247482g(tracking, (FlightsClickStreamAnalyticsFragment) it.next(), str);
                        arrayList.add(Unit.f159932a);
                    }
                }
                c20475j.m59708g();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v32.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77241g.m242459h(c20475j, c2738f2, str, flightsBagSizeAndWeightLimitSheetData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m242458g(FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData, C20475j c20475j, InterfaceC74590v interfaceC74590v, String str) {
        List<FlightsClickStreamAnalyticsFragment> listM680b;
        if (flightsBagSizeAndWeightLimitSheetData != null && (listM680b = flightsBagSizeAndWeightLimitSheetData.m680b()) != null) {
            List<FlightsClickStreamAnalyticsFragment> list = listM680b;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C78811c.m247482g(interfaceC74590v, (FlightsClickStreamAnalyticsFragment) it.next(), str);
                arrayList.add(Unit.f159932a);
            }
        }
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m242459h(C20475j c20475j, C2738f2 c2738f2, String str, FlightsBagSizeAndWeightLimitSheetData flightsBagSizeAndWeightLimitSheetData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m242457f(c20475j, c2738f2, str, flightsBagSizeAndWeightLimitSheetData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m242460i(final u32.SeatAndBagsUnavailabilityCardData r26, final java.lang.String r27, androidx.compose.p019ui.Modifier r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v32.C77241g.m242460i(u32.b, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m242461j(SeatAndBagsUnavailabilityCardData seatAndBagsUnavailabilityCardData, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m242460i(seatAndBagsUnavailabilityCardData, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f3  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m242462k(@org.jetbrains.annotations.NotNull final k42.FlightInfoSiteDetailsStepInputParams r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, aw3.InterfaceC5625s0<k42.FlightInfoSiteDetailsStepInputParams> r19, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v32.C77241g.m242462k(k42.f, java.lang.String, aw3.s0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final C77235a m242463l(InterfaceC76873n interfaceC76873n, InterfaceC74575g interfaceC74575g, FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams) {
        C77235a c77235a = new C77235a(new C74749e(new C71604a(interfaceC76873n, interfaceC74575g)));
        c77235a.m242449r3(flightInfoSiteDetailsStepInputParams);
        return c77235a;
    }

    /* renamed from: m */
    public static final Unit m242464m(FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, String str, InterfaceC5625s0 interfaceC5625s0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m242462k(flightInfoSiteDetailsStepInputParams, str, interfaceC5625s0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
