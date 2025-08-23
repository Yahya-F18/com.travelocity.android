package ig2;

import ag2.C0819b;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import com.p063eg.shareduicomponents.pricesummary.EnumC9432v1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9444y1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config;
import ig2.C34292fa;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg2.C43974a;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okio.Segment;
import p165d1.C21061g;
import p497oy.AdditionalFeesSection;
import p497oy.LodgingEnrichedMessage;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sy.Offer;
import sy.PropertyUnit;
import sy.PropertyUnitCategorization;
import sy.RatePlan;
import tz2.InterfaceC74590v;
import vg2.C77765a;
import vh2.C77793n;
import vp1.C78193g;
import vq1.C78226i;

/* compiled from: UnitCategorizationRatePlan.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u008b\u0001\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u000fH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0081\u0001\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a]\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u0019\u001a\u00020\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0085\u0001\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u000fH\u0001¢\u0006\u0004\b\u001f\u0010 \u001ai\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u000fH\u0003¢\u0006\u0004\b\"\u0010#\u001a[\u0010+\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u00022\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020\u0002H\u0003¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lig2/j7;", "viewModel", "", "isWithinRoomInformationDialog", "isLoyaltyActive", "isOneKeyLoyaltyEnabled", "isCompactRoomCard", "", "buttonLabel", "Lkotlin/Function1;", "Lig2/x6;", "", "reserveButtonHandler", "Lkotlin/Function0;", "reserveDismissDialog", "Lkotlin/Function2;", "Ld1/g;", "", "onPriceGloballyPositioned", "Y", "(Lig2/j7;ZZZZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "M", "(Lig2/j7;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lsy/qt;", "roomRateDetail", "isLargeReserveCTA", "suitabilityButtonLabel", "V", "(Lsy/qt;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "useFeeInclusivePricing", "microRoomReserveButtonHandler", "C", "(Lig2/j7;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "alignScarcityStart", "y", "(Lig2/j7;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lsy/ca;", "offer", "isRightPriceAligned", "absTracker", "Lcom/eg/shareduicomponents/pricesummary/b;", "actionPattern", "isRoomDialog", "H", "(Lsy/ca;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lcom/eg/shareduicomponents/pricesummary/b;ZLandroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.fa */
/* loaded from: classes19.dex */
public final class C34292fa {

    /* compiled from: UnitCategorizationRatePlan.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.fa$a */
    public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Offer f130346d;

        /* renamed from: e */
        public final /* synthetic */ boolean f130347e;

        /* renamed from: f */
        public final /* synthetic */ Function2<C21061g, Integer, Unit> f130348f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f130349g;

        /* renamed from: h */
        public final /* synthetic */ C34337j7 f130350h;

        /* renamed from: i */
        public final /* synthetic */ boolean f130351i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f130352j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Offer offer, boolean z14, Function2<? super C21061g, ? super Integer, Unit> function2, Function0<Unit> function0, C34337j7 c34337j7, boolean z15, Function1<? super AbstractC34493x6, Unit> function1) {
            this.f130346d = offer;
            this.f130347e = z14;
            this.f130348f = function2;
            this.f130349g = function0;
            this.f130350h = c34337j7;
            this.f130351i = z15;
            this.f130352j = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m102078h(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m102079g(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1215259109, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.MicroRoomCardRoomRate.<anonymous> (UnitCategorizationRatePlan.kt:389)");
            }
            C34292fa.m102028H(this.f130346d, this.f130347e, this.f130348f, this.f130349g, this.f130350h.getPriceSummaryActionPattern(), false, interfaceC3048a, (PriceSummaryActionPatternObject.f45717c << 12) | 196608);
            Offer offer = this.f130346d;
            final String pointsApplied = offer != null ? offer.getPointsApplied() : null;
            interfaceC3048a.mo12271u(1285482275);
            if (pointsApplied != null) {
                Modifier modifierM6657c = FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null);
                interfaceC3048a.mo12271u(2042540086);
                boolean zMo12268t = interfaceC3048a.mo12268t(pointsApplied);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.ea
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34292fa.a.m102078h(pointsApplied, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(pointsApplied, new AbstractC52073a.a(null, null, 0, null, 15, null), C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.a.f208125f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C34279e9.m102004k(this.f130350h.m102219n(), "RoomsAndRates", this.f130351i, this.f130352j, interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m102079g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: UnitCategorizationRatePlan.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.fa$b */
    public static final class b implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f130353d;

        /* renamed from: e */
        public final /* synthetic */ Offer f130354e;

        /* renamed from: f */
        public final /* synthetic */ C34337j7 f130355f;

        public b(boolean z14, Offer offer, C34337j7 c34337j7) {
            this.f130353d = z14;
            this.f130354e = offer;
            this.f130355f = c34337j7;
        }

        /* renamed from: a */
        public final void m102080a(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
            Offer.Availability availability;
            Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-58729494, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.MicroRoomCardRoomRate.<anonymous> (UnitCategorizationRatePlan.kt:418)");
            }
            if (!this.f130353d) {
                Offer offer = this.f130354e;
                C34404p5.m102316f((offer == null || (availability = offer.getAvailability()) == null) ? null : availability.getScarcityMessage(), this.f130355f.getData().m220238p(), null, interfaceC3048a, 0, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m102080a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: UnitCategorizationRatePlan.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.fa$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AdditionalFeesSection> f130356d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f130357e;

        public c(List<AdditionalFeesSection> list, C20475j c20475j) {
            this.f130356d = list;
            this.f130357e = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m102082h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m102083g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1287754616, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PriceSummarySection.<anonymous>.<anonymous>.<anonymous> (UnitCategorizationRatePlan.kt:509)");
            }
            List<AdditionalFeesSection> list = this.f130356d;
            interfaceC3048a.mo12271u(-976548530);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f130357e);
            final C20475j c20475j = this.f130357e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ig2.ga
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34292fa.c.m102082h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78193g.m245594i(list, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102083g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: UnitCategorizationRatePlan.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.fa$d */
    public static final class d implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Offer f130358d;

        /* renamed from: e */
        public final /* synthetic */ boolean f130359e;

        /* renamed from: f */
        public final /* synthetic */ Function2<C21061g, Integer, Unit> f130360f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f130361g;

        /* renamed from: h */
        public final /* synthetic */ C34337j7 f130362h;

        /* renamed from: i */
        public final /* synthetic */ boolean f130363i;

        /* renamed from: j */
        public final /* synthetic */ boolean f130364j;

        /* renamed from: k */
        public final /* synthetic */ String f130365k;

        /* renamed from: l */
        public final /* synthetic */ boolean f130366l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f130367m;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Offer offer, boolean z14, Function2<? super C21061g, ? super Integer, Unit> function2, Function0<Unit> function0, C34337j7 c34337j7, boolean z15, boolean z16, String str, boolean z17, Function1<? super AbstractC34493x6, Unit> function1) {
            this.f130358d = offer;
            this.f130359e = z14;
            this.f130360f = function2;
            this.f130361g = function0;
            this.f130362h = c34337j7;
            this.f130363i = z15;
            this.f130364j = z16;
            this.f130365k = str;
            this.f130366l = z17;
            this.f130367m = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m102085h(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m102086g(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1132118690, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyRoomRate.<anonymous>.<anonymous> (UnitCategorizationRatePlan.kt:178)");
            }
            C34292fa.m102028H(this.f130358d, this.f130359e, this.f130360f, this.f130361g, this.f130362h.getPriceSummaryActionPattern(), this.f130363i && this.f130364j, interfaceC3048a, PriceSummaryActionPatternObject.f45717c << 12);
            Offer offer = this.f130358d;
            final String pointsApplied = offer != null ? offer.getPointsApplied() : null;
            interfaceC3048a.mo12271u(-1591156894);
            if (pointsApplied != null) {
                Modifier modifierM6657c = FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null);
                interfaceC3048a.mo12271u(-1680150571);
                boolean zMo12268t = interfaceC3048a.mo12268t(pointsApplied);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.ha
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34292fa.d.m102085h(pointsApplied, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(pointsApplied, new AbstractC52073a.a(null, null, 0, null, 15, null), C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.a.f208125f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C34279e9.m102004k(this.f130362h.m102219n(), this.f130365k, this.f130366l, this.f130367m, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m102086g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: UnitCategorizationRatePlan.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.fa$e */
    public static final class e implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Offer f130368d;

        /* renamed from: e */
        public final /* synthetic */ C34337j7 f130369e;

        /* renamed from: f */
        public final /* synthetic */ boolean f130370f;

        /* renamed from: g */
        public final /* synthetic */ RatePlan f130371g;

        /* renamed from: h */
        public final /* synthetic */ String f130372h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f130373i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f130374j;

        /* renamed from: k */
        public final /* synthetic */ RatePlan.PaymentReassuranceMessage1 f130375k;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Offer offer, C34337j7 c34337j7, boolean z14, RatePlan ratePlan, String str, Function1<? super AbstractC34493x6, Unit> function1, Function0<Unit> function0, RatePlan.PaymentReassuranceMessage1 paymentReassuranceMessage1) {
            this.f130368d = offer;
            this.f130369e = c34337j7;
            this.f130370f = z14;
            this.f130371g = ratePlan;
            this.f130372h = str;
            this.f130373i = function1;
            this.f130374j = function0;
            this.f130375k = paymentReassuranceMessage1;
        }

        /* renamed from: h */
        public static final Unit m102088h(Function1 function1, AbstractC34493x6 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m102089g(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
            Offer.Availability availability;
            Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(290243117, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyRoomRate.<anonymous>.<anonymous> (UnitCategorizationRatePlan.kt:207)");
            }
            Offer offer = this.f130368d;
            C34404p5.m102316f((offer == null || (availability = offer.getAvailability()) == null) ? null : availability.getScarcityMessage(), this.f130369e.getData().m220238p(), null, interfaceC3048a, 0, 4);
            if (!this.f130370f) {
                C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                RatePlan ratePlan = this.f130371g;
                String str = this.f130372h;
                interfaceC3048a.mo12271u(-1591119185);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f130373i);
                final Function1<AbstractC34493x6, Unit> function1 = this.f130373i;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.ia
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34292fa.e.m102088h(function1, (AbstractC34493x6) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C34292fa.m102042V(ratePlan, str, (Function1) objMo12199O, this.f130374j, false, C77765a.f317270a.m243899a(this.f130369e.getData().m220238p(), "SUITABILITY_V2_ERROR_BUTTON"), interfaceC3048a, 0, 16);
                RatePlan.PaymentReassuranceMessage1 paymentReassuranceMessage1 = this.f130375k;
                LodgingEnrichedMessage lodgingEnrichedMessage = paymentReassuranceMessage1 != null ? paymentReassuranceMessage1.getLodgingEnrichedMessage() : null;
                if (lodgingEnrichedMessage != null) {
                    C0819b.m2660b(null, lodgingEnrichedMessage, interfaceC3048a, 0, 1);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m102089g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m102021A(InterfaceC74590v interfaceC74590v, String str, C34337j7 c34337j7) {
        RatePlan ratePlan;
        String id4;
        String id5;
        InterfaceC74590v.a.m234672f(interfaceC74590v, TypeaheadConstants.DOT_VALUE + str + ".PriceDisclaimerDialog", "Price Disclaimer Dialog", null, null, 12, null);
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        Integer intOrNull = null;
        Integer intOrNull2 = (propertyUnitM102221p == null || (id5 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null && (id4 = ratePlan.getId()) != null) {
            intOrNull = StringsKt.toIntOrNull(id4);
        }
        C34504y6.m102768j(interfaceC74590v, intOrNull2, intOrNull, null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m102022B(C34337j7 c34337j7, boolean z14, boolean z15, Function0 function0, Function1 function1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102075y(c34337j7, z14, z15, function0, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102023C(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r35, boolean r36, boolean r37, boolean r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34292fa.m102023C(ig2.j7, boolean, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m102024D() {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m102025E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m102026F(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m102027G(C34337j7 c34337j7, boolean z14, boolean z15, boolean z16, Function1 function1, Function0 function0, Function0 function02, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102023C(c34337j7, z14, z15, z16, function1, function0, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m102028H(final Offer offer, final boolean z14, final Function2<? super C21061g, ? super Integer, Unit> function2, final Function0<Unit> function0, final PriceSummaryActionPatternObject priceSummaryActionPatternObject, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function2<? super C21061g, ? super Integer, Unit> function22;
        final Function0<Unit> function02;
        final PriceSummaryActionPatternObject priceSummaryActionPatternObject2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1519018391);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummaryActionPatternObject) : interfaceC3048aMo12172C.mo12203Q(priceSummaryActionPatternObject) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function22 = function2;
            function02 = function0;
            priceSummaryActionPatternObject2 = priceSummaryActionPatternObject;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1519018391, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PriceSummarySection (UnitCategorizationRatePlan.kt:476)");
            }
            if (offer == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.x9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C34292fa.m102029I(offer, z14, function2, function0, priceSummaryActionPatternObject, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function22 = function2;
            function02 = function0;
            priceSummaryActionPatternObject2 = priceSummaryActionPatternObject;
            interfaceC3048aMo12172C.mo12271u(-811579999);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            PriceSummaryV2Config priceSummaryV2Config = new PriceSummaryV2Config(EnumC9432v1.f46060e, z14 ? EnumC9444y1.f46095e : EnumC9444y1.f46094d, false, z15 ? new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null) : null, null, false, 52, null);
            interfaceC3048aMo12172C.mo12271u(-811565635);
            boolean z16 = false;
            boolean z17 = ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            if ((57344 & i15) == 16384 || ((i15 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(priceSummaryActionPatternObject2))) {
                z16 = true;
            }
            boolean zMo12203Q = z17 | z16 | interfaceC3048aMo12172C.mo12203Q(c20475j);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ig2.y9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34292fa.m102030J(function22, function02, priceSummaryActionPatternObject2, c20475j, (AbstractC9428u1) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C9373h3.m36875s0(offer, priceSummaryV2Config, null, (Function1) objMo12199O, interfaceC3048a2, (i15 & 14) | (PriceSummaryV2Config.f46072g << 3), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final Function2<? super C21061g, ? super Integer, Unit> function23 = function22;
            final Function0<Unit> function03 = function02;
            final PriceSummaryActionPatternObject priceSummaryActionPatternObject3 = priceSummaryActionPatternObject2;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ig2.z9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34292fa.m102032L(offer, z14, function23, function03, priceSummaryActionPatternObject3, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m102029I(Offer offer, boolean z14, Function2 function2, Function0 function0, PriceSummaryActionPatternObject priceSummaryActionPatternObject, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102028H(offer, z14, function2, function0, priceSummaryActionPatternObject, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m102030J(Function2 function2, Function0 function0, PriceSummaryActionPatternObject priceSummaryActionPatternObject, final C20475j c20475j, AbstractC9428u1 action) {
        PropertyUnitCategorization.ShoppingJoinListContainer joinListContainer;
        List<AdditionalFeesSection> listM138274b;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC9428u1.LeadPriceGloballyPositioned) {
            AbstractC9428u1.LeadPriceGloballyPositioned leadPriceGloballyPositioned = (AbstractC9428u1.LeadPriceGloballyPositioned) action;
            function2.invoke(C21061g.m61887d(leadPriceGloballyPositioned.getOffset()), Integer.valueOf(leadPriceGloballyPositioned.getHeight()));
        } else if (action instanceof AbstractC9428u1.a) {
            function0.invoke();
        } else if (action instanceof AbstractC9428u1.HandleActionId) {
            if (priceSummaryActionPatternObject == null || (joinListContainer = priceSummaryActionPatternObject.getJoinListContainer()) == null || (listM138274b = C43974a.m138274b(joinListContainer, ((AbstractC9428u1.HandleActionId) action).getActionId(), priceSummaryActionPatternObject.m36756a())) == null) {
                return Unit.f159932a;
            }
            C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: ig2.aa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C34292fa.m102031K(c20475j);
                }
            }, C76975c.m241306c(1287754616, true, new c(listM138274b, c20475j)), 0, 4, null), false, false, 6, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m102031K(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m102032L(Offer offer, boolean z14, Function2 function2, Function0 function0, PriceSummaryActionPatternObject priceSummaryActionPatternObject, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102028H(offer, z14, function2, function0, priceSummaryActionPatternObject, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102033M(final ig2.C34337j7 r36, java.lang.String r37, boolean r38, boolean r39, final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, boolean r42, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 1836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34292fa.m102033M(ig2.j7, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m102034N() {
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m102035O(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m102036P(InterfaceC74590v interfaceC74590v, String str, C34337j7 c34337j7) {
        RatePlan ratePlan;
        String id4;
        String id5;
        InterfaceC74590v.a.m234672f(interfaceC74590v, TypeaheadConstants.DOT_VALUE + str + ".PriceDisclaimerDialog", "Price Disclaimer Dialog", null, null, 12, null);
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        Integer intOrNull = null;
        Integer intOrNull2 = (propertyUnitM102221p == null || (id5 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null && (id4 = ratePlan.getId()) != null) {
            intOrNull = StringsKt.toIntOrNull(id4);
        }
        C34504y6.m102768j(interfaceC74590v, intOrNull2, intOrNull, null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Modifier m102037Q(RatePlan ratePlan, final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, final InterfaceC74590v interfaceC74590v, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        String id4 = ratePlan != null ? ratePlan.getId() : null;
        if (id4 == null) {
            id4 = "";
        }
        return C78226i.m245677h(conditional, id4, false, true, new Function0() { // from class: ig2.w9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C34292fa.m102038R(uisPrimeClientSideAnalytics, interfaceC74590v);
            }
        }, 2, null);
    }

    /* renamed from: R */
    public static final Unit m102038R(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, InterfaceC74590v interfaceC74590v) {
        if (uisPrimeClientSideAnalytics != null) {
            interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205001h.getRawValue(), C77793n.m244609E(uisPrimeClientSideAnalytics.m120756c()));
        }
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m102039S(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m102040T(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m102041U(C34337j7 c34337j7, String str, boolean z14, boolean z15, Function1 function1, Function0 function0, boolean z16, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102033M(c34337j7, str, z14, z15, function1, function0, z16, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0136  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102042V(final sy.RatePlan r18, java.lang.String r19, final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r20, final kotlin.jvm.functions.Function0<kotlin.Unit> r21, boolean r22, java.lang.String r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34292fa.m102042V(sy.qt, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: W */
    public static final Unit m102043W(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m102044X(RatePlan ratePlan, String str, Function1 function1, Function0 function0, boolean z14, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102042V(ratePlan, str, function1, function0, z14, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102045Y(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r36, boolean r37, boolean r38, boolean r39, boolean r40, java.lang.String r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34292fa.m102045Y(ig2.j7, boolean, boolean, boolean, boolean, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Z */
    public static final Unit m102046Z() {
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m102048a0(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m102050b0(C34337j7 c34337j7, boolean z14, boolean z15, boolean z16, boolean z17, String str, Function1 function1, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102045Y(c34337j7, z14, z15, z16, z17, str, function1, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0140  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102075y(final ig2.C34337j7 r26, boolean r27, boolean r28, final kotlin.jvm.functions.Function0<kotlin.Unit> r29, final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r30, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 1328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34292fa.m102075y(ig2.j7, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m102076z(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }
}
