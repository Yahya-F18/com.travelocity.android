package o32;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import coil.compose.C8509h;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import i93.C33928b;
import i93.C33934h;
import i93.CircleParameters;
import io.ably.lib.transport.Defaults;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import md0.tn3;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightDetailEGDSStylizedText;
import p296hp.FlightsDetailMarkFragment;
import p296hp.FlightsDetailMarkPhrasesFragment;
import p307i2.C33529t;
import p32.AirLineInfo;
import p32.AirportDetails;
import p32.JourneyInfoSection;
import p32.TimeLineInfo;
import p469o9.C57178i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import s72.C68037m;
import s72.C68038n;
import sb3.EnumC68177b;
import sb3.EnumC68178c;

/* compiled from: FlightDetailCardView.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\u0006\u001a!\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\bH\u0003¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lp32/x;", "data", "", "B", "(Landroidx/compose/ui/Modifier;Lp32/x;Landroidx/compose/runtime/a;II)V", "G", "Lp32/d0;", "I", "(Landroidx/compose/ui/Modifier;Lp32/d0;Landroidx/compose/runtime/a;II)V", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Constants.HOTEL_FILTER_ACCESSIBILITY, "D", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lp32/e;", "airportDetails", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Lp32/e;Landroidx/compose/runtime/a;II)V", "Lp32/c;", "info", "p", "(Landroidx/compose/ui/Modifier;Lp32/c;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o32.l0 */
/* loaded from: classes19.dex */
public final class C56922l0 {

    /* compiled from: FlightDetailCardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o32.l0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ JourneyInfoSection f225523d;

        public a(JourneyInfoSection journeyInfoSection) {
            this.f225523d = journeyInfoSection;
        }

        /* renamed from: a */
        public final void m177477a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1108872034, i14, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.FlightDetailCardView.<anonymous> (FlightDetailCardView.kt:58)");
            }
            C56922l0.m177444G(null, this.f225523d, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m177477a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightDetailCardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o32.l0$b */
    public static final class b implements Function4<InterfaceC2021k, Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TimeLineInfo f225524d;

        public b(TimeLineInfo timeLineInfo) {
            this.f225524d = timeLineInfo;
        }

        /* renamed from: a */
        public final void m177478a(InterfaceC2021k EGDSTeamStepIndicatorBrandColorVertical, Modifier it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(EGDSTeamStepIndicatorBrandColorVertical, "$this$EGDSTeamStepIndicatorBrandColorVertical");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1578205670, i14, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.TimeLineView.<anonymous>.<anonymous> (FlightDetailCardView.kt:83)");
            }
            C56922l0.m177472v(null, this.f225524d.getDeparture(), interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m177478a(interfaceC2021k, modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightDetailCardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o32.l0$c */
    public static final class c implements Function4<InterfaceC2021k, Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TimeLineInfo f225525d;

        public c(TimeLineInfo timeLineInfo) {
            this.f225525d = timeLineInfo;
        }

        /* renamed from: a */
        public final void m177479a(InterfaceC2021k EGDSTeamStepIndicatorBrandColorVertical, Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSTeamStepIndicatorBrandColorVertical, "$this$EGDSTeamStepIndicatorBrandColorVertical");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(149792477, i14, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.TimeLineView.<anonymous>.<anonymous> (FlightDetailCardView.kt:91)");
            }
            C56922l0.m177441D(null, this.f225525d.getDuration(), this.f225525d.getDurationAccessibilityMessage(), interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m177479a(interfaceC2021k, modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightDetailCardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o32.l0$d */
    public static final class d implements Function4<InterfaceC2021k, Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TimeLineInfo f225526d;

        public d(TimeLineInfo timeLineInfo) {
            this.f225526d = timeLineInfo;
        }

        /* renamed from: a */
        public final void m177480a(InterfaceC2021k EGDSTeamStepIndicatorBrandColorVertical, Modifier it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(EGDSTeamStepIndicatorBrandColorVertical, "$this$EGDSTeamStepIndicatorBrandColorVertical");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1936050338, i14, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.TimeLineView.<anonymous>.<anonymous> (FlightDetailCardView.kt:101)");
            }
            C56922l0.m177472v(null, this.f225526d.getArrival(), interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m177480a(interfaceC2021k, modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m177438A(Modifier modifier, AirportDetails airportDetails, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m177472v(modifier, airportDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m177439B(Modifier modifier, @NotNull final JourneyInfoSection data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(883489056);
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
                C3049b.m12472S(883489056, i16, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.FlightDetailCardView (FlightDetailCardView.kt:51)");
            }
            modifier3 = modifier4;
            C18436j.m46020j(true, C1998d1.m7352o(modifier4, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, EnumC68177b.f272714f, EnumC68178c.f272727d, false, false, false, null, null, C76975c.m241308e(1108872034, true, new a(data), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 27654, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o32.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56922l0.m177440C(modifier3, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m177440C(Modifier modifier, JourneyInfoSection journeyInfoSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177439B(modifier, journeyInfoSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m177441D(Modifier modifier, final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1727919765);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1727919765, i16, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.FlightTravelDuration (FlightDetailCardView.kt:107)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier4, c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48128C5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 4, null);
            interfaceC3048aMo12172C.mo12271u(532119594);
            boolean z14 = ((i16 & 896) == 256) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: o32.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56922l0.m177442E(str2, str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208143n, 0, null, 12, null), C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 27648 | (AbstractC52073a.c.f208127f << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o32.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56922l0.m177443F(modifier3, str, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m177442E(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m177443F(Modifier modifier, String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177441D(modifier, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m177444G(final Modifier modifier, final JourneyInfoSection journeyInfoSection, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1666310191);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(journeyInfoSection) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1666310191, i16, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.JourneySection (FlightDetailCardView.kt:63)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifier, c18518c.m48120B5(interfaceC3048aMo12172C, i18));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            m177466p(null, journeyInfoSection.getAirLineInfo(), interfaceC3048aMo12172C, 0, 1);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            m177446I(null, journeyInfoSection.getTimeLineInfo(), interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o32.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56922l0.m177445H(modifier, journeyInfoSection, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m177445H(Modifier modifier, JourneyInfoSection journeyInfoSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177444G(modifier, journeyInfoSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m177446I(Modifier modifier, final TimeLineInfo timeLineInfo, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        CircleParameters circleParametersM100896a;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-806329256);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(timeLineInfo) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-806329256, i16, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.TimeLineView (FlightDetailCardView.kt:72)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "flightsTimelineDetails");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            float fM48136D5 = c18518c.m48136D5(interfaceC3048aMo12172C, i18);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "TimeLineDeparture");
            interfaceC3048aMo12172C.mo12271u(-1709598638);
            if (timeLineInfo.getDeparture().getIsLayover()) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                circleParametersM100896a = C33928b.f128571a.m100896a(0.0f, 0L, interfaceC3048a2, C33928b.f128572b << 6, 3);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                circleParametersM100896a = null;
            }
            interfaceC3048a2.mo12262r();
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1578205670, true, new b(timeLineInfo), interfaceC3048a2, 54);
            int i19 = CircleParameters.f128568c;
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            Modifier modifier4 = modifier3;
            C33934h.m100945a(modifierM15206a2, fM48136D5, circleParametersM100896a, null, interfaceC76973aM241308e, interfaceC3048a4, (i19 << 6) | 24582, 8);
            C33934h.m100945a(C3519q2.m15206a(companion2, "TimeLineDuration"), c18518c.m48136D5(interfaceC3048a4, i18), null, null, C76975c.m241308e(149792477, true, new c(timeLineInfo), interfaceC3048a4, 54), interfaceC3048a4, 24582, 12);
            float fM48136D52 = c18518c.m48136D5(interfaceC3048a4, i18);
            Modifier modifierM15206a3 = C3519q2.m15206a(companion2, "TimeLineArrival");
            interfaceC3048a4.mo12271u(-1709573936);
            CircleParameters circleParametersM100896a2 = timeLineInfo.getArrival().getIsLayover() ? C33928b.f128571a.m100896a(0.0f, 0L, interfaceC3048a4, C33928b.f128572b << 6, 3) : null;
            interfaceC3048a4.mo12262r();
            C33934h.m100945a(modifierM15206a3, fM48136D52, circleParametersM100896a2, null, C76975c.m241308e(-1936050338, true, new d(timeLineInfo), interfaceC3048a4, 54), interfaceC3048a4, (i19 << 6) | 27654, 0);
            interfaceC3048a3 = interfaceC3048a4;
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o32.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56922l0.m177447J(modifier2, timeLineInfo, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m177447J(Modifier modifier, TimeLineInfo timeLineInfo, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177446I(modifier, timeLineInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m177466p(Modifier modifier, final AirLineInfo airLineInfo, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        int i17;
        FlightsDetailMarkFragment flightsDetailMarkFragment;
        FlightsDetailMarkFragment.Url url;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(906008443);
        int i18 = i15 & 1;
        if (i18 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(airLineInfo) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(906008443, i16, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.AirLineDetails (FlightDetailCardView.kt:192)");
            }
            Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7573h(C3519q2.m15206a(modifier3, "flightsAirlineDetails"), 0.0f, 1, null), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(-1750213898);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(airLineInfo);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: o32.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56922l0.m177467q(airLineInfo, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM6657c, true, (Function1) objMo12199O);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i19)), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            FlightsDetailMarkPhrasesFragment.Mark airlineLogo = airLineInfo.getAirlineLogo();
            FlightsDetailMarkFragment.OnHttpURI onHttpURI = (airlineLogo == null || (flightsDetailMarkFragment = airlineLogo.getFlightsDetailMarkFragment()) == null || (url = flightsDetailMarkFragment.getUrl()) == null) ? null : url.getOnHttpURI();
            interfaceC3048aMo12172C.mo12271u(-1570610503);
            if (onHttpURI == null) {
                i17 = i19;
            } else {
                i17 = i19;
                AsyncImagePainter asyncImagePainterM34586a = C8509h.m34586a(new C57178i.a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m178255d(onHttpURI.getValue()).m178274w(EnumC59867a.f237975f.getSize()).m178252a(), null, null, null, 0, interfaceC3048aMo12172C, 0, 30);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C18430g0.m45933b(asyncImagePainterM34586a, C3519q2.m15206a(C2043r1.m7587v(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, c18518c.m48395k3(interfaceC3048aMo12172C, i17), 0.0f, 11, null), c18518c.m48362g2(interfaceC3048aMo12172C, i17)), "MarkGraphic"), null, interfaceC3048aMo12172C, 0, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            String airlineName = airLineInfo.getAirlineName();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "AirlineName");
            interfaceC3048aMo12172C.mo12271u(-1570586752);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: o32.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56922l0.m177468r((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(airlineName, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), c2038p1.mo7511a(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O2), 0.5f, false), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            String airlineNumber = airLineInfo.getAirlineNumber();
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "AirlineNumber");
            interfaceC3048aMo12172C.mo12271u(-1570573088);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: o32.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56922l0.m177469s((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O3);
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, EnumC52075c.f208142m, 0, null, 13, null);
            int i24 = AbstractC52073a.b.f208126f;
            C18465v0.m46468a(airlineNumber, bVar, modifierM241495c, 0, 0, null, interfaceC3048aMo12172C, i24 << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (airLineInfo.getOperatingCarrier() != null) {
                String operatingCarrier = airLineInfo.getOperatingCarrier();
                Modifier modifierM15206a3 = C3519q2.m15206a(companion2, "OperatingCarrier");
                interfaceC3048aMo12172C.mo12271u(-1570561472);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion3.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: o32.h0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C56922l0.m177470t((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(operatingCarrier, new AbstractC52073a.b(null, EnumC52075c.f208143n, 0, null, 13, null), C1998d1.m7352o(C77028m.m241495c(modifierM15206a3, (Function1) objMo12199O4), c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null), 0, 0, null, interfaceC3048aMo12172C, i24 << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o32.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56922l0.m177471u(modifier3, airLineInfo, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m177467q(AirLineInfo airLineInfo, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        String accessibility = airLineInfo.getAccessibility();
        if (accessibility == null) {
            accessibility = airLineInfo.getAirlineName() + airLineInfo.getAirlineNumber() + airLineInfo.getOperatingCarrier();
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m177468r(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m177469s(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m177470t(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m177471u(Modifier modifier, AirLineInfo airLineInfo, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177466p(modifier, airLineInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m177472v(Modifier modifier, final AirportDetails airportDetails, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        EnumC52075c enumC52075cM213518a;
        EnumC52076d enumC52076dM213519a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1358401354);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(airportDetails) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1358401354, i16, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.ConnectionNode (FlightDetailCardView.kt:126)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(modifier3, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, companion.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-2019245228);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: o32.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56922l0.m177476z((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C77028m.m241498f(companion3, false, (Function1) objMo12199O, 1, null), 0.7f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-331413368);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: o32.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56922l0.m177473w(airportDetails, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion3, false, (Function1) objMo12199O2, 1, null);
            String text = airportDetails.getText();
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            EnumC39133a enumC39133a = EnumC39133a.f151749g;
            int i18 = AbstractC52077e.g.f208222k;
            Modifier modifier4 = modifier3;
            C18400a1.m45686b(text, gVar, modifierM241498f, null, false, enumC39133a, null, 0, interfaceC3048aMo12172C, 196608 | (i18 << 3), 216);
            String subtitle = airportDetails.getSubtitle();
            EnumC52075c enumC52075c = EnumC52075c.f208142m;
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, enumC52075c, 0, null, 13, null);
            C33529t.Companion companion5 = C33529t.INSTANCE;
            int iM99604b = companion5.m99604b();
            int i19 = AbstractC52073a.b.f208126f;
            C18465v0.m46468a(subtitle, bVar, null, iM99604b, 2, null, interfaceC3048aMo12172C, (i19 << 3) | 27648, 36);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            String terminal = airportDetails.getTerminal();
            interfaceC3048a2.mo12271u(-331394122);
            if (terminal != null) {
                C18465v0.m46468a(terminal, new AbstractC52073a.b(null, enumC52075c, 0, null, 13, null), null, companion5.m99604b(), 1, null, interfaceC3048a2, (i19 << 3) | 27648, 36);
                interfaceC3048a2 = interfaceC3048a2;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12271u(-2019209612);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: o32.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56922l0.m177474x((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241498f2 = C77028m.m241498f(companion3, false, (Function1) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12807j(), interfaceC3048a2, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM241498f2);
            Function0<InterfaceC3377c> function0M14357a3 = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion2.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion2.m14362f());
            C18400a1.m45686b(airportDetails.getJourneyDateAndTime().m185943a().get(0).getText(), gVar, null, airportDetails.getJourneyDateAndTime().m185943a().get(0).getAccessibility(), false, null, null, 0, interfaceC3048a2, i18 << 3, 244);
            interfaceC3048a2.mo12271u(-331368301);
            for (final FlightDetailEGDSStylizedText flightDetailEGDSStylizedText : CollectionsKt.m123343m0(airportDetails.getJourneyDateAndTime().m185943a(), 1)) {
                Modifier.Companion companion6 = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(707538871);
                boolean zMo12268t = interfaceC3048a2.mo12268t(flightDetailEGDSStylizedText);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: o32.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C56922l0.m177475y(flightDetailEGDSStylizedText, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241498f3 = C77028m.m241498f(companion6, false, (Function1) objMo12199O4, 1, null);
                String text2 = flightDetailEGDSStylizedText.getText();
                sn3 theme = flightDetailEGDSStylizedText.getTheme();
                if (theme == null || (enumC52075cM213518a = C68037m.m213518a(theme)) == null) {
                    enumC52075cM213518a = EnumC52075c.f208142m;
                }
                EnumC52075c enumC52075c2 = enumC52075cM213518a;
                tn3 weight = flightDetailEGDSStylizedText.getWeight();
                if (weight == null || (enumC52076dM213519a = C68038n.m213519a(weight)) == null) {
                    enumC52076dM213519a = EnumC52076d.f208148e;
                }
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18465v0.m46468a(text2, new AbstractC52073a.b(enumC52076dM213519a, enumC52075c2, 0, null, 12, null), modifierM241498f3, 0, 0, null, interfaceC3048a3, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o32.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56922l0.m177438A(modifier2, airportDetails, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m177473w(AirportDetails airportDetails, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = airportDetails.getAccessibility();
        if (accessibility == null) {
            accessibility = airportDetails.getText();
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m177474x(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m177475y(FlightDetailEGDSStylizedText flightDetailEGDSStylizedText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = flightDetailEGDSStylizedText.getAccessibility();
        if (accessibility == null) {
            accessibility = flightDetailEGDSStylizedText.getText();
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m177476z(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }
}
