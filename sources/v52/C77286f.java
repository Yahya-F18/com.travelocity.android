package v52;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import d52.C21271b;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.gz0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p415lq.FlightShoppingDurationTimelineSideSection;
import p658v0.C76975c;
import p714wr.FlightsShoppingTimeLine;
import xq1.C83592c;

/* compiled from: FlightsStandardOfferSecondarySection.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lv52/a;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "h", "(Lv52/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lwr/bd;", "flightTimeline", PhoneLaunchActivity.TAG, "(Lwr/bd;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lmd0/gz0;", "theme", "Landroidx/compose/ui/graphics/Color;", "j", "(Lmd0/gz0;Landroidx/compose/runtime/a;I)J", "Llq/m1;", "d", "(Llq/m1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v52.f */
/* loaded from: classes19.dex */
public final class C77286f {

    /* compiled from: FlightsStandardOfferSecondarySection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v52.f$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsShoppingTimeLine f314071d;

        public a(FlightsShoppingTimeLine flightsShoppingTimeLine) {
            this.f314071d = flightsShoppingTimeLine;
        }

        /* renamed from: a */
        public final void m242574a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(FlowRow) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(527782727, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsstandardoffercard.secondary.FlightTimeLineSection.<anonymous> (FlightsStandardOfferSecondarySection.kt:67)");
            }
            FlightShoppingDurationTimelineSideSection flightShoppingDurationTimelineSideSection = this.f314071d.getStart().getFlightShoppingDurationTimelineSideSection();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "FlightTimeLineStartSection");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            C77286f.m242567d(flightShoppingDurationTimelineSideSection, FlowRow.mo7513c(modifierM15206a, companion2.m12806i()), interfaceC3048a, 0, 0);
            C83592c.m263500c(C3519q2.m15206a(FlowRow.mo7513c(C1998d1.m7350m(C2043r1.m7559C(companion, 0.0f, C21271b.m62461b(interfaceC3048a, 0), 1, null), C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), companion2.m12806i()), "FlightTimeLineContentSection"), this.f314071d.getStops(), C77286f.m242573j(this.f314071d.getTheme(), interfaceC3048a, 0), C42759h.m134762p(3), interfaceC3048a, 3072, 0);
            C77286f.m242567d(this.f314071d.getEnd().getFlightShoppingDurationTimelineSideSection(), FlowRow.mo7513c(C3519q2.m15206a(companion, "FlightTimeLineEndSection"), companion2.m12806i()), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m242574a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsStandardOfferSecondarySection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v52.f$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f314072a;

        static {
            int[] iArr = new int[gz0.values().length];
            try {
                iArr[gz0.f192000g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[gz0.f192001h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[gz0.f192002i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f314072a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m242567d(@org.jetbrains.annotations.NotNull final p415lq.FlightShoppingDurationTimelineSideSection r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.C77286f.m242567d(lq.m1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m242568e(FlightShoppingDurationTimelineSideSection flightShoppingDurationTimelineSideSection, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m242567d(flightShoppingDurationTimelineSideSection, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m242569f(@NotNull final FlightsShoppingTimeLine flightTimeline, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(flightTimeline, "flightTimeline");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1592341004);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(flightTimeline) ? 4 : 2) | i14;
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
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1592341004, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsstandardoffercard.secondary.FlightTimeLineSection (FlightsStandardOfferSecondarySection.kt:61)");
            }
            C1997d0.m7318a(C3519q2.m15206a(C1998d1.m7352o(modifier2, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "FlightTimeLineSection"), null, null, 0, 0, null, C76975c.m241308e(527782727, true, new a(flightTimeline), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v52.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77286f.m242570g(flightTimeline, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m242570g(FlightsShoppingTimeLine flightsShoppingTimeLine, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m242569f(flightsShoppingTimeLine, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m242571h(@org.jetbrains.annotations.NotNull final v52.FlightsSecondarySectionContentData r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.C77286f.m242571h(v52.a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m242572i(FlightsSecondarySectionContentData flightsSecondarySectionContentData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m242571h(flightsSecondarySectionContentData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final long m242573j(@NotNull gz0 theme, InterfaceC3048a interfaceC3048a, int i14) {
        long jM47598h;
        Intrinsics.checkNotNullParameter(theme, "theme");
        interfaceC3048a.mo12271u(-248263619);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-248263619, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsstandardoffercard.secondary.flightShoppingCardDurationTimelineThemeColor (FlightsStandardOfferSecondarySection.kt:91)");
        }
        int i15 = b.f314072a[theme.ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-239728873);
            jM47598h = C18516a.f60310a.m47598h(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-239726376);
            jM47598h = C18516a.f60310a.m47172Ql(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else if (i15 != 3) {
            interfaceC3048a.mo12271u(-239722537);
            jM47598h = C18516a.f60310a.m47598h(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-239723753);
            jM47598h = C18516a.f60310a.m47758n(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47598h;
    }
}
